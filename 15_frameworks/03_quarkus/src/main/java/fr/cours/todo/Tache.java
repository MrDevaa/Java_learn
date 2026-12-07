package fr.cours.todo;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import java.time.Instant;
import java.util.List;

/**
 * Entité Panache (pattern "Active Record") : l'entité sait se charger et se sauvegarder.
 *
 * <p>PanacheEntity fournit déjà :
 * <ul>
 *   <li>un attribut {@code id} auto-généré ;</li>
 *   <li>{@code persist()}, {@code delete()}, {@code findById()}, {@code listAll()}, {@code list(...)}...</li>
 * </ul>
 *
 * <p>Convention Quarkus : les attributs PUBLICS sont acceptés dans les entités Panache.
 * Quarkus réécrit le bytecode à la compilation pour passer par des getters/setters
 * générés : l'encapsulation est donc préservée en coulisses.
 */
@Entity
public class Tache extends PanacheEntity {

    @Column(nullable = false, length = 100)
    public String titre;

    public boolean terminee;

    @Column(nullable = false)
    public Instant creeeLe = Instant.now();

    /** Requête personnalisée : Panache accepte une requête HQL simplifiée (sans "SELECT ... FROM"). */
    public static List<Tache> parStatut(boolean terminee) {
        return list("terminee = ?1 order by creeeLe desc", terminee);
    }
}
