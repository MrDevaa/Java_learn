/*
 * =============================================================================
 *  CHAPITRE 10.5 — JAVA 25 : FICHIERS SOURCE COMPACTS ET main D'INSTANCE
 * =============================================================================
 *
 *  Java 25 (JEP 512) simplifie énormément les PETITS programmes :
 *
 *   - Plus besoin de déclarer une classe : le fichier EST une classe implicite.
 *   - main peut être une méthode d'instance, sans "public static" ni "args".
 *   - La classe java.lang.IO offre IO.println(...) et IO.readln(...).
 *   - Tout le module java.base est importé automatiquement
 *     (List, Map, ArrayList... sans aucun import).
 *
 *  Classique :                                Java 25 :
 *      public class Hello {                      void main() {
 *          public static void main(String[] a){      IO.println("Hello");
 *              System.out.println("Hello");      }
 *          }
 *      }
 *
 *  Idéal pour : apprendre, scripts, prototypes. Dès que le programme grossit,
 *  on revient à de vraies classes, des packages et un outil de build.
 *
 *  Lancer :  java L05_Java25_FichierCompact.java
 *  (Ce fichier n'a volontairement AUCUNE déclaration de classe.)
 */

final List<String> courses = new ArrayList<>();      // attribut de la classe implicite

void main() {
    IO.println("=== Liste de courses (Java 25, fichier compact) ===");

    ajouter("pain");
    ajouter("lait");
    ajouter("pommes");

    // IO.readln affiche une invite puis lit une ligne au clavier.
    String saisie = IO.readln("Ajoutez un article (Entrée pour passer) : ");
    if (saisie != null && !saisie.isBlank()) {
        ajouter(saisie.trim());
    }

    afficher();
}

void ajouter(String article) {
    courses.add(article);
}

void afficher() {
    for (int i = 0; i < courses.size(); i++) {
        IO.println((i + 1) + ". " + courses.get(i));
    }
    IO.println("Total : " + courses.size() + " article(s)");
}
