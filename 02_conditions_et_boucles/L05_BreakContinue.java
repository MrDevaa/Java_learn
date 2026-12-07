/*
 * =============================================================================
 *  CHAPITRE 2.5 — break, continue ET LES LABELS
 * =============================================================================
 *
 *  break    : sort immédiatement de la boucle (ou du switch)
 *  continue : passe directement au tour suivant
 *  label    : nomme une boucle pour faire break/continue sur une boucle
 *             EXTÉRIEURE (utile avec des boucles imbriquées)
 */

public class L05_BreakContinue {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) break : arrêter dès qu'on a trouvé
        // ---------------------------------------------------------------------
        int[] nombres = {4, 9, 15, 22, 7};
        for (int nombre : nombres) {
            if (nombre > 10) {
                System.out.println("Premier nombre > 10 : " + nombre);
                break;
            }
        }

        // ---------------------------------------------------------------------
        // 2) continue : ignorer certains tours
        // ---------------------------------------------------------------------
        for (int i = 1; i <= 10; i++) {
            if (i % 3 == 0) {
                continue;           // on saute les multiples de 3
            }
            System.out.print(i + " ");
        }
        System.out.println();

        // ---------------------------------------------------------------------
        // 3) Savoir si on a trouvé : variable "drapeau" (flag)
        // ---------------------------------------------------------------------
        String[] utilisateurs = {"alice", "bob", "chloe"};
        String cherche = "david";
        boolean trouve = false;
        for (String u : utilisateurs) {
            if (u.equals(cherche)) {
                trouve = true;
                break;
            }
        }
        System.out.println(cherche + (trouve ? " existe" : " n'existe pas"));

        // ---------------------------------------------------------------------
        // 4) Nombre premier avec break
        // ---------------------------------------------------------------------
        System.out.print("Nombres premiers < 50 : ");
        for (int n = 2; n < 50; n++) {
            boolean premier = true;
            for (int d = 2; d * d <= n; d++) {
                if (n % d == 0) {
                    premier = false;
                    break;          // inutile de continuer à chercher
                }
            }
            if (premier) System.out.print(n + " ");
        }
        System.out.println();

        // ---------------------------------------------------------------------
        // 5) Labels : sortir de DEUX boucles d'un coup
        // ---------------------------------------------------------------------
        int[] liste = {1, 3, 5, 7, 8};
        int cible = 10;
        recherche:                                  // le label
        for (int i = 0; i < liste.length; i++) {
            for (int j = i + 1; j < liste.length; j++) {
                if (liste[i] + liste[j] == cible) {
                    System.out.println("Paire trouvée : " + liste[i] + " + " + liste[j]);
                    break recherche;                // sort des DEUX boucles
                }
            }
        }

        // continue avec label : passe à l'itération suivante de la boucle extérieure
        lignes:
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                if (j == 2) {
                    continue lignes;
                }
                System.out.print("(" + i + "," + j + ") ");
            }
        }
        System.out.println();
        // Conseil : les labels sont rares. Souvent, extraire une méthode avec
        // "return" est plus lisible (chapitre 4).
    }
}

/*
 * EXERCICE
 *  Parcourez un tableau de mots et arrêtez-vous au premier mot de plus de
 *  6 lettres. S'il n'y en a aucun, affichez "aucun mot long".
 */
