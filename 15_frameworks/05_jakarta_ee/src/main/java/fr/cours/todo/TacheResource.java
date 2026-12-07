package fr.cours.todo;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import java.util.List;

/**
 * Ressource REST Jakarta : URL finale = /{contexte}/api/taches
 *
 * <p>{@code @Produces} / {@code @Consumes} : cette ressource lit et écrit du JSON.
 * <p>{@code @Inject} : CDI fournit le TacheService (injection par constructeur).
 */
@Path("/taches")
@RequestScoped
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TacheResource {

    private TacheService service;

    /** Constructeur sans argument exigé par CDI pour créer un proxy. */
    protected TacheResource() {
    }

    @Inject
    public TacheResource(TacheService service) {
        this.service = service;
    }

    @GET
    public List<Tache> lister() {
        return service.lister();
    }

    @GET
    @Path("/{id}")
    public Tache trouver(@PathParam("id") long id) {
        return service.trouver(id);
    }

    @POST
    public Response creer(@Valid TacheRequest requete, @Context UriInfo uriInfo) {
        Tache tache = service.creer(requete.titre());
        var location = uriInfo.getAbsolutePathBuilder().path(String.valueOf(tache.id())).build();
        return Response.created(location).entity(tache).build();          // 201 + Location
    }

    @PUT
    @Path("/{id}")
    public Tache renommer(@PathParam("id") long id, @Valid TacheRequest requete) {
        return service.renommer(id, requete.titre());
    }

    @PUT
    @Path("/{id}/terminer")
    public Tache terminer(@PathParam("id") long id) {
        return service.terminer(id);
    }

    @DELETE
    @Path("/{id}")
    public Response supprimer(@PathParam("id") long id) {
        service.supprimer(id);
        return Response.noContent().build();                              // 204
    }
}
