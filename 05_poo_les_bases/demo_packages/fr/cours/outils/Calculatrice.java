package fr.cours.outils;

/**
 * Classe publique du package fr.cours.outils : utilisable depuis les autres packages.
 */
public class Calculatrice {

    /** public : utilisable partout */
    public static double additionner(double a, double b) {
        return a + b;
    }

    public static double appliquerRemise(double prix, double pourcentage) {
        verifierPourcentage(pourcentage);
        return prix * (1 - pourcentage / 100);
    }

    /** private : détail interne, invisible hors de cette classe */
    private static void verifierPourcentage(double pourcentage) {
        if (pourcentage < 0 || pourcentage > 100) {
            throw new IllegalArgumentException("Pourcentage invalide : " + pourcentage);
        }
    }

    /** sans modificateur : visible seulement dans le package fr.cours.outils */
    static String version() {
        return "1.0";
    }
}
