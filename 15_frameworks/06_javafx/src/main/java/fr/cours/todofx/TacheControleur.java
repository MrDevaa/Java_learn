package fr.cours.todofx;

import javafx.scene.control.Alert;

/**
 * Le CONTRÔLEUR : fait le lien entre la vue (événements) et le modèle (données).
 */
public class TacheControleur {

    private final TacheModele modele;
    private final TacheVue vue;

    public TacheControleur(TacheModele modele, TacheVue vue) {
        this.modele = modele;
        this.vue = vue;
        lierDonnees();
        brancherActions();
    }

    /** Binding : la vue affiche toujours l'état du modèle, sans code de mise à jour manuel. */
    private void lierDonnees() {
        vue.liste.setItems(modele.getTaches());
        vue.compteur.textProperty().bind(modele.nombreRestantesBinding().asString("%d tâche(s) restante(s)"));
        vue.boutonSupprimer.disableProperty().bind(vue.liste.getSelectionModel().selectedItemProperty().isNull());
        vue.boutonAjouter.disableProperty().bind(vue.champTitre.textProperty().isEmpty());
    }

    /** Gestionnaires d'événements : des lambdas (chapitre 9). */
    private void brancherActions() {
        vue.boutonAjouter.setOnAction(evenement -> ajouter());
        vue.boutonSupprimer.setOnAction(evenement ->
                modele.supprimer(vue.liste.getSelectionModel().getSelectedItem()));
        vue.boutonNettoyer.setOnAction(evenement -> modele.supprimerTerminees());
    }

    private void ajouter() {
        try {
            modele.ajouter(vue.champTitre.getText());
            vue.champTitre.clear();
        } catch (IllegalArgumentException e) {
            new Alert(Alert.AlertType.WARNING, e.getMessage()).showAndWait();
        }
        vue.champTitre.requestFocus();
    }
}
