/**
 * Descripteur de MODULE Java (système de modules, Java 9+).
 * JavaFX est distribué sous forme de modules : on déclare ceux dont on a besoin.
 */
module fr.cours.todofx {
    requires javafx.controls;

    // JavaFX doit pouvoir instancier notre classe Application
    exports fr.cours.todofx;
}
