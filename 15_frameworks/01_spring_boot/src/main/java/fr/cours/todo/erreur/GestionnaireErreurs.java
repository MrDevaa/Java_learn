package fr.cours.todo.erreur;

import fr.cours.todo.tache.TacheIntrouvableException;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Transforme les exceptions en réponses HTTP propres, au format standard
 * "Problem Details" (RFC 9457) :
 *
 * <pre>
 * { "status": 404, "title": "Ressource introuvable", "detail": "Aucune tâche avec l'identifiant 9" }
 * </pre>
 *
 * Sans cette classe, le client recevrait une erreur 500 peu compréhensible.
 */
@RestControllerAdvice
public class GestionnaireErreurs {

    @ExceptionHandler(TacheIntrouvableException.class)
    public ProblemDetail introuvable(TacheIntrouvableException e) {
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        probleme.setTitle("Ressource introuvable");
        return probleme;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail donneesInvalides(MethodArgumentNotValidException e) {
        Map<String, String> erreurs = e.getBindingResult().getFieldErrors().stream()
                .collect(Collectors.toMap(
                        erreur -> erreur.getField(),
                        erreur -> String.valueOf(erreur.getDefaultMessage()),
                        (premier, second) -> premier));

        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Données invalides");
        probleme.setTitle("Erreur de validation");
        probleme.setProperty("erreurs", erreurs);
        return probleme;
    }
}
