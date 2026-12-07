package fr.cours.bibliotheque;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

/**
 * Un livre est écrit par UN auteur : relation N-1 (@ManyToOne).
 * En base, la table "Livre" contient une colonne "auteur_id" (clé étrangère).
 *
 * <p>FetchType.LAZY : l'auteur n'est chargé que si on y accède (recommandé).
 */
@Entity
public class Livre {

    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false)
    private String titre;

    private int annee;

    private int pages;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "auteur_id")
    private Auteur auteur;

    protected Livre() {
    }

    Livre(String titre, int annee, int pages, Auteur auteur) {
        this.titre = titre;
        this.annee = annee;
        this.pages = pages;
        this.auteur = auteur;
    }

    public void changerTitre(String nouveauTitre) {
        this.titre = nouveauTitre;
    }

    public Long getId()       { return id; }
    public String getTitre()  { return titre; }
    public int getAnnee()     { return annee; }
    public int getPages()     { return pages; }
    public Auteur getAuteur() { return auteur; }

    @Override
    public String toString() {
        return "« " + titre + " » (" + annee + ", " + pages + " p.)";
    }
}
