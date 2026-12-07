import java.util.Arrays;

/*
 * =============================================================================
 *  CHAPITRE 3.3 — LA CLASSE UTILITAIRE java.util.Arrays
 * =============================================================================
 *
 *  Arrays fournit des méthodes prêtes à l'emploi pour les tableaux :
 *      Arrays.toString(t)        afficher
 *      Arrays.sort(t)            trier
 *      Arrays.binarySearch(t, v) chercher (dans un tableau TRIÉ)
 *      Arrays.fill(t, v)         remplir
 *      Arrays.copyOf(t, n)       copier / redimensionner
 *      Arrays.equals(a, b)       comparer le contenu
 *      Arrays.deepToString(m)    afficher un tableau 2D
 */

public class L03_ClasseArrays {

    public static void main(String[] args) {

        int[] nombres = {42, 7, 19, 3, 25, 11};

        // Afficher (sinon println affiche une adresse comme [I@1b6d3586)
        System.out.println("Brut          : " + nombres);
        System.out.println("toString      : " + Arrays.toString(nombres));

        // Trier
        int[] tries = nombres.clone();
        Arrays.sort(tries);
        System.out.println("sort          : " + Arrays.toString(tries));

        // Rechercher (le tableau DOIT être trié)
        int index = Arrays.binarySearch(tries, 19);
        System.out.println("binarySearch 19 -> index " + index);

        // Remplir
        int[] zeros = new int[5];
        Arrays.fill(zeros, 7);
        System.out.println("fill          : " + Arrays.toString(zeros));

        // Copier / agrandir / extraire
        int[] plusGrand = Arrays.copyOf(nombres, 10);          // complété avec des 0
        int[] extrait = Arrays.copyOfRange(nombres, 1, 4);    // index 1 à 3
        System.out.println("copyOf 10     : " + Arrays.toString(plusGrand));
        System.out.println("copyOfRange   : " + Arrays.toString(extrait));

        // Comparer le contenu (== compare les références !)
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};
        System.out.println("a == b        : " + (a == b));              // false
        System.out.println("Arrays.equals : " + Arrays.equals(a, b));  // true

        // Trier des String (ordre alphabétique)
        String[] prenoms = {"Zoé", "alice", "Bob", "chloé"};
        Arrays.sort(prenoms);
        System.out.println("sort String   : " + Arrays.toString(prenoms));   // majuscules d'abord
        Arrays.sort(prenoms, String.CASE_INSENSITIVE_ORDER);
        System.out.println("insensible    : " + Arrays.toString(prenoms));

        // Tableau 2D
        int[][] matrice = {{1, 2}, {3, 4}};
        System.out.println("deepToString  : " + Arrays.deepToString(matrice));

        // Statistiques rapides avec les Streams (aperçu du chapitre 9)
        System.out.println("somme         : " + Arrays.stream(nombres).sum());
        System.out.println("max           : " + Arrays.stream(nombres).max().getAsInt());
        System.out.println("moyenne       : " + Arrays.stream(nombres).average().getAsDouble());
    }
}
