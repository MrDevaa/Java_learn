package fr.cours.bibliotheque;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Un auteur a écrit PLUSIEURS livres : relation 1-N (@OneToMany).
 *
 * <p>mappedBy = "auteur" : c'est le champ "auteur" de Livre qui porte la clé
 * étrangère en base (Livre est le côté "propriétaire" de la relation).
 *
 * <p>cascade = ALL + orphanRemoval : sauvegarder/supprimer un auteur
 * sauvegarde/supprime aussi ses livres.
 */
@Entity
public class Auteur {

    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false)
    private String nom;

    private String nationalite;

    @OneToMany(mappedBy = "auteur", cascade = CascadeType.ALL, orphanRemoval = true)
    private final List<Livre> livres = new ArrayList<>();

    protected Auteur() {
    }

    public Auteur(String nom, String nationalite) {
        this.nom = nom;
        this.nationalite = nationalite;
    }

    /**
     * Méthode utilitaire qui maintient les DEUX côtés de la relation cohérents.
     * Toujours passer par elle plutôt que par getLivres().add(...).
     */
    public Livre ajouterLivre(String titre, int annee, int pages) {
        Livre livre = new Livre(titre, annee, pages, this);
        livres.add(livre);
        return livre;
    }

    public void retirerLivre(Livre livre) {
        livres.remove(livre);
    }

    public Long getId()             { return id; }
    public String getNom()          { return nom; }
    public String getNationalite()  { return nationalite; }
    public List<Livre> getLivres()  { return Collections.unmodifiableList(livres); }

    @Override
    public String toString() {
        return nom + " (" + nationalite + ")";
    }
}
