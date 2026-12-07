package fr.cours.todo;

import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Données reçues pour créer ou renommer une tâche. */
@Serdeable
public record TacheRequest(
        @NotBlank(message = "Le titre est obligatoire")
        @Size(max = 100)
        String titre) {
}
