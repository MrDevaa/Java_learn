import java.util.Scanner;

/*
 * =============================================================================
 *  PROJET CHAPITRE 1 — CALCULATRICE EN LIGNE DE COMMANDE
 * =============================================================================
 *
 *  Notions utilisées : variables, types, opérateurs, Scanner, printf,
 *  conditions simples (aperçu du chapitre 2), Math.
 *
 *  Lancement :  java Projet_Calculatrice.java
 */

public class Projet_Calculatrice {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("          CALCULATRICE JAVA             ");
        System.out.println("========================================");

        System.out.print("Premier nombre  : ");
        double a = sc.nextDouble();

        System.out.print("Opérateur (+ - * / % ^) : ");
        String operateur = sc.next();

        System.out.print("Deuxième nombre : ");
        double b = sc.nextDouble();

        double resultat = 0;
        boolean valide = true;

        if (operateur.equals("+")) {
            resultat = a + b;
        } else if (operateur.equals("-")) {
            resultat = a - b;
        } else if (operateur.equals("*")) {
            resultat = a * b;
        } else if (operateur.equals("/")) {
            if (b == 0) {
                System.out.println("Erreur : division par zéro !");
                valide = false;
            } else {
                resultat = a / b;
            }
        } else if (operateur.equals("%")) {
            resultat = a % b;
        } else if (operateur.equals("^")) {
            resultat = Math.pow(a, b);
        } else {
            System.out.println("Opérateur inconnu : " + operateur);
            valide = false;
        }

        if (valide) {
            System.out.println("----------------------------------------");
            System.out.printf("%.2f %s %.2f = %.4f%n", a, operateur, b, resultat);
            System.out.println("----------------------------------------");
        }

        sc.close();
    }
}

/*
 * POUR ALLER PLUS LOIN :
 *  - Recommencer en boucle tant que l'utilisateur ne tape pas "q" (chapitre 2)
 *  - Remplacer les if/else par un switch (chapitre 2)
 *  - Gérer les saisies invalides avec try/catch (chapitre 7)
 */
