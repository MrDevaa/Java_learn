package fr.cours.todo;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.Response;
import java.net.URI;
import java.util.List;

/**
 * Ressource REST (l'équivalent du @RestController de Spring), avec l'API standard
 * Jakarta REST. Quarkus REST produit et consomme du JSON par défaut.
 *
 * <p>Les ressources sont des beans CDI : on peut y injecter d'autres beans avec @Inject.
 */
@Path("/api/taches")
public class TacheResource {

    @GET
    public List<Tache> lister(@QueryParam("terminee") Boolean terminee) {
        return terminee == null ? Tache.listAll() : Tache.parStatut(terminee);
    }

    @GET
    @Path("/{id}")
    public Tache trouver(Long id) {                       // {id} lié automatiquement au paramètre
        return Tache.<Tache>findByIdOptional(id)
                .orElseThrow(() -> new NotFoundException("Aucune tâche " + id));
    }

    @POST
    @Transactional
    public Response creer(@Valid TacheRequest requete) {
        Tache tache = new Tache();
        tache.titre = requete.titre().strip();
        tache.persist();
        return Response.created(URI.create("/api/taches/" + tache.id)).entity(tache).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Tache renommer(Long id, @Valid TacheRequest requete) {
        Tache tache = trouver(id);
        tache.titre = requete.titre().strip();            // dirty checking : UPDATE automatique
        return tache;
    }

    @PUT
    @Path("/{id}/terminer")
    @Transactional
    public Tache terminer(Long id) {
        Tache tache = trouver(id);
        tache.terminee = true;
        return tache;
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void supprimer(Long id) {                      // void -> 204 No Content
        if (!Tache.deleteById(id)) {
            throw new NotFoundException("Aucune tâche " + id);
        }
    }
}
