import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/*
 * =============================================================================
 *  CHAPITRE 12.2 — PARTAGER DES DONNÉES : synchronized, Atomic, Lock
 * =============================================================================
 *
 *  PROBLÈME : la "condition de course" (race condition)
 *    compteur++ n'est PAS une opération unique : lire -> ajouter 1 -> écrire.
 *    Si deux threads le font en même temps, une incrémentation peut être perdue.
 *
 *  SOLUTIONS :
 *    - synchronized    : un seul thread à la fois dans la méthode/le bloc
 *    - AtomicInteger   : opérations atomiques sans verrou (rapide)
 *    - ReentrantLock   : verrou explicite, plus de contrôle
 *    - Collections concurrentes : ConcurrentHashMap, CopyOnWriteArrayList...
 *    - MEILLEURE solution : éviter l'état partagé (objets immuables, records)
 */

public class L02_SynchronisationEtAtomic {

    static class CompteurDangereux {
        private int valeur;
        void incrementer() { valeur++; }
        int valeur() { return valeur; }
    }

    static class CompteurSynchronise {
        private int valeur;
        synchronized void incrementer() { valeur++; }
        synchronized int valeur() { return valeur; }
    }

    static class CompteurAtomique {
        private final AtomicInteger valeur = new AtomicInteger();
        void incrementer() { valeur.incrementAndGet(); }
        int valeur() { return valeur.get(); }
    }

    static class CompteBancaire {
        private final ReentrantLock verrou = new ReentrantLock();
        private double solde = 1000;

        boolean retirer(double montant) {
            verrou.lock();
            try {                                  // toujours unlock dans un finally
                if (solde >= montant) {
                    solde -= montant;
                    return true;
                }
                return false;
            } finally {
                verrou.unlock();
            }
        }

        double solde() { return solde; }
    }

    /** Lance 4 threads qui exécutent chacun l'action 100 000 fois. */
    static void executerEnParallele(Runnable action) throws InterruptedException {
        Thread[] threads = new Thread[4];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 100_000; j++) {
                    action.run();
                }
            });
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        var dangereux = new CompteurDangereux();
        var synchronise = new CompteurSynchronise();
        var atomique = new CompteurAtomique();

        executerEnParallele(dangereux::incrementer);
        executerEnParallele(synchronise::incrementer);
        executerEnParallele(atomique::incrementer);

        System.out.println("Attendu       : 400000");
        System.out.println("Dangereux     : " + dangereux.valeur() + "   <- souvent FAUX !");
        System.out.println("synchronized  : " + synchronise.valeur());
        System.out.println("AtomicInteger : " + atomique.valeur());

        var compte = new CompteBancaire();
        var retraitsReussis = new AtomicInteger();
        executerEnParallele(() -> {
            if (compte.retirer(0.01)) {
                retraitsReussis.incrementAndGet();
            }
        });
        System.out.printf("Retraits réussis : %d, solde restant : %.2f (jamais négatif)%n",
                retraitsReussis.get(), compte.solde());

        Map<String, Integer> visites = new ConcurrentHashMap<>();
        executerEnParallele(() -> visites.merge("accueil", 1, Integer::sum));
        System.out.println("Visites (ConcurrentHashMap) : " + visites);
    }
}
