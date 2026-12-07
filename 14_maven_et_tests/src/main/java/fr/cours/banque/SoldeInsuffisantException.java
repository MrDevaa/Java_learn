package fr.cours.banque;

/** Levée quand un retrait dépasse les fonds disponibles. */
public class SoldeInsuffisantException extends RuntimeException {

    public SoldeInsuffisantException(String titulaire, double solde, double montantDemande) {
        super(String.format("Solde insuffisant pour %s : %.2f € disponibles, %.2f € demandés",
                titulaire, solde, montantDemande));
    }
}
