package fr.cours.modele;

import fr.cours.outils.Calculatrice;   // import d'une classe d'un autre package

public class Article {
    private final String nom;
    private final double prix;
    protected int stock;                // visible dans fr.cours.modele et les sous-classes

    public Article(String nom, double prix, int stock) {
        this.nom = nom;
        this.prix = prix;
        this.stock = stock;
    }

    public String getNom() { return nom; }

    public double getPrix() { return prix; }

    public double prixSolde(double remise) {
        return Calculatrice.appliquerRemise(prix, remise);
        // Calculatrice.version();      // ERREUR : version() n'est visible que dans fr.cours.outils
    }

    @Override
    public String toString() {
        return nom + " (" + prix + " €, stock : " + stock + ")";
    }
}
