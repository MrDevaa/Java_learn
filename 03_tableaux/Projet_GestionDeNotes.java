import java.util.Arrays;
import java.util.Scanner;

/*
 * =============================================================================
 *  PROJET CHAPITRE 3 — GESTION DES NOTES D'UNE CLASSE
 * =============================================================================
 *
 *  Notions utilisées : tableaux 1D et 2D, boucles, switch, Scanner, printf,
 *  Arrays, tri.
 *
 *  Une classe de N élèves, chacun a des notes dans plusieurs matières.
 *      notes[eleve][matiere]
 */

public class Projet_GestionDeNotes {

    static final String[] MATIERES = {"Maths", "Français", "Anglais", "Info"};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] eleves = {"Alice", "Bob", "Chloé", "David", "Emma"};
        double[][] notes = {
            {15, 12, 14, 18},
            {9, 11, 13, 10},
            {17, 16, 15, 19},
            {12, 8, 10, 14},
            {14, 15, 17, 13}
        };

        int choix;
        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Afficher le tableau des notes");
            System.out.println("2. Moyenne de chaque élève");
            System.out.println("3. Moyenne de chaque matière");
            System.out.println("4. Classement des élèves");
            System.out.println("5. Modifier une note");
            System.out.println("0. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();

            switch (choix) {
                case 1 -> afficherTableau(eleves, notes);
                case 2 -> {
                    for (int i = 0; i < eleves.length; i++) {
                        System.out.printf("%-8s : %5.2f%n", eleves[i], moyenne(notes[i]));
                    }
                }
                case 3 -> {
                    for (int m = 0; m < MATIERES.length; m++) {
                        double somme = 0;
                        for (double[] ligne : notes) {
                            somme += ligne[m];
                        }
                        System.out.printf("%-9s : %5.2f%n", MATIERES[m], somme / notes.length);
                    }
                }
                case 4 -> classement(eleves, notes);
                case 5 -> {
                    System.out.print("Numéro de l'élève (1-" + eleves.length + ") : ");
                    int e = sc.nextInt() - 1;
                    System.out.print("Numéro de la matière (1-" + MATIERES.length + ") : ");
                    int m = sc.nextInt() - 1;
                    if (e < 0 || e >= eleves.length || m < 0 || m >= MATIERES.length) {
                        System.out.println("Numéro invalide.");
                    } else {
                        System.out.print("Nouvelle note : ");
                        double n = sc.nextDouble();
                        if (n < 0 || n > 20) {
                            System.out.println("La note doit être entre 0 et 20.");
                        } else {
                            notes[e][m] = n;
                            System.out.println("Note modifiée.");
                        }
                    }
                }
                case 0 -> System.out.println("Au revoir !");
                default -> System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        sc.close();
    }

    static double moyenne(double[] valeurs) {
        double somme = 0;
        for (double v : valeurs) somme += v;
        return somme / valeurs.length;
    }

    static void afficherTableau(String[] eleves, double[][] notes) {
        System.out.printf("%-8s", "Élève");
        for (String m : MATIERES) System.out.printf("%10s", m);
        System.out.println();
        for (int i = 0; i < eleves.length; i++) {
            System.out.printf("%-8s", eleves[i]);
            for (double n : notes[i]) System.out.printf("%10.1f", n);
            System.out.println();
        }
    }

    /** Trie les index des élèves selon leur moyenne (tri par sélection décroissant). */
    static void classement(String[] eleves, double[][] notes) {
        int[] ordre = new int[eleves.length];
        double[] moyennes = new double[eleves.length];
        for (int i = 0; i < eleves.length; i++) {
            ordre[i] = i;
            moyennes[i] = moyenne(notes[i]);
        }
        for (int i = 0; i < ordre.length - 1; i++) {
            int best = i;
            for (int j = i + 1; j < ordre.length; j++) {
                if (moyennes[ordre[j]] > moyennes[ordre[best]]) best = j;
            }
            int tmp = ordre[i];
            ordre[i] = ordre[best];
            ordre[best] = tmp;
        }
        for (int rang = 0; rang < ordre.length; rang++) {
            int e = ordre[rang];
            System.out.printf("%d. %-8s %5.2f%n", rang + 1, eleves[e], moyennes[e]);
        }
        System.out.println("(Moyennes brutes : " + Arrays.toString(moyennes) + ")");
    }
}
