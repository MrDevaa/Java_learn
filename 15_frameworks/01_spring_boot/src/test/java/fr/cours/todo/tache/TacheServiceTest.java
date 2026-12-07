package fr.cours.todo.tache;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Test UNITAIRE du service : pas de Spring, pas de base de données.
 * Le repository est remplacé par un mock -> test très rapide.
 */
@ExtendWith(MockitoExtension.class)
class TacheServiceTest {

    @Mock
    private TacheRepository repository;

    @InjectMocks
    private TacheService service;

    @Test
    void creer_nettoie_le_titre_et_met_une_priorite_par_defaut() {
        when(repository.save(any(Tache.class))).thenAnswer(invocation -> invocation.getArgument(0));

        TacheResponse reponse = service.creer(new TacheRequest("  Apprendre JPA  ", null, null));

        assertThat(reponse.titre()).isEqualTo("Apprendre JPA");
        assertThat(reponse.priorite()).isEqualTo(Priorite.NORMALE);
        assertThat(reponse.terminee()).isFalse();
    }

    @Test
    void terminer_marque_la_tache_comme_terminee() {
        Tache tache = new Tache("Écrire les tests", null, Priorite.HAUTE);
        when(repository.findById(1L)).thenReturn(Optional.of(tache));

        TacheResponse reponse = service.terminer(1L);

        assertThat(reponse.terminee()).isTrue();
    }

    @Test
    void trouver_une_tache_inexistante_leve_une_exception() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.trouver(99L))
                .isInstanceOf(TacheIntrouvableException.class)
                .hasMessageContaining("99");
    }

    @Test
    void supprimer_une_tache_inexistante_ne_supprime_rien() {
        when(repository.existsById(5L)).thenReturn(false);

        assertThatThrownBy(() -> service.supprimer(5L)).isInstanceOf(TacheIntrouvableException.class);
        verify(repository, never()).deleteById(any());
    }
}
