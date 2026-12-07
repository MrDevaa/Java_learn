package fr.cours.todo;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Delete;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Put;
import io.micronaut.http.annotation.Status;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;

/**
 * Contrôleur REST Micronaut. Les variables {id} sont liées aux paramètres du même nom.
 * Le service est injecté par le constructeur, résolu À LA COMPILATION.
 */
@Controller("/api/taches")
public class TacheController {

    private final TacheService service;

    public TacheController(TacheService service) {
        this.service = service;
    }

    @Get
    public List<Tache> lister() {
        return service.lister();
    }

    @Get("/{id}")
    public Tache trouver(long id) {
        return service.trouver(id);
    }

    @Post
    public HttpResponse<Tache> creer(@Body @Valid TacheRequest requete) {
        Tache tache = service.creer(requete.titre());
        return HttpResponse.created(tache, URI.create("/api/taches/" + tache.id()));
    }

    @Put("/{id}")
    public Tache renommer(long id, @Body @Valid TacheRequest requete) {
        return service.renommer(id, requete.titre());
    }

    @Put("/{id}/terminer")
    public Tache terminer(long id) {
        return service.terminer(id);
    }

    @Delete("/{id}")
    @Status(HttpStatus.NO_CONTENT)
    public void supprimer(long id) {
        service.supprimer(id);
    }
}
