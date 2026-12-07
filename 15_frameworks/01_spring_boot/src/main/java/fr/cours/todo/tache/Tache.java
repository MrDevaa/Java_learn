package fr.cours.todo.tache;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.Instant;

/**
 * Une ENTITÉ JPA : chaque instance correspond à une LIGNE de la table "tache".
 *
 * <p>Règles JPA :
 * <ul>
 *   <li>un identifiant {@code @Id} ;</li>
 *   <li>un constructeur sans argument (protected suffit) : Hibernate l'utilise ;</li>
 *   <li>pas de record : une entité est mutable et gérée par Hibernate.</li>
 * </ul>
 *
 * <p>Encapsulation : pas de setters « bêtes ». Les modifications passent par des
 * méthodes métier qui protègent les règles ({@link #terminer()}, {@link #modifier}).
 */
@Entity
public class Tache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)    // auto-incrément en base
    private Long id;

    @Column(nullable = false, length = 100)
    private String titre;

    @Column(length = 500)
    private String description;

    @Enumerated(EnumType.STRING)                           // stocke "HAUTE" et non 2
    @Column(nullable = false)
    private Priorite priorite;

    private boolean terminee;

    @Column(nullable = false, updatable = false)
    private Instant creeeLe;

    protected Tache() {
        // requis par JPA
    }

    public Tache(String titre, String description, Priorite priorite) {
        this.titre = titre;
        this.description = description;
        this.priorite = priorite != null ? priorite : Priorite.NORMALE;
        this.creeeLe = Instant.now();
    }

    public void modifier(String titre, String description, Priorite priorite) {
        this.titre = titre;
        this.description = description;
        if (priorite != null) {
            this.priorite = priorite;
        }
    }

    public void terminer() {
        this.terminee = true;
    }

    public Long getId()             { return id; }
    public String getTitre()        { return titre; }
    public String getDescription()  { return description; }
    public Priorite getPriorite()   { return priorite; }
    public boolean isTerminee()     { return terminee; }
    public Instant getCreeeLe()     { return creeeLe; }
}
