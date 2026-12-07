package fr.cours.todo.tache;

import java.time.Instant;

/**
 * DTO de SORTIE : ce que l'API renvoie en JSON.
 *
 * <p>Pourquoi ne pas renvoyer directement l'entité ?
 * <ul>
 *   <li>on choisit exactement ce qu'on expose (sécurité) ;</li>
 *   <li>on peut modifier la base sans casser l'API (découplage) ;</li>
 *   <li>on évite les problèmes de chargement paresseux d'Hibernate.</li>
 * </ul>
 */
public record TacheResponse(
        Long id,
        String titre,
        String description,
        Priorite priorite,
        boolean terminee,
        Instant creeeLe) {

    /** Méthode fabrique : convertit une entité en DTO. */
    public static TacheResponse depuis(Tache tache) {
        return new TacheResponse(
                tache.getId(),
                tache.getTitre(),
                tache.getDescription(),
                tache.getPriorite(),
                tache.isTerminee(),
                tache.getCreeeLe());
    }
}
