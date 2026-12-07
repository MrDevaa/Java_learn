package fr.cours.banque;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Tests unitaires de la classe Compte.
 *
 * Conventions :
 *  - une classe de test par classe testée : Compte -> CompteTest
 *  - un nom de méthode qui décrit le comportement attendu
 *  - Given / When / Then
 */
@DisplayName("Un compte bancaire")
class CompteTest {

    private Compte compte;

    @BeforeEach                 // exécuté AVANT CHAQUE test : chaque test part d'un état neuf
    void setUp() {
        compte = new Compte("Alice", 100);
    }

    @Test
    @DisplayName("est créé avec le solde initial")
    void creation() {
        assertThat(compte.getSolde()).isEqualTo(100);
        assertThat(compte.getTitulaire()).isEqualTo("Alice");
    }

    @Nested
    @DisplayName("lors d'un dépôt")
    class Depot {

        @Test
        void augmente_le_solde() {
            compte.deposer(50);

            assertThat(compte.getSolde()).isEqualTo(150);
        }

        @ParameterizedTest(name = "refuse le montant {0}")
        @ValueSource(doubles = {0, -1, -100.5})
        void refuse_un_montant_negatif_ou_nul(double montantInvalide) {
            assertThatThrownBy(() -> compte.deposer(montantInvalide))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining("strictement positif");
        }
    }

    @Nested
    @DisplayName("lors d'un retrait")
    class Retrait {

        @Test
        void diminue_le_solde() {
            compte.retirer(30);

            assertThat(compte.getSolde()).isEqualTo(70);
        }

        @Test
        void refuse_si_le_solde_est_insuffisant() {
            assertThatThrownBy(() -> compte.retirer(150))
                    .isInstanceOf(SoldeInsuffisantException.class)
                    .hasMessageContaining("Alice");

            assertThat(compte.getSolde()).as("le solde ne doit pas changer").isEqualTo(100);
        }

        @ParameterizedTest(name = "solde {0}, découvert {1}, retrait {2} -> reste {3}")
        @CsvSource({
                "100, 0,   100,   0",
                "100, 50,  150, -50",
                "0,   200, 20,  -20"
        })
        void respecte_le_decouvert_autorise(double solde, double decouvert, double retrait, double attendu) {
            Compte c = new Compte("Bob", solde, decouvert);

            c.retirer(retrait);

            assertThat(c.getSolde()).isEqualTo(attendu);
        }
    }
}
