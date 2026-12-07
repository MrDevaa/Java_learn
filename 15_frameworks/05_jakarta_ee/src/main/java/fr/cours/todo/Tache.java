package fr.cours.todo;

import java.time.Instant;

/**
 * Une tâche immuable. JSON-B sait convertir les records en JSON :
 * {"id":1,"titre":"...","terminee":false,"creeeLe":"2026-12-07T10:15:30Z"}
 */
public record Tache(long id, String titre, boolean terminee, Instant creeeLe) {

    public Tache terminer() {
        return new Tache(id, titre, true, creeeLe);
    }

    public Tache renommer(String nouveauTitre) {
        return new Tache(id, nouveauTitre, terminee, creeeLe);
    }
}
