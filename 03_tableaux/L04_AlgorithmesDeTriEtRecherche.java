import java.util.Arrays;

/*
 * =============================================================================
 *  CHAPITRE 3.4 — ALGORITHMES CLASSIQUES SUR LES TABLEAUX
 * =============================================================================
 *
 *  En pratique on utilise Arrays.sort(), mais savoir écrire ces algorithmes
 *  est indispensable pour comprendre la programmation (et pour les entretiens).
 *
 *   - Recherche linéaire      : on regarde chaque case          -> O(n)
 *   - Recherche dichotomique  : tableau trié, on coupe en deux  -> O(log n)
 *   - Tri à bulles            : on échange les voisins          -> O(n²)
 *   - Tri par sélection       : on cherche le minimum           -> O(n²)
 *   - Tri par insertion       : comme trier des cartes en main  -> O(n²)
 *
 *  O(...) = "complexité" : comment le temps augmente avec la taille n.
 */

public class L04_AlgorithmesDeTriEtRecherche {

    public static void main(String[] args) {
        int[] donnees = {64, 25, 12, 22, 11, 90, 3};

        // ---- Recherche linéaire ----
        System.out.println("Recherche linéaire de 22 : index " + rechercheLineaire(donnees, 22));
        System.out.println("Recherche linéaire de 99 : index " + rechercheLineaire(donnees, 99));

        // ---- Tris ----
        int[] t1 = donnees.clone();
        triBulles(t1);
        System.out.println("Tri à bulles      : " + Arrays.toString(t1));

        int[] t2 = donnees.clone();
        triSelection(t2);
        System.out.println("Tri par sélection : " + Arrays.toString(t2));

        int[] t3 = donnees.clone();
        triInsertion(t3);
        System.out.println("Tri par insertion : " + Arrays.toString(t3));

        // ---- Recherche dichotomique (sur un tableau trié) ----
        System.out.println("Dichotomie de 25  : index " + rechercheDichotomique(t1, 25));
        System.out.println("Dichotomie de 7   : index " + rechercheDichotomique(t1, 7));
    }

    /** Parcourt le tableau du début à la fin. Renvoie l'index ou -1. */
    static int rechercheLineaire(int[] t, int valeur) {
        for (int i = 0; i < t.length; i++) {
            if (t[i] == valeur) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Le tableau doit être TRIÉ. On regarde le milieu :
     * si la valeur est plus petite, on cherche à gauche, sinon à droite.
     */
    static int rechercheDichotomique(int[] t, int valeur) {
        int debut = 0, fin = t.length - 1;
        while (debut <= fin) {
            int milieu = (debut + fin) / 2;
            if (t[milieu] == valeur) {
                return milieu;
            } else if (t[milieu] < valeur) {
                debut = milieu + 1;
            } else {
                fin = milieu - 1;
            }
        }
        return -1;
    }

    /**
     * Tri à bulles : on compare chaque paire de voisins et on les échange s'ils
     * sont dans le mauvais ordre. Les grands éléments "remontent" comme des bulles.
     */
    static void triBulles(int[] t) {
        for (int i = 0; i < t.length - 1; i++) {
            boolean echange = false;
            for (int j = 0; j < t.length - 1 - i; j++) {
                if (t[j] > t[j + 1]) {
                    int temp = t[j];
                    t[j] = t[j + 1];
                    t[j + 1] = temp;
                    echange = true;
                }
            }
            if (!echange) break;      // déjà trié : on s'arrête
        }
    }

    /** Tri par sélection : on cherche le minimum et on le place au début. */
    static void triSelection(int[] t) {
        for (int i = 0; i < t.length - 1; i++) {
            int indexMin = i;
            for (int j = i + 1; j < t.length; j++) {
                if (t[j] < t[indexMin]) {
                    indexMin = j;
                }
            }
            int temp = t[i];
            t[i] = t[indexMin];
            t[indexMin] = temp;
        }
    }

    /** Tri par insertion : on insère chaque élément à sa place dans la partie déjà triée. */
    static void triInsertion(int[] t) {
        for (int i = 1; i < t.length; i++) {
            int cle = t[i];
            int j = i - 1;
            while (j >= 0 && t[j] > cle) {
                t[j + 1] = t[j];      // on décale vers la droite
                j--;
            }
            t[j + 1] = cle;
        }
    }
}

/*
 * EXERCICES
 *  1. Modifiez triBulles pour trier par ordre DÉCROISSANT.
 *  2. Écrivez une méthode qui fusionne deux tableaux triés en un tableau trié.
 *  3. Comptez le nombre d'échanges effectués par chaque tri.
 */
