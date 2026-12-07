import java.util.Scanner;

/*
 * =============================================================================
 *  CHAPITRE 1.4 — ENTRÉES / SORTIES : Scanner, printf, String.format
 * =============================================================================
 *
 *  SORTIE : System.out.println / print / printf
 *  ENTRÉE : la classe Scanner lit ce que l'utilisateur tape au clavier.
 *
 *      import java.util.Scanner;              // en haut du fichier
 *      Scanner sc = new Scanner(System.in);   // System.in = le clavier
 *      int n = sc.nextInt();                  // lit un entier
 *      String ligne = sc.nextLine();          // lit une ligne entière
 *
 *  printf utilise des SPÉCIFICATEURS DE FORMAT :
 *      %d  entier          %f  décimal          %.2f  décimal à 2 chiffres
 *      %s  chaîne          %c  caractère        %b    booléen
 *      %n  retour ligne    %10s  aligné à droite sur 10   %-10s aligné à gauche
 *      %05d  complété avec des zéros            %,d   séparateur de milliers
 */

public class L04_EntreesSorties {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) printf : afficher avec un format
        // ---------------------------------------------------------------------
        String nom = "Bob";
        int age = 30;
        double prix = 1234.5678;

        System.out.printf("Bonjour %s, tu as %d ans.%n", nom, age);
        System.out.printf("Prix : %.2f €%n", prix);             // 1234,57 (selon la langue du système)
        System.out.printf("Avec séparateur : %,.2f%n", prix);
        System.out.printf("Entier sur 5 chiffres : %05d%n", 42);
        System.out.printf("Booléen : %b, caractère : %c%n", true, 'Z');

        // Alignement pour faire des tableaux
        System.out.printf("|%-10s|%10s|%n", "Produit", "Prix");
        System.out.printf("|%-10s|%10.2f|%n", "Clavier", 49.9);
        System.out.printf("|%-10s|%10.2f|%n", "Souris", 19.5);

        // ---------------------------------------------------------------------
        // 2) String.format : même chose, mais renvoie une String
        // ---------------------------------------------------------------------
        String message = String.format("%s a %d ans", nom, age);
        System.out.println(message);
        String message2 = "%s habite à %s".formatted(nom, "Lyon");   // Java 15+
        System.out.println(message2);

        // ---------------------------------------------------------------------
        // 3) Lire au clavier : la démo est dans une méthode pour que le fichier
        //    puisse être lancé sans attendre de saisie.
        //    Lancez avec :  java L04_EntreesSorties.java demo
        // ---------------------------------------------------------------------
        if (args.length > 0 && args[0].equals("demo")) {
            demoScanner();
        } else {
            System.out.println("(Relancez avec l'argument 'demo' pour tester Scanner)");
        }
    }

    static void demoScanner() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quel est ton prénom ? ");
        String prenom = sc.nextLine();              // lit toute la ligne

        System.out.print("Quel est ton âge ? ");
        int age = sc.nextInt();                     // lit un entier

        System.out.print("Quelle est ta taille en mètres (ex : 1,75) ? ");
        double taille = sc.nextDouble();            // lit un décimal (virgule ou point selon la langue)

        // PIÈGE CLASSIQUE : nextInt()/nextDouble() laissent le "Entrée" dans le tampon.
        // Un nextLine() juste après lirait une ligne vide. On "consomme" donc ce retour :
        sc.nextLine();

        System.out.print("Ta ville ? ");
        String ville = sc.nextLine();

        System.out.printf("%s, %d ans, %.2f m, habite à %s.%n", prenom, age, taille, ville);
        System.out.printf("L'an prochain tu auras %d ans.%n", age + 1);

        // Vérifier qu'un entier est bien tapé avant de le lire
        System.out.print("Tape un nombre entier : ");
        if (sc.hasNextInt()) {
            System.out.println("Merci, tu as tapé " + sc.nextInt());
        } else {
            System.out.println("Ce n'est pas un entier : " + sc.next());
        }

        sc.close();   // libère la ressource (ferme aussi System.in : à faire une seule fois, à la fin)
    }
}

/*
 * EXERCICES
 *  1. Demandez le prix HT d'un article et affichez le prix TTC (TVA 20 %)
 *     avec 2 décimales.
 *  2. Demandez 3 notes et affichez la moyenne.
 *  3. Affichez un ticket de caisse aligné avec printf.
 */
