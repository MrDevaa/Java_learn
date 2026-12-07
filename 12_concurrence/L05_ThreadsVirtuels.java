import java.time.Duration;
import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

/*
 * =============================================================================
 *  CHAPITRE 12.5 — LES THREADS VIRTUELS (Java 21) : LA RÉVOLUTION LOOM
 * =============================================================================
 *
 *  Thread "classique" (de plateforme) = 1 thread du système d'exploitation.
 *    -> lourd (~1 Mo de pile), on ne peut en avoir que quelques milliers.
 *
 *  Thread VIRTUEL = thread léger géré par la JVM.
 *    -> on peut en créer des MILLIONS.
 *    -> quand il attend (réseau, base de données, sleep), il libère le
 *       thread système pour un autre : idéal pour les serveurs web.
 *
 *  On écrit du code SIMPLE et BLOQUANT (pas de callbacks), et on obtient
 *  les performances du code asynchrone.
 *
 *    Thread.startVirtualThread(() -> ...)
 *    Thread.ofVirtual().start(() -> ...)
 *    Executors.newVirtualThreadPerTaskExecutor()   <- le plus courant
 *
 *  Spring Boot : il suffit d'ajouter  spring.threads.virtual.enabled=true
 *
 *  RÈGLES :
 *    ✔ pour les tâches qui ATTENDENT (I/O)  ✘ inutile pour du calcul pur (CPU)
 *    ✘ ne PAS les mettre dans un pool : on en crée un par tâche
 *    Java 24+ : synchronized ne "bloque" plus le thread porteur (JEP 491).
 *
 *  À suivre : "Structured Concurrency" et "Scoped Values" (Scoped Values est
 *  finalisé en Java 25 ; Structured Concurrency est encore en preview).
 */

public class L05_ThreadsVirtuels {

    public static void main(String[] args) throws InterruptedException {

        // 1) Créer un thread virtuel
        Thread v = Thread.ofVirtual().name("mon-virtuel").start(
                () -> System.out.println("Bonjour depuis " + Thread.currentThread()));
        v.join();
        System.out.println("Est virtuel ? " + v.isVirtual());

        // 2) 10 000 tâches qui attendent chacune 1 seconde
        int nombreDeTaches = 10_000;
        var terminees = new AtomicInteger();
        Instant debut = Instant.now();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            IntStream.range(0, nombreDeTaches).forEach(i -> executor.submit(() -> {
                Thread.sleep(Duration.ofSeconds(1));     // simule un appel réseau
                terminees.incrementAndGet();
                return i;
            }));
        }   // la fermeture attend toutes les tâches

        long ms = Duration.between(debut, Instant.now()).toMillis();
        System.out.printf("%d tâches de 1 s terminées en %d ms avec des threads virtuels%n",
                terminees.get(), ms);
        System.out.println("(Avec un pool de 100 threads classiques, il faudrait ~100 secondes !)");
    }
}
