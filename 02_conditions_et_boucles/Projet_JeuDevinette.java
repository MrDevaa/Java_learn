import java.util.Random;
import java.util.Scanner;

/*
 * =============================================================================
 *  PROJET CHAPITRE 2 — JEU DU NOMBRE MYSTÈRE
 * =============================================================================
 *
 *  Notions utilisées : while, do...while, if/else, switch, break, continue,
 *  Scanner, Random.
 *
 *  Règles : l'ordinateur choisit un nombre. Le joueur doit le deviner avec
 *  un nombre limité d'essais. Trois niveaux de difficulté.
 */

public class Projet_JeuDevinette {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int meilleurScore = Integer.MAX_VALUE;
        String rejouer;

        System.out.println("=== JEU DU NOMBRE MYSTÈRE ===");

        do {
            System.out.print("Niveau (1 = facile, 2 = moyen, 3 = difficile) : ");
            int niveau = sc.nextInt();

            int max = switch (niveau) {
                case 1 -> 50;
                case 3 -> 1000;
                default -> 100;
            };
            int essaisMax = switch (niveau) {
                case 1 -> 10;
                case 3 -> 10;
                default -> 7;
            };

            int secret = random.nextInt(max) + 1;      // entre 1 et max
            int essais = 0;
            boolean gagne = false;
            System.out.printf("Je pense à un nombre entre 1 et %d. Tu as %d essais.%n", max, essaisMax);

            while (essais < essaisMax) {
                System.out.printf("Essai %d/%d : ", essais + 1, essaisMax);
                if (!sc.hasNextInt()) {
                    System.out.println("Merci d'entrer un nombre entier.");
                    sc.next();                          // on jette la saisie invalide
                    continue;                           // l'essai n'est pas compté
                }
                int proposition = sc.nextInt();
                essais++;

                if (proposition < secret) {
                    System.out.println("C'est plus !");
                } else if (proposition > secret) {
                    System.out.println("C'est moins !");
                } else {
                    gagne = true;
                    break;
                }
            }

            if (gagne) {
                System.out.println("Bravo ! Trouvé en " + essais + " essai(s).");
                if (essais < meilleurScore) {
                    meilleurScore = essais;
                    System.out.println("Nouveau meilleur score !");
                }
            } else {
                System.out.println("Perdu ! Le nombre était " + secret + ".");
            }

            System.out.print("Rejouer ? (o/n) : ");
            rejouer = sc.next();
        } while (rejouer.equalsIgnoreCase("o"));

        if (meilleurScore != Integer.MAX_VALUE) {
            System.out.println("Ton meilleur score : " + meilleurScore + " essai(s).");
        }
        System.out.println("Merci d'avoir joué !");
        sc.close();
    }
}
