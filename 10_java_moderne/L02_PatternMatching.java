/*
 * =============================================================================
 *  CHAPITRE 10.2 — PATTERN MATCHING (Java 16 -> 22)
 * =============================================================================
 *
 *  Le "pattern matching" permet de TESTER la forme d'un objet et d'en
 *  EXTRAIRE les données en une seule étape.
 *
 *  1) instanceof avec variable (Java 16)
 *        if (obj instanceof String s) { s.length(); }     // plus de cast !
 *
 *  2) switch avec patterns (Java 21)
 *        switch (obj) {
 *            case Integer i when i > 0 -> ...   // "when" = garde (condition)
 *            case String s             -> ...
 *            case null                 -> ...   // switch peut gérer null
 *            default                   -> ...
 *        }
 *
 *  3) Record patterns (Java 21) : déstructurer un record
 *        if (obj instanceof Point(int x, int y)) { ... }
 *
 *  4) Variables anonymes "_" (Java 22) : ignorer ce dont on n'a pas besoin
 *        case Point(int x, _) -> ...
 *        catch (Exception _) { ... }
 */

public class L02_PatternMatching {

    record Point(int x, int y) { }

    sealed interface Forme permits Cercle, Rectangle, Triangle { }
    record Cercle(Point centre, double rayon) implements Forme { }
    record Rectangle(Point coinHautGauche, double largeur, double hauteur) implements Forme { }
    record Triangle(double base, double hauteur) implements Forme { }

    // -------------------------------------------------------------------------
    // 1) instanceof : avant / après
    // -------------------------------------------------------------------------
    static String decrireAncien(Object obj) {
        if (obj instanceof String) {
            String s = (String) obj;              // cast manuel répétitif
            return "Texte de " + s.length() + " caractères";
        }
        return "Autre";
    }

    static String decrire(Object obj) {
        if (obj instanceof String s && !s.isEmpty()) {
            return "Texte de " + s.length() + " caractères";
        }
        return "Autre";
    }

    // -------------------------------------------------------------------------
    // 2) switch avec patterns, gardes "when" et case null
    // -------------------------------------------------------------------------
    static String analyser(Object valeur) {
        return switch (valeur) {
            case null -> "valeur nulle";
            case Integer i when i < 0 -> "entier négatif " + i;
            case Integer i -> "entier positif " + i;
            case Double d -> "décimal " + d;
            case String s when s.isBlank() -> "chaîne vide";
            case String s -> "chaîne \"" + s + "\"";
            case int[] tableau -> "tableau de " + tableau.length + " entiers";
            case Point(int x, int y) when x == y -> "point sur la diagonale (" + x + ")";
            case Point p -> "point " + p;
            default -> "type non géré : " + valeur.getClass().getSimpleName();
        };
    }

    // -------------------------------------------------------------------------
    // 3) Record patterns imbriqués + switch exhaustif sur une interface scellée
    // -------------------------------------------------------------------------
    static double aire(Forme forme) {
        return switch (forme) {
            case Cercle(_, double r) -> Math.PI * r * r;                   // centre ignoré avec _
            case Rectangle(_, double largeur, double hauteur) -> largeur * hauteur;
            case Triangle(double base, double hauteur) -> base * hauteur / 2;
        };
    }

    static String position(Forme forme) {
        return switch (forme) {
            case Cercle(Point(var x, var y), _) -> "Cercle centré en " + x + "," + y;   // imbriqué
            case Rectangle(Point(int x, int y), _, _) -> "Rectangle depuis " + x + "," + y;
            case Triangle _ -> "Triangle sans position";
        };
    }

    public static void main(String[] args) {
        System.out.println(decrireAncien("Java") + " | " + decrire("Java 25"));

        Object[] valeurs = {42, -7, 3.14, "", "Spring", new int[]{1, 2, 3}, new Point(4, 4), new Point(1, 2), 'c', null};
        for (Object v : valeurs) {
            System.out.println(analyser(v));
        }

        Forme[] formes = {
            new Cercle(new Point(0, 0), 2),
            new Rectangle(new Point(1, 5), 3, 4),
            new Triangle(6, 3)
        };
        for (Forme f : formes) {
            System.out.printf("%-28s aire = %.2f%n", position(f), aire(f));
        }

        // "_" pour une variable obligatoire mais inutilisée
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException _) {
            System.out.println("Pas un nombre (exception ignorée volontairement)");
        }
    }
}
