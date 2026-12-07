/*
 * =============================================================================
 *  CHAPITRE 4.4 — NOMBRE VARIABLE D'ARGUMENTS (VARARGS)
 * =============================================================================
 *
 *      static int somme(int... nombres)
 *
 *  - Les "..." permettent de passer 0, 1 ou plusieurs arguments.
 *  - Dans la méthode, le paramètre est un TABLEAU (int[] ici).
 *  - Le varargs doit être le DERNIER paramètre, et il ne peut y en avoir qu'un.
 *
 *  Exemples connus : String.format(String format, Object... args),
 *                    System.out.printf(...), Arrays.asList(T... a)
 */

public class L04_Varargs {

    public static void main(String[] args) {
        System.out.println(somme());                  // 0 argument
        System.out.println(somme(5));                 // 1 argument
        System.out.println(somme(1, 2, 3, 4, 5));     // 5 arguments
        System.out.println(somme(new int[]{10, 20})); // on peut aussi passer un tableau

        System.out.println(moyenne(12, 15, 18));
        System.out.println(moyenne());

        afficherListe("Courses", "pain", "lait", "œufs");
        afficherListe("Vide");

        System.out.println(maximum(4, 9, 2, 7));
        System.out.println(concatener(" - ", "a", "b", "c"));
    }

    static int somme(int... nombres) {
        int total = 0;
        for (int n : nombres) {        // nombres est un int[]
            total += n;
        }
        return total;
    }

    static double moyenne(double... notes) {
        if (notes.length == 0) {
            return 0;
        }
        double total = 0;
        for (double n : notes) total += n;
        return total / notes.length;
    }

    // Paramètres "normaux" d'abord, varargs en DERNIER
    static void afficherListe(String titre, String... elements) {
        System.out.println(titre + " (" + elements.length + " éléments)");
        for (String e : elements) {
            System.out.println("  - " + e);
        }
    }

    // Au moins un argument obligatoire : un paramètre fixe + le varargs
    static int maximum(int premier, int... autres) {
        int max = premier;
        for (int n : autres) {
            if (n > max) max = n;
        }
        return max;
    }

    static String concatener(String separateur, String... mots) {
        return String.join(separateur, mots);
    }
}
