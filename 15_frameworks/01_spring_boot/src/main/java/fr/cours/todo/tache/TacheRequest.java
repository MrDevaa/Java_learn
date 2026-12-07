package fr.cours.todo.tache;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO d'ENTRÉE : les données que le client envoie en JSON pour créer/modifier une tâche.
 *
 * <pre>{ "titre": "Apprendre Spring", "description": "...", "priorite": "HAUTE" }</pre>
 *
 * Les annotations de validation sont vérifiées grâce à {@code @Valid} dans le contrôleur.
 */
public record TacheRequest(

        @NotBlank(message = "Le titre est obligatoire")
        @Size(max = 100, message = "Le titre ne doit pas dépasser 100 caractères")
        String titre,

        @Size(max = 500, message = "La description ne doit pas dépasser 500 caractères")
        String description,

        Priorite priorite) {
}
