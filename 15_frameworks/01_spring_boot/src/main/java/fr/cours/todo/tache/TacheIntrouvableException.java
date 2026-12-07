package fr.cours.todo.tache;

/** Levée quand on demande une tâche qui n'existe pas (deviendra une réponse HTTP 404). */
public class TacheIntrouvableException extends RuntimeException {

    public TacheIntrouvableException(Long id) {
        super("Aucune tâche avec l'identifiant " + id);
    }
}
