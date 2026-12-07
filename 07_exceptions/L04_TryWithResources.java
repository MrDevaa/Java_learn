/*
 * =============================================================================
 *  CHAPITRE 7.4 — try-with-resources ET AutoCloseable
 * =============================================================================
 *
 *  Certaines ressources DOIVENT être fermées après usage : fichiers,
 *  connexions réseau, connexions à une base de données, Scanner...
 *
 *  Avant Java 7 :                       Depuis Java 7 :
 *      Ressource r = null;                  try (Ressource r = new Ressource()) {
 *      try {                                    r.utiliser();
 *          r = new Ressource();             }   // r.close() appelé AUTOMATIQUEMENT
 *          r.utiliser();
 *      } finally {
 *          if (r != null) r.close();
 *      }
 *
 *  Condition : la classe doit implémenter AutoCloseable (méthode close()).
 *  Plusieurs ressources : séparées par ";" — fermées dans l'ordre INVERSE.
 */

public class L04_TryWithResources {

    /** Simule une connexion à une base de données. */
    static class ConnexionBdd implements AutoCloseable {
        private final String nom;

        ConnexionBdd(String nom) {
            this.nom = nom;
            System.out.println("  Ouverture de " + nom);
        }

        void executer(String requete) {
            if (requete.isBlank()) {
                throw new IllegalArgumentException("Requête vide");
            }
            System.out.println("  [" + nom + "] " + requete);
        }

        @Override
        public void close() {
            System.out.println("  Fermeture de " + nom);
        }
    }

    public static void main(String[] args) {

        System.out.println("1) Usage normal :");
        try (ConnexionBdd cnx = new ConnexionBdd("BDD-clients")) {
            cnx.executer("SELECT * FROM client");
        }

        System.out.println("\n2) Avec une erreur : close() est quand même appelé");
        try (ConnexionBdd cnx = new ConnexionBdd("BDD-commandes")) {
            cnx.executer("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("  Erreur : " + e.getMessage());
        }

        System.out.println("\n3) Plusieurs ressources : fermées dans l'ordre inverse");
        try (ConnexionBdd a = new ConnexionBdd("A");
             ConnexionBdd b = new ConnexionBdd("B")) {
            a.executer("requête 1");
            b.executer("requête 2");
        }

        System.out.println("\n4) Ressource déclarée avant (Java 9+, doit être effectivement final)");
        ConnexionBdd existante = new ConnexionBdd("C");
        try (existante) {
            existante.executer("requête 3");
        }
    }
}
