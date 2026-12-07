/*
 * =============================================================================
 *  CHAPITRE 12.1 — LES THREADS : EXÉCUTER DU CODE EN PARALLÈLE
 * =============================================================================
 *
 *  Un THREAD est un fil d'exécution. Un programme Java démarre avec un seul
 *  thread ("main"), mais peut en lancer d'autres pour faire plusieurs choses
 *  en même temps (servir plusieurs utilisateurs, télécharger en parallèle...).
 *
 *  Créer un thread :
 *    1) passer un Runnable (une tâche) à un Thread     <- recommandé
 *    2) hériter de Thread                              <- déconseillé
 *    3) Thread.ofPlatform() / Thread.ofVirtual()       <- API moderne (Java 21)
 *
 *  start()  : lance le thread (NE PAS appeler run() directement !)
 *  join()   : attendre la fin d'un thread
 *  sleep()  : mettre en pause le thread courant
 *
 *  ATTENTION : l'ordre d'exécution entre threads n'est PAS prévisible.
 *  Lancez le programme plusieurs fois : l'affichage change !
 */

public class L01_Threads {

    /** Une tâche = un Runnable (interface fonctionnelle : void run()). */
    static class Compteur implements Runnable {
        private final String nom;

        Compteur(String nom) {
            this.nom = nom;
        }

        @Override
        public void run() {
            for (int i = 1; i <= 3; i++) {
                System.out.println(nom + " -> " + i + "  [" + Thread.currentThread().getName() + "]");
                pause(100);
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Thread principal : " + Thread.currentThread().getName());

        // 1) Runnable + Thread
        Thread t1 = new Thread(new Compteur("Tâche A"), "thread-A");

        // 2) Runnable écrit en lambda
        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Tâche B -> " + i);
                pause(150);
            }
        }, "thread-B");

        // 3) API moderne (Java 21)
        Thread t3 = Thread.ofPlatform().name("thread-C").unstarted(new Compteur("Tâche C"));

        t1.start();
        t2.start();
        t3.start();

        // Le main continue pendant que les autres travaillent
        System.out.println("main : j'attends la fin des tâches...");
        t1.join();
        t2.join();
        t3.join();
        System.out.println("main : toutes les tâches sont terminées.");

        // Interrompre un thread proprement
        Thread longue = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                System.out.println("  travail en cours...");
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    System.out.println("  interrompu : je m'arrête proprement");
                    Thread.currentThread().interrupt();   // on restaure le drapeau
                }
            }
        });
        longue.start();
        Thread.sleep(500);
        longue.interrupt();
        longue.join();
    }

    static void pause(long millisecondes) {
        try {
            Thread.sleep(millisecondes);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
