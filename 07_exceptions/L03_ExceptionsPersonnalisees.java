/*
 * =============================================================================
 *  CHAPITRE 7.3 — CRÉER SES PROPRES EXCEPTIONS
 * =============================================================================
 *
 *  Une exception "métier" rend le code plus lisible :
 *      throw new SoldeInsuffisantException(solde, montant);
 *  est plus parlant que
 *      throw new RuntimeException("solde insuffisant");
 *
 *  Pour en créer une, on hérite de :
 *    - Exception         -> exception VÉRIFIÉE (l'appelant doit la gérer)
 *    - RuntimeException  -> exception NON vérifiée (choix le plus courant
 *                           aujourd'hui, notamment avec Spring)
 *
 *  Convention : le nom se termine par "Exception".
 */

public class L03_ExceptionsPersonnalisees {

    // -------------------------------------------------------------------------
    // Une exception de base pour toute l'application
    // -------------------------------------------------------------------------
    static class BanqueException extends RuntimeException {
        BanqueException(String message) {
            super(message);
        }
    }

    // -------------------------------------------------------------------------
    // Une exception précise, qui transporte des données utiles
    // -------------------------------------------------------------------------
    static class SoldeInsuffisantException extends BanqueException {
        private final double solde;
        private final double montantDemande;

        SoldeInsuffisantException(double solde, double montantDemande) {
            super(String.format("Solde insuffisant : %.2f € disponibles, %.2f € demandés",
                    solde, montantDemande));
            this.solde = solde;
            this.montantDemande = montantDemande;
        }

        double getManque() {
            return montantDemande - solde;
        }
    }

    static class CompteBloqueException extends BanqueException {
        CompteBloqueException(String titulaire) {
            super("Le compte de " + titulaire + " est bloqué");
        }
    }

    // -------------------------------------------------------------------------
    // Une exception VÉRIFIÉE : l'appelant est obligé d'y penser
    // -------------------------------------------------------------------------
    static class ValidationException extends Exception {
        ValidationException(String message) {
            super(message);
        }
    }

    // -------------------------------------------------------------------------
    // Classe métier qui utilise ces exceptions
    // -------------------------------------------------------------------------
    static class Compte {
        private final String titulaire;
        private double solde;
        private boolean bloque;

        Compte(String titulaire, double solde) {
            this.titulaire = titulaire;
            this.solde = solde;
        }

        void retirer(double montant) {
            if (bloque) {
                throw new CompteBloqueException(titulaire);
            }
            if (montant > solde) {
                throw new SoldeInsuffisantException(solde, montant);
            }
            solde -= montant;
        }

        void bloquer() { bloque = true; }
        double getSolde() { return solde; }
    }

    static String validerIban(String iban) throws ValidationException {
        if (iban == null || !iban.matches("FR\\d{12}")) {
            throw new ValidationException("IBAN invalide : " + iban);
        }
        return iban;
    }

    public static void main(String[] args) {
        Compte compte = new Compte("Alice", 100);

        try {
            compte.retirer(30);
            compte.retirer(200);
        } catch (SoldeInsuffisantException e) {
            System.out.println(e.getMessage());
            System.out.printf("Il manque %.2f €%n", e.getManque());
        }

        compte.bloquer();
        try {
            compte.retirer(10);
        } catch (BanqueException e) {             // attrape TOUTES les erreurs bancaires
            System.out.println(e.getClass().getSimpleName() + " -> " + e.getMessage());
        }

        for (String iban : new String[]{"FR123456789012", "DE00"}) {
            try {
                System.out.println("IBAN valide : " + validerIban(iban));
            } catch (ValidationException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
