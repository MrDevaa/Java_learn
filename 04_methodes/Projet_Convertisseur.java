import java.util.Scanner;

/*
 * =============================================================================
 *  PROJET CHAPITRE 4 — CONVERTISSEUR D'UNITÉS
 * =============================================================================
 *
 *  Notions utilisées : méthodes, paramètres, valeurs de retour, surcharge,
 *  switch expression, boucle de menu, validation de saisie.
 *
 *  Chaque conversion est une petite méthode : le programme est découpé en
 *  morceaux simples, faciles à lire et à tester.
 */

public class Projet_Convertisseur {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choix;

        do {
            afficherMenu();
            choix = lireEntier(sc, "Votre choix : ");
            if (choix >= 1 && choix <= 6) {
                double valeur = lireDecimal(sc, "Valeur à convertir : ");
                System.out.println(">>> " + convertir(choix, valeur));
            } else if (choix != 0) {
                System.out.println("Choix invalide.");
            }
        } while (choix != 0);

        System.out.println("À bientôt !");
        sc.close();
    }

    // ----------------------------------------------------------- interface ---
    static void afficherMenu() {
        System.out.println();
        System.out.println("===== CONVERTISSEUR =====");
        System.out.println("1. Celsius -> Fahrenheit");
        System.out.println("2. Fahrenheit -> Celsius");
        System.out.println("3. Kilomètres -> Miles");
        System.out.println("4. Miles -> Kilomètres");
        System.out.println("5. Kilogrammes -> Livres");
        System.out.println("6. Euros -> Dollars");
        System.out.println("0. Quitter");
    }

    static int lireEntier(Scanner sc, String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.print("Nombre entier attendu. " + message);
            sc.next();
        }
        return sc.nextInt();
    }

    static double lireDecimal(Scanner sc, String message) {
        System.out.print(message);
        while (!sc.hasNextDouble()) {
            System.out.print("Nombre attendu. " + message);
            sc.next();
        }
        return sc.nextDouble();
    }

    static String convertir(int choix, double v) {
        return switch (choix) {
            case 1 -> formater(v, "°C", celsiusVersFahrenheit(v), "°F");
            case 2 -> formater(v, "°F", fahrenheitVersCelsius(v), "°C");
            case 3 -> formater(v, "km", kmVersMiles(v), "mi");
            case 4 -> formater(v, "mi", milesVersKm(v), "km");
            case 5 -> formater(v, "kg", kgVersLivres(v), "lb");
            case 6 -> formater(v, "€", eurosVersDollars(v), "$");
            default -> "Conversion inconnue";
        };
    }

    // Surcharge : version avec nombre de décimales choisi, et version par défaut (2)
    static String formater(double depart, String uniteDepart, double arrivee, String uniteArrivee) {
        return formater(depart, uniteDepart, arrivee, uniteArrivee, 2);
    }

    static String formater(double depart, String uniteDepart, double arrivee, String uniteArrivee, int decimales) {
        String format = "%." + decimales + "f %s = %." + decimales + "f %s";
        return String.format(format, depart, uniteDepart, arrivee, uniteArrivee);
    }

    // --------------------------------------------------------- conversions ---
    static double celsiusVersFahrenheit(double c) { return c * 9 / 5 + 32; }
    static double fahrenheitVersCelsius(double f) { return (f - 32) * 5 / 9; }
    static double kmVersMiles(double km)          { return km * 0.621371; }
    static double milesVersKm(double miles)       { return miles / 0.621371; }
    static double kgVersLivres(double kg)         { return kg * 2.20462; }
    static double eurosVersDollars(double euros)  { return euros * 1.08; }
}
