package fr.cours.todo;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Produces;
import io.micronaut.http.server.exceptions.ExceptionHandler;
import jakarta.inject.Singleton;
import java.util.Map;

/**
 * Transforme TacheIntrouvableException en réponse 404 avec un corps JSON.
 * Micronaut trouve ce bean automatiquement grâce à son type générique.
 */
@Produces
@Singleton
public class TacheIntrouvableHandler
        implements ExceptionHandler<TacheIntrouvableException, HttpResponse<Map<String, String>>> {

    @Override
    public HttpResponse<Map<String, String>> handle(HttpRequest request, TacheIntrouvableException exception) {
        return HttpResponse.notFound(Map.of("erreur", exception.getMessage()));
    }
}
