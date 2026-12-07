package fr.cours.todo;

import static org.assertj.core.api.Assertions.assertThat;

import fr.cours.todo.tache.Priorite;
import fr.cours.todo.tache.TacheRequest;
import fr.cours.todo.tache.TacheResponse;
import fr.cours.todo.tache.TacheService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Test d'INTÉGRATION : démarre toute l'application Spring (avec la base H2)
 * et vérifie que les couches fonctionnent ensemble.
 */
@SpringBootTest
class TodoApplicationTest {

    @Autowired
    private TacheService service;

    @Test
    void le_contexte_demarre_et_une_tache_est_persistee_en_base() {
        TacheResponse creee = service.creer(new TacheRequest("Tester Spring Boot", "intégration", Priorite.HAUTE));

        TacheResponse relue = service.trouver(creee.id());

        assertThat(relue.id()).isNotNull();
        assertThat(relue.titre()).isEqualTo("Tester Spring Boot");
        assertThat(relue.priorite()).isEqualTo(Priorite.HAUTE);
    }
}
