package fr.cours.todo;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.Put;
import io.micronaut.http.client.annotation.Client;
import java.util.List;

/**
 * CLIENT HTTP DÉCLARATIF : on écrit seulement l'interface, Micronaut génère
 * l'implémentation qui envoie les vraies requêtes HTTP.
 * (Très utile aussi en production pour appeler un autre microservice.)
 */
@Client("/api/taches")
public interface TacheClient {

    @Get
    List<Tache> lister();

    @Post
    HttpResponse<Tache> creer(@Body TacheRequest requete);

    @Put("/{id}/terminer")
    Tache terminer(long id);

    @Get("/{id}")
    Tache trouver(long id);
}
