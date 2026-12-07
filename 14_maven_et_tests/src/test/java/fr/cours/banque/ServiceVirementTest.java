package fr.cours.banque;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Tests du service de virement avec Mockito.
 *
 * Le Notificateur réel enverrait de vrais emails : on le remplace par un MOCK,
 * un faux objet qui enregistre les appels reçus. On peut ensuite VÉRIFIER
 * qu'il a été appelé (ou non) avec les bons arguments.
 */
@ExtendWith(MockitoExtension.class)
class ServiceVirementTest {

    @Mock
    private Notificateur notificateur;          // faux notificateur créé par Mockito

    @InjectMocks
    private ServiceVirement service;            // reçoit le mock dans son constructeur

    @Test
    void un_virement_deplace_l_argent_et_previent_les_deux_titulaires() {
        Compte alice = new Compte("Alice", 100);
        Compte bob = new Compte("Bob", 20);

        service.virer(alice, bob, 40);

        assertThat(alice.getSolde()).isEqualTo(60);
        assertThat(bob.getSolde()).isEqualTo(60);
        verify(notificateur).notifier("Alice", "Virement envoyé : 40,00 €");
        verify(notificateur).notifier("Bob", "Virement reçu : 40,00 €");
    }

    @Test
    void un_virement_refuse_ne_notifie_personne() {
        Compte alice = new Compte("Alice", 10);
        Compte bob = new Compte("Bob", 0);

        assertThatThrownBy(() -> service.virer(alice, bob, 500))
                .isInstanceOf(SoldeInsuffisantException.class);

        assertThat(bob.getSolde()).isZero();
        verify(notificateur, never()).notifier(anyString(), anyString());
    }

    @Test
    void impossible_de_virer_vers_le_meme_compte() {
        Compte alice = new Compte("Alice", 100);

        assertThatThrownBy(() -> service.virer(alice, alice, 10))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
