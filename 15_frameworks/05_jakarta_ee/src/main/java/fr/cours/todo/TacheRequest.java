package fr.cours.todo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Données reçues en JSON. Bean Validation renvoie automatiquement 400 si invalide. */
public record TacheRequest(
        @NotBlank(message = "Le titre est obligatoire")
        @Size(max = 100)
        String titre) {
}
