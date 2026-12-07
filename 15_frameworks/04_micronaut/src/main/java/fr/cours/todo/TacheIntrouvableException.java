package fr.cours.todo;

/** Tâche absente : sera convertie en réponse HTTP 404 par TacheIntrouvableHandler. */
public class TacheIntrouvableException extends RuntimeException {

    public TacheIntrouvableException(long id) {
        super("Aucune tâche avec l'identifiant " + id);
    }
}
