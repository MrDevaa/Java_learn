package fr.cours.banque;

import java.util.Objects;

/**
 * Un compte bancaire.
 *
 * <p>Règles métier :
 * <ul>
 *   <li>les montants doivent être strictement positifs ;</li>
 *   <li>un retrait ne peut pas dépasser le solde + le découvert autorisé.</li>
 * </ul>
 */
public class Compte {

    private final String titulaire;
    private final double decouvertAutorise;
    private double solde;

    public Compte(String titulaire, double soldeInitial) {
        this(titulaire, soldeInitial, 0);
    }

    public Compte(String titulaire, double soldeInitial, double decouvertAutorise) {
        this.titulaire = Objects.requireNonNull(titulaire, "Le titulaire est obligatoire");
        if (soldeInitial < 0 || decouvertAutorise < 0) {
            throw new IllegalArgumentException("Solde initial et découvert doivent être positifs");
        }
        this.solde = soldeInitial;
        this.decouvertAutorise = decouvertAutorise;
    }

    public void deposer(double montant) {
        verifierMontant(montant);
        solde += montant;
    }

    public void retirer(double montant) {
        verifierMontant(montant);
        if (montant > solde + decouvertAutorise) {
            throw new SoldeInsuffisantException(titulaire, solde, montant);
        }
        solde -= montant;
    }

    private static void verifierMontant(double montant) {
        if (montant <= 0) {
            throw new IllegalArgumentException("Le montant doit être strictement positif : " + montant);
        }
    }

    public String getTitulaire() {
        return titulaire;
    }

    public double getSolde() {
        return solde;
    }
}
