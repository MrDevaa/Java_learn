package fr.cours.todofx;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.CheckBoxListCell;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.util.StringConverter;

/**
 * La VUE : uniquement la construction et la disposition des composants.
 * Aucune logique métier ici ; les actions sont branchées par le contrôleur.
 *
 * <pre>
 * ┌──────────────────────────────────────────┐
 * │ [ Nouvelle tâche...          ] [Ajouter] │  &lt;- haut (HBox)
 * ├──────────────────────────────────────────┤
 * │ ☑ Installer le JDK 25                    │
 * │ ☐ Découvrir JavaFX                       │  &lt;- centre (ListView)
 * ├──────────────────────────────────────────┤
 * │ 1 tâche(s) restante(s)  [Supprimer] [..] │  &lt;- bas (HBox)
 * └──────────────────────────────────────────┘
 * </pre>
 */
public class TacheVue extends BorderPane {

    final TextField champTitre = new TextField();
    final Button boutonAjouter = new Button("Ajouter");
    final ListView<Tache> liste = new ListView<>();
    final Label compteur = new Label();
    final Button boutonSupprimer = new Button("Supprimer la sélection");
    final Button boutonNettoyer = new Button("Retirer les terminées");

    public TacheVue() {
        champTitre.setPromptText("Nouvelle tâche...");
        HBox.setHgrow(champTitre, Priority.ALWAYS);
        boutonAjouter.setDefaultButton(true);              // touche Entrée = Ajouter

        // Chaque ligne : une case à cocher liée à la propriété "terminee" de la tâche
        liste.setCellFactory(CheckBoxListCell.forListView(
                Tache::termineeProperty,
                new StringConverter<Tache>() {
                    @Override public String toString(Tache t) { return t == null ? "" : t.getTitre(); }
                    @Override public Tache fromString(String s) { throw new UnsupportedOperationException(); }
                }));
        liste.setPlaceholder(new Label("Aucune tâche. Ajoutez-en une !"));

        HBox haut = new HBox(8, champTitre, boutonAjouter);
        HBox bas = new HBox(8, compteur, boutonSupprimer, boutonNettoyer);
        HBox.setHgrow(compteur, Priority.ALWAYS);
        compteur.setMaxWidth(Double.MAX_VALUE);

        setTop(haut);
        setCenter(liste);
        setBottom(bas);
        setPadding(new Insets(12));
        BorderPane.setMargin(liste, new Insets(8, 0, 8, 0));
    }
}
