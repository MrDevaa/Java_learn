import java.util.Scanner;

/*
 * =============================================================================
 *  CHAPITRE 2.4 — LES BOUCLES while ET do...while
 * =============================================================================
 *
 *  while : répète TANT QUE la condition est vraie. La condition est testée
 *          AVANT chaque tour -> peut ne jamais s'exécuter.
 *
 *      while (condition) { ... }
 *
 *  do...while : la condition est testée APRÈS chaque tour -> s'exécute
 *               AU MOINS UNE FOIS. Idéal pour les menus et la validation.
 *
 *      do { ... } while (condition);      <- ne pas oublier le ;
 *
 *  for  -> nombre de tours connu à l'avance
 *  while -> on ne sait pas combien de tours il faudra
 */

public class L04_WhileEtDoWhile {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) while : compteur
        // ---------------------------------------------------------------------
        int compteur = 1;
        while (compteur <= 5) {
            System.out.println("Tour " + compteur);
            compteur++;                 // IMPORTANT : sinon boucle infinie !
        }

        // ---------------------------------------------------------------------
        // 2) while : tant qu'un objectif n'est pas atteint
        // ---------------------------------------------------------------------
        double epargne = 1000;
        int annees = 0;
        while (epargne < 2000) {
            epargne *= 1.05;            // 5 % d'intérêts par an
            annees++;
        }
        System.out.printf("Il faut %d ans pour doubler l'épargne (%.2f €)%n", annees, epargne);

        // ---------------------------------------------------------------------
        // 3) while : somme des chiffres d'un nombre
        // ---------------------------------------------------------------------
        int n = 98765;
        int sommeChiffres = 0;
        while (n > 0) {
            sommeChiffres += n % 10;    // dernier chiffre
            n /= 10;                    // on retire le dernier chiffre
        }
        System.out.println("Somme des chiffres : " + sommeChiffres);   // 35

        // ---------------------------------------------------------------------
        // 4) while : suite de Fibonacci
        // ---------------------------------------------------------------------
        int a = 0, b = 1;
        while (a < 100) {
            System.out.print(a + " ");
            int suivant = a + b;
            a = b;
            b = suivant;
        }
        System.out.println();

        // ---------------------------------------------------------------------
        // 5) do...while : s'exécute au moins une fois
        // ---------------------------------------------------------------------
        int x = 100;
        do {
            System.out.println("do...while exécuté une fois même si x >= 10 (x = " + x + ")");
        } while (x < 10);

        // ---------------------------------------------------------------------
        // 6) do...while : validation de saisie
        //    Lancez avec :  java L04_WhileEtDoWhile.java demo
        // ---------------------------------------------------------------------
        if (args.length > 0 && args[0].equals("demo")) {
            Scanner sc = new Scanner(System.in);
            int note;
            do {
                System.out.print("Entrez une note entre 0 et 20 : ");
                note = sc.nextInt();
            } while (note < 0 || note > 20);
            System.out.println("Note enregistrée : " + note);
            sc.close();
        }

        // ---------------------------------------------------------------------
        // 7) Boucle infinie volontaire (on en sort avec break, voir L05)
        // ---------------------------------------------------------------------
        int essais = 0;
        while (true) {
            essais++;
            if (essais == 3) {
                break;
            }
        }
        System.out.println("Sorti de la boucle infinie après " + essais + " tours");
    }
}

/*
 * EXERCICES
 *  1. Demandez des nombres jusqu'à ce que l'utilisateur tape 0, puis affichez
 *     la somme et la moyenne.
 *  2. Trouvez le plus petit n tel que 1 + 2 + ... + n > 1000.
 *  3. Inversez un nombre : 12345 -> 54321 (avec % et /).
 */
