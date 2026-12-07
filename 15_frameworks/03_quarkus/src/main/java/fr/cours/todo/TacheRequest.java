package fr.cours.todo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** DTO reçu en JSON pour créer ou renommer une tâche. */
public record TacheRequest(
        @NotBlank(message = "Le titre est obligatoire")
        @Size(max = 100)
        String titre) {
}
