/*
 * =============================================================================
 *  CHAPITRE 1.5 — CONVERSION DE TYPES (CASTING)
 * =============================================================================
 *
 *  1. Conversion IMPLICITE (élargissement / widening) : automatique, sans perte
 *        byte -> short -> int -> long -> float -> double
 *                         char -> int
 *
 *  2. Conversion EXPLICITE (rétrécissement / narrowing) : il faut un CAST,
 *     car on peut perdre de l'information
 *        int x = (int) 9.99;   // 9
 *
 *  3. Conversion String <-> nombres : avec les classes "enveloppes" (wrappers)
 *        Integer.parseInt("42"), Double.parseDouble("3.14"), String.valueOf(42)
 *
 *  Classes enveloppes (wrapper) de chaque primitif :
 *     byte->Byte  short->Short  int->Integer  long->Long
 *     float->Float  double->Double  char->Character  boolean->Boolean
 */

public class L05_ConversionDeTypes {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Conversion implicite (automatique)
        // ---------------------------------------------------------------------
        int entier = 100;
        long grand = entier;          // int -> long : OK
        double decimal = entier;      // int -> double : OK
        System.out.println(grand + " " + decimal);   // 100 100.0

        char c = 'A';
        int code = c;                 // char -> int : 65
        System.out.println("Code de A : " + code);

        // Dans une expression, le type le plus "large" l'emporte
        double resultat = 5 + 2.5;    // int + double -> double
        System.out.println(resultat);

        // ---------------------------------------------------------------------
        // 2) Conversion explicite (cast)
        // ---------------------------------------------------------------------
        double prix = 9.99;
        int prixEntier = (int) prix;  // tronque (n'arrondit PAS) -> 9
        System.out.println("Cast de 9.99 en int : " + prixEntier);
        System.out.println("Arrondi : " + Math.round(prix));   // 10

        int gros = 300;
        byte petit = (byte) gros;     // 300 ne tient pas dans un byte (-128..127)
        System.out.println("(byte) 300 = " + petit + "  (perte de données !)");

        int lettre = 66;
        System.out.println("(char) 66 = " + (char) lettre);    // B

        // Cast utile : division décimale entre deux entiers
        int total = 7, nombre = 2;
        System.out.println("7 / 2 = " + (total / nombre));                    // 3
        System.out.println("(double) 7 / 2 = " + ((double) total / nombre));  // 3.5

        // ---------------------------------------------------------------------
        // 3) String -> nombre
        // ---------------------------------------------------------------------
        int n = Integer.parseInt("42");
        double d = Double.parseDouble("3.14");
        long l = Long.parseLong("9000000000");
        boolean b = Boolean.parseBoolean("true");
        System.out.println((n + 1) + " " + (d * 2) + " " + l + " " + b);

        // Bases différentes
        System.out.println(Integer.parseInt("ff", 16));   // 255
        System.out.println(Integer.parseInt("1010", 2));  // 10
        System.out.println(Integer.toBinaryString(10));   // "1010"
        System.out.println(Integer.toHexString(255));     // "ff"

        // Conversion impossible -> NumberFormatException (voir chapitre exceptions)
        try {
            Integer.parseInt("douze");
        } catch (NumberFormatException e) {
            System.out.println("Impossible de convertir : " + e.getMessage());
        }

        // ---------------------------------------------------------------------
        // 4) Nombre -> String
        // ---------------------------------------------------------------------
        String s1 = String.valueOf(42);
        String s2 = Integer.toString(42);
        String s3 = "" + 42;              // astuce : concaténer avec une chaîne vide
        System.out.println(s1 + s2 + s3); // "424242"

        // ---------------------------------------------------------------------
        // 5) Autoboxing / unboxing : primitif <-> objet enveloppe (automatique)
        // ---------------------------------------------------------------------
        Integer objet = 10;           // autoboxing   : int -> Integer
        int primitif = objet;         // unboxing     : Integer -> int
        System.out.println(objet + primitif);
        // Utile car les collections (ArrayList...) ne stockent que des objets.

        // PIÈGE : comparer deux Integer avec == compare les adresses (au-delà de 127)
        Integer i1 = 1000, i2 = 1000;
        System.out.println("i1 == i2 : " + (i1 == i2));           // false (souvent)
        System.out.println("i1.equals(i2) : " + i1.equals(i2));   // true
    }
}

/*
 * EXERCICES
 *  1. Convertissez "3.7" en int (indice : passez par double).
 *  2. Calculez la moyenne de 3 entiers en obtenant un résultat décimal.
 *  3. Affichez le code Unicode de chaque lettre de votre prénom.
 */
