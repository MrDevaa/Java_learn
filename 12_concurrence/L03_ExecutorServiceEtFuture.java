import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/*
 * =============================================================================
 *  CHAPITRE 12.3 — ExecutorService, Callable ET Future
 * =============================================================================
 *
 *  Créer un Thread à la main pour chaque tâche est coûteux et difficile à gérer.
 *  Un ExecutorService gère un "POOL" de threads réutilisables : on lui SOUMET
 *  des tâches, il s'occupe du reste.
 *
 *    Runnable    : tâche SANS résultat        void run()
 *    Callable<T> : tâche AVEC résultat        T call() throws Exception
 *    Future<T>   : "promesse" d'un résultat à venir -> get() attend le résultat
 *
 *  Depuis Java 19, ExecutorService est AutoCloseable : try-with-resources
 *  attend la fin de toutes les tâches puis ferme le pool.
 */

public class L03_ExecutorServiceEtFuture {

    /** Simule un appel lent (base de données, API...). */
    static int calculerPrix(String produit) throws InterruptedException {
        Thread.sleep(500);
        return produit.length() * 10;
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {

        // ---------------------------------------------------------------------
        // 1) Soumettre des tâches et récupérer des Future
        // ---------------------------------------------------------------------
        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {
            Future<Integer> f1 = pool.submit(() -> calculerPrix("clavier"));
            Future<Integer> f2 = pool.submit(() -> calculerPrix("souris"));
            Future<Integer> f3 = pool.submit(() -> calculerPrix("écran"));

            System.out.println("Tâches soumises, le main continue...");
            int total = f1.get() + f2.get() + f3.get();   // get() BLOQUE jusqu'au résultat
            System.out.println("Total : " + total + " (≈ 0,5 s au lieu de 1,5 s)");
        }

        // ---------------------------------------------------------------------
        // 2) invokeAll : soumettre une liste de Callable
        // ---------------------------------------------------------------------
        List<Callable<String>> taches = List.of("Paris", "Lyon", "Nice").stream()
                .<Callable<String>>map(ville -> () -> {
                    Thread.sleep(300);
                    return ville + " : " + (15 + ville.length()) + "°C";
                })
                .toList();

        try (ExecutorService pool = Executors.newFixedThreadPool(3)) {
            for (Future<String> f : pool.invokeAll(taches)) {
                System.out.println("Météo " + f.get());
            }
        }

        // ---------------------------------------------------------------------
        // 3) Délai maximal et exceptions
        // ---------------------------------------------------------------------
        try (ExecutorService pool = Executors.newSingleThreadExecutor()) {
            Future<String> lente = pool.submit(() -> {
                Thread.sleep(2000);
                return "trop tard";
            });
            try {
                System.out.println(lente.get(500, TimeUnit.MILLISECONDS));
            } catch (java.util.concurrent.TimeoutException e) {
                System.out.println("Délai dépassé : on annule la tâche");
                lente.cancel(true);
            }

            Future<Integer> enErreur = pool.submit(() -> Integer.parseInt("pas un nombre"));
            try {
                enErreur.get();
            } catch (ExecutionException e) {
                System.out.println("La tâche a échoué : " + e.getCause());
            }
        }

        // ---------------------------------------------------------------------
        // 4) Tâches planifiées
        // ---------------------------------------------------------------------
        try (var planificateur = Executors.newScheduledThreadPool(1)) {
            var tache = planificateur.scheduleAtFixedRate(
                    () -> System.out.println("tic " + java.time.LocalTime.now().withNano(0)),
                    0, 300, TimeUnit.MILLISECONDS);
            Thread.sleep(1000);
            tache.cancel(false);
        }
    }
}
