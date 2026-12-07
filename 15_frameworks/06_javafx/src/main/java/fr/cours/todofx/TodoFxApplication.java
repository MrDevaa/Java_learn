package fr.cours.todofx;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Point d'entrée JavaFX.
 *
 * <p>Cycle de vie : launch() -> init() -> start(stage) -> ... -> stop()
 * start() s'exécute sur le "JavaFX Application Thread" : c'est le SEUL thread
 * autorisé à modifier l'interface graphique.
 */
public class TodoFxApplication extends Application {

    @Override
    public void start(Stage fenetre) {
        TacheModele modele = new TacheModele();
        TacheVue vue = new TacheVue();
        new TacheControleur(modele, vue);

        fenetre.setTitle("Mes tâches — JavaFX");
        fenetre.setScene(new Scene(vue, 480, 420));
        fenetre.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
