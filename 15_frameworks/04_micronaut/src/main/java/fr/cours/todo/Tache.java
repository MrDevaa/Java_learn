package fr.cours.todo;

import io.micronaut.serde.annotation.Serdeable;
import java.time.Instant;

/**
 * Une tâche, immuable.
 *
 * <p>{@code @Serdeable} : Micronaut génère À LA COMPILATION le code de conversion
 * JSON <-> objet (pas de réflexion à l'exécution).
 */
@Serdeable
public record Tache(long id, String titre, boolean terminee, Instant creeeLe) {

    public Tache terminer() {
        return new Tache(id, titre, true, creeeLe);
    }

    public Tache renommer(String nouveauTitre) {
        return new Tache(id, nouveauTitre, terminee, creeeLe);
    }
}
