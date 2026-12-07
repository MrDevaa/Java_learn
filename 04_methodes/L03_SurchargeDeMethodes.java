/*
 * =============================================================================
 *  CHAPITRE 4.3 — LA SURCHARGE DE MÉTHODES (OVERLOADING)
 * =============================================================================
 *
 *  SURCHARGER = définir plusieurs méthodes avec le MÊME NOM mais des
 *  PARAMÈTRES DIFFÉRENTS (nombre, type ou ordre des paramètres).
 *
 *  Le compilateur choisit la bonne version selon les arguments de l'appel.
 *
 *  ATTENTION : changer uniquement le TYPE DE RETOUR ne suffit pas !
 *      int calculer(int a)  et  double calculer(int a)  -> ERREUR
 *
 *  Exemple connu : System.out.println est surchargée (int, double, String...).
 */

public class L03_SurchargeDeMethodes {

    public static void main(String[] args) {
        System.out.println(additionner(2, 3));            // version (int, int)
        System.out.println(additionner(2, 3, 4));         // version (int, int, int)
        System.out.println(additionner(2.5, 3.1));        // version (double, double)
        System.out.println(additionner("Bon", "jour"));   // version (String, String)

        afficher(42);
        afficher(3.14);
        afficher("texte");
        afficher('c');
        afficher(5, "fois");
        afficher("fois", 5);

        // Promotion automatique : pas de version (long) -> le compilateur
        // choisit la plus proche compatible : (double)
        afficher(10L);

        // Surcharge utile : valeurs "par défaut" (Java n'a pas de paramètres par défaut)
        System.out.println(prixTTC(100));            // TVA par défaut 20 %
        System.out.println(prixTTC(100, 0.055));     // TVA réduite
    }

    // Même nom, nombre de paramètres différent
    static int additionner(int a, int b) {
        return a + b;
    }

    static int additionner(int a, int b, int c) {
        return a + b + c;
    }

    // Même nom, types différents
    static double additionner(double a, double b) {
        return a + b;
    }

    static String additionner(String a, String b) {
        return a + b;
    }

    static void afficher(int x)    { System.out.println("int : " + x); }
    static void afficher(double x) { System.out.println("double : " + x); }
    static void afficher(String x) { System.out.println("String : " + x); }
    static void afficher(char x)   { System.out.println("char : " + x); }

    // Même types, ordre différent
    static void afficher(int n, String s) { System.out.println("(int, String) : " + n + " " + s); }
    static void afficher(String s, int n) { System.out.println("(String, int) : " + s + " " + n); }

    // Simuler un paramètre par défaut
    static double prixTTC(double prixHT) {
        return prixTTC(prixHT, 0.20);         // appelle l'autre version
    }

    static double prixTTC(double prixHT, double taux) {
        return prixHT * (1 + taux);
    }
}
