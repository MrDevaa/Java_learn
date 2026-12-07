/*
 * =============================================================================
 *  CHAPITRE 1.6 — LES CHAÎNES DE CARACTÈRES : String et StringBuilder
 * =============================================================================
 *
 *  String est une CLASSE (type référence), pas un primitif.
 *  Une String est IMMUABLE : une fois créée, elle ne change plus. Chaque
 *  "modification" (concat, toUpperCase...) crée une NOUVELLE String.
 *
 *  StringBuilder est MODIFIABLE (mutable) : idéal pour construire une chaîne
 *  morceau par morceau (dans une boucle par exemple).
 *
 *  !!! Comparer des String : toujours .equals(), jamais == !!!
 *     ==      compare les ADRESSES (est-ce le même objet ?)
 *     equals  compare le CONTENU
 */

public class L06_ChainesDeCaracteres {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Création
        // ---------------------------------------------------------------------
        String s1 = "Bonjour";                  // littéral (stocké dans le "String pool")
        String s2 = new String("Bonjour");      // nouvel objet (à éviter)
        String vide = "";

        // ---------------------------------------------------------------------
        // 2) == vs equals (PIÈGE N°1 des débutants)
        // ---------------------------------------------------------------------
        String s3 = "Bonjour";
        System.out.println("s1 == s3      : " + (s1 == s3));       // true  (même objet du pool)
        System.out.println("s1 == s2      : " + (s1 == s2));       // false (objets différents)
        System.out.println("s1.equals(s2) : " + s1.equals(s2));    // true  (même contenu)
        System.out.println("equalsIgnoreCase : " + "JAVA".equalsIgnoreCase("java"));

        // ---------------------------------------------------------------------
        // 3) Méthodes essentielles
        // ---------------------------------------------------------------------
        String texte = "  Apprendre Java  ";
        System.out.println("length      : " + texte.length());
        System.out.println("trim        : [" + texte.trim() + "]");       // enlève les espaces autour
        System.out.println("strip       : [" + texte.strip() + "]");      // idem, gère l'Unicode (Java 11)
        System.out.println("toUpperCase : " + texte.toUpperCase());
        System.out.println("toLowerCase : " + texte.toLowerCase());

        String mot = "Programmation";
        System.out.println("charAt(0)        : " + mot.charAt(0));          // P
        System.out.println("indexOf(\"gram\")  : " + mot.indexOf("gram"));  // 3
        System.out.println("indexOf('z')     : " + mot.indexOf('z'));       // -1 = absent
        System.out.println("substring(3)     : " + mot.substring(3));       // grammation
        System.out.println("substring(0, 3)  : " + mot.substring(0, 3));    // Pro (3 exclu)
        System.out.println("contains(\"mat\")  : " + mot.contains("mat"));
        System.out.println("startsWith(\"Pro\"): " + mot.startsWith("Pro"));
        System.out.println("endsWith(\"tion\") : " + mot.endsWith("tion"));
        System.out.println("replace          : " + mot.replace("m", "M"));
        System.out.println("isEmpty / isBlank: " + vide.isEmpty() + " / " + "   ".isBlank());
        System.out.println("repeat           : " + "ha".repeat(3));         // Java 11
        System.out.println("compareTo        : " + "abricot".compareTo("banane"));  // < 0 : avant

        // ---------------------------------------------------------------------
        // 4) Découper et assembler
        // ---------------------------------------------------------------------
        String csv = "pomme,banane,kiwi";
        String[] fruits = csv.split(",");
        System.out.println("Nombre de fruits : " + fruits.length);
        for (String f : fruits) {
            System.out.println(" - " + f);
        }
        System.out.println(String.join(" | ", fruits));

        // ---------------------------------------------------------------------
        // 5) Parcourir les caractères
        // ---------------------------------------------------------------------
        int voyelles = 0;
        for (int i = 0; i < mot.length(); i++) {
            char c = Character.toLowerCase(mot.charAt(i));
            if ("aeiouy".indexOf(c) != -1) {
                voyelles++;
            }
        }
        System.out.println("Voyelles dans " + mot + " : " + voyelles);

        for (char c : "abc".toCharArray()) {
            System.out.print(c + " ");
        }
        System.out.println();

        // Méthodes utiles de Character
        System.out.println(Character.isDigit('7') + " " + Character.isLetter('a')
                + " " + Character.isUpperCase('A') + " " + Character.isWhitespace(' '));

        // ---------------------------------------------------------------------
        // 6) Immuabilité
        // ---------------------------------------------------------------------
        String original = "java";
        original.toUpperCase();                 // le résultat est perdu !
        System.out.println(original);           // java
        original = original.toUpperCase();      // il faut réaffecter
        System.out.println(original);           // JAVA

        // ---------------------------------------------------------------------
        // 7) StringBuilder : chaîne modifiable et performante
        // ---------------------------------------------------------------------
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");          // ajoute à la fin
        sb.append('!').append(" ").append(2026);   // on peut enchaîner
        sb.insert(0, ">> ");          // insère au début
        System.out.println(sb);       // >> Hello World! 2026
        sb.reverse();
        System.out.println(sb);
        sb.reverse();
        sb.setLength(sb.length() - 5);   // tronque
        System.out.println(sb.toString());

        // Dans une boucle, StringBuilder est BEAUCOUP plus rapide que +
        StringBuilder nombres = new StringBuilder();
        for (int i = 1; i <= 10; i++) {
            nombres.append(i);
            if (i < 10) nombres.append(", ");
        }
        System.out.println(nombres);

        // StringBuffer : comme StringBuilder mais synchronisé (multi-thread), plus lent.

        // ---------------------------------------------------------------------
        // 8) Text blocks (Java 15+) : chaînes sur plusieurs lignes
        // ---------------------------------------------------------------------
        String json = """
                {
                  "nom": "Alice",
                  "age": 30
                }
                """;
        System.out.print(json);

        // ---------------------------------------------------------------------
        // MINI-EXEMPLE : palindrome
        // ---------------------------------------------------------------------
        String phrase = "Esope reste ici et se repose";
        String nettoyee = phrase.replace(" ", "").toLowerCase();
        String inverse = new StringBuilder(nettoyee).reverse().toString();
        System.out.println("'" + phrase + "' est un palindrome ? " + nettoyee.equals(inverse));
    }
}

/*
 * EXERCICES
 *  1. Comptez le nombre de mots dans une phrase.
 *  2. Transformez "jean dupont" en "Dupont Jean".
 *  3. Créez les initiales d'un nom complet : "Ada Lovelace" -> "A.L."
 *  4. Inversez chaque mot d'une phrase sans inverser l'ordre des mots.
 */
