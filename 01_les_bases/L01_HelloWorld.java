/*
 * =============================================================================
 *  CHAPITRE 1.1 — HELLO WORLD : COMMENT FONCTIONNE UN PROGRAMME JAVA
 * =============================================================================
 *
 *  Java est un langage :
 *   - COMPILÉ puis INTERPRÉTÉ :
 *        L01_HelloWorld.java  --javac-->  L01_HelloWorld.class (bytecode)  --java-->  exécution
 *     Le bytecode tourne sur la JVM (Java Virtual Machine) : le même .class
 *     fonctionne sur Windows, Linux et Mac ("Write once, run anywhere").
 *   - À TYPAGE STATIQUE : chaque variable a un type déclaré (int, String...).
 *   - ORIENTÉ OBJET : tout le code se trouve dans des CLASSES.
 *
 *  JDK = outils pour développer (javac, java...)  |  JRE/JVM = de quoi exécuter.
 *
 *  Compiler et lancer (dans un terminal, dans ce dossier) :
 *      javac L01_HelloWorld.java      -> crée L01_HelloWorld.class
 *      java L01_HelloWorld            -> exécute la classe
 *  Raccourci (Java 11+) : compiler + lancer en une commande :
 *      java L01_HelloWorld.java
 *
 *  RÈGLE IMPORTANTE : une classe "public" doit être dans un fichier qui porte
 *  EXACTEMENT son nom :  public class L01_HelloWorld  ->  L01_HelloWorld.java
 */

public class L01_HelloWorld {

    /*
     * La méthode main est le POINT D'ENTRÉE du programme.
     *   public  : accessible par la JVM
     *   static  : appelée sans créer d'objet
     *   void    : ne renvoie rien
     *   String[] args : les arguments passés en ligne de commande
     */
    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Afficher du texte
        // ---------------------------------------------------------------------
        System.out.println("Hello World !");      // affiche puis va à la ligne
        System.out.print("Sans retour ");         // n'ajoute PAS de retour à la ligne
        System.out.print("à la ligne");
        System.out.println();                     // juste un retour à la ligne

        System.out.println("Bonjour " + "tout le monde");   // + concatène des chaînes
        System.out.println("2 + 3 = " + (2 + 3));           // parenthèses pour calculer d'abord

        // ---------------------------------------------------------------------
        // 2) Les commentaires
        // ---------------------------------------------------------------------
        // Commentaire sur une ligne

        /* Commentaire
           sur plusieurs lignes */

        /** Commentaire de documentation (Javadoc), placé au-dessus des classes et méthodes. */

        // ---------------------------------------------------------------------
        // 3) Instructions et blocs
        // ---------------------------------------------------------------------
        // - Chaque instruction se termine par un point-virgule ;
        // - Les blocs sont délimités par des accolades { }
        // - Java est sensible à la casse : System != system
        {
            System.out.println("Je suis dans un bloc");
        }

        // ---------------------------------------------------------------------
        // 4) Les arguments de la ligne de commande
        //    Essayez :  java L01_HelloWorld.java Alice Bob
        // ---------------------------------------------------------------------
        System.out.println("Nombre d'arguments reçus : " + args.length);
        for (String arg : args) {
            System.out.println("Argument : " + arg);
        }

        // ---------------------------------------------------------------------
        // 5) Caractères spéciaux (séquences d'échappement)
        // ---------------------------------------------------------------------
        System.out.println("Ligne 1\nLigne 2");          // \n retour à la ligne
        System.out.println("Col1\tCol2\tCol3");          // \t tabulation
        System.out.println("Il a dit \"Bonjour\"");      // \" guillemet
        System.out.println("C:\\Users\\dossier");        // \\ antislash
    }
}

/*
 * EXERCICES
 *  1. Affichez votre prénom, votre âge et votre ville sur une seule ligne.
 *  2. Affichez un petit dessin en ASCII art sur 3 lignes.
 *  3. Lancez le programme avec des arguments et observez le résultat.
 */
