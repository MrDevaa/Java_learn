package fr.cours.todo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.micronaut.http.HttpResponse;
import io.micronaut.http.HttpStatus;
import io.micronaut.http.client.exceptions.HttpClientResponseException;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

/** @MicronautTest démarre le serveur sur un port aléatoire et injecte le client. */
@MicronautTest
class TacheControllerTest {

    @Inject
    TacheClient client;

    @Test
    void creer_puis_terminer() {
        HttpResponse<Tache> reponse = client.creer(new TacheRequest("Découvrir Micronaut"));

        assertEquals(HttpStatus.CREATED, reponse.getStatus());
        Tache creee = reponse.body();
        assertFalse(creee.terminee());

        Tache terminee = client.terminer(creee.id());
        assertTrue(terminee.terminee());
    }

    @Test
    void un_titre_vide_est_refuse() {
        var erreur = assertThrows(HttpClientResponseException.class,
                () -> client.creer(new TacheRequest("")));

        assertEquals(HttpStatus.BAD_REQUEST, erreur.getStatus());
    }

    @Test
    void une_tache_inexistante_renvoie_404() {
        var erreur = assertThrows(HttpClientResponseException.class, () -> client.trouver(424242));

        assertEquals(HttpStatus.NOT_FOUND, erreur.getStatus());
    }
}
