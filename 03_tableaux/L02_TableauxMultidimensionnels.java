/*
 * =============================================================================
 *  CHAPITRE 3.2 — TABLEAUX À PLUSIEURS DIMENSIONS ET TABLEAUX IRRÉGULIERS
 * =============================================================================
 *
 *  Un tableau 2D est un "tableau de tableaux" : une grille lignes x colonnes.
 *
 *      int[][] grille = new int[3][4];     // 3 lignes, 4 colonnes
 *      grille[ligne][colonne] = valeur;
 *
 *  Tableau IRRÉGULIER (jagged array) : chaque ligne peut avoir une taille
 *  différente.
 *      int[][] t = new int[3][];
 *      t[0] = new int[2];  t[1] = new int[5]; ...
 */

public class L02_TableauxMultidimensionnels {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Création d'une matrice
        // ---------------------------------------------------------------------
        int[][] matrice = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("Nombre de lignes   : " + matrice.length);
        System.out.println("Nombre de colonnes : " + matrice[0].length);
        System.out.println("Élément [1][2]     : " + matrice[1][2]);   // 6

        // ---------------------------------------------------------------------
        // 2) Parcourir avec deux boucles imbriquées
        // ---------------------------------------------------------------------
        for (int i = 0; i < matrice.length; i++) {
            for (int j = 0; j < matrice[i].length; j++) {
                System.out.print(matrice[i][j] + " ");
            }
            System.out.println();
        }

        // Avec for-each
        for (int[] ligne : matrice) {
            for (int valeur : ligne) {
                System.out.printf("%3d", valeur * 10);
            }
            System.out.println();
        }

        // ---------------------------------------------------------------------
        // 3) Remplir une grille : table de multiplication
        // ---------------------------------------------------------------------
        int[][] table = new int[10][10];
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                table[i][j] = (i + 1) * (j + 1);
            }
        }
        System.out.println("7 x 8 = " + table[6][7]);

        // ---------------------------------------------------------------------
        // 4) Calculs sur les lignes et les colonnes
        // ---------------------------------------------------------------------
        for (int i = 0; i < matrice.length; i++) {
            int sommeLigne = 0;
            for (int j = 0; j < matrice[i].length; j++) {
                sommeLigne += matrice[i][j];
            }
            System.out.println("Somme de la ligne " + i + " : " + sommeLigne);
        }

        int diagonale = 0;
        for (int i = 0; i < matrice.length; i++) {
            diagonale += matrice[i][i];
        }
        System.out.println("Somme de la diagonale : " + diagonale);   // 15

        // ---------------------------------------------------------------------
        // 5) Transposer une matrice (lignes <-> colonnes)
        // ---------------------------------------------------------------------
        int[][] rect = {{1, 2, 3}, {4, 5, 6}};          // 2 x 3
        int[][] transposee = new int[3][2];              // 3 x 2
        for (int i = 0; i < rect.length; i++) {
            for (int j = 0; j < rect[0].length; j++) {
                transposee[j][i] = rect[i][j];
            }
        }
        for (int[] ligne : transposee) {
            System.out.println(java.util.Arrays.toString(ligne));
        }

        // ---------------------------------------------------------------------
        // 6) Tableaux irréguliers (jagged)
        // ---------------------------------------------------------------------
        int[][] triangle = new int[5][];
        for (int i = 0; i < triangle.length; i++) {
            triangle[i] = new int[i + 1];              // ligne i a i+1 cases
            triangle[i][0] = 1;
            triangle[i][i] = 1;
            for (int j = 1; j < i; j++) {
                triangle[i][j] = triangle[i - 1][j - 1] + triangle[i - 1][j];
            }
        }
        System.out.println("Triangle de Pascal :");
        for (int[] ligne : triangle) {
            for (int v : ligne) System.out.print(v + " ");
            System.out.println();
        }

        // ---------------------------------------------------------------------
        // 7) Exemple concret : plateau de morpion
        // ---------------------------------------------------------------------
        char[][] plateau = {
            {'X', 'O', 'X'},
            {' ', 'X', 'O'},
            {'O', ' ', 'X'}
        };
        for (char[] ligne : plateau) {
            System.out.println(" " + ligne[0] + " | " + ligne[1] + " | " + ligne[2]);
        }
        boolean diagonaleX = plateau[0][0] == 'X' && plateau[1][1] == 'X' && plateau[2][2] == 'X';
        System.out.println("X gagne par la diagonale ? " + diagonaleX);

        // ---------------------------------------------------------------------
        // 8) Tableaux à 3 dimensions (plus rare)
        // ---------------------------------------------------------------------
        int[][][] cube = new int[2][3][4];
        System.out.println("Cube : " + cube.length + " x " + cube[0].length + " x " + cube[0][0].length);
    }
}

/*
 * EXERCICES
 *  1. Additionnez deux matrices 3 x 3.
 *  2. Trouvez la valeur maximale d'une matrice et sa position (ligne, colonne).
 *  3. Vérifiez si un joueur a gagné au morpion (lignes, colonnes, diagonales).
 */
