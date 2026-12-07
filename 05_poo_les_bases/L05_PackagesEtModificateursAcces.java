/*
 * =============================================================================
 *  CHAPITRE 5.5 — PACKAGES, IMPORTS ET MODIFICATEURS D'ACCÈS
 * =============================================================================
 *
 *  PACKAGE = un dossier qui regroupe des classes liées (comme un "espace de
 *  noms"). Il évite les conflits de noms et organise le projet.
 *
 *      package fr.cours.outils;         // 1re ligne du fichier
 *      -> le fichier doit se trouver dans le dossier fr/cours/outils/
 *
 *  Convention : nom de domaine inversé, en minuscules : com.entreprise.projet
 *
 *  IMPORT : utiliser une classe d'un autre package
 *      import java.util.Scanner;        // une classe
 *      import java.util.*;              // toutes les classes du package
 *      import static java.lang.Math.PI; // un membre static
 *  Le package java.lang (String, Math, System...) est importé automatiquement.
 *
 *  MODIFICATEURS D'ACCÈS (qui peut voir quoi ?)
 *  ┌──────────────────────┬─────────┬─────────┬────────────┬──────────┐
 *  │ Modificateur         │ Classe  │ Package │ Sous-classe│ Partout  │
 *  ├──────────────────────┼─────────┼─────────┼────────────┼──────────┤
 *  │ private              │   OUI   │   non   │    non     │   non    │
 *  │ (rien) = "package"   │   OUI   │   OUI   │    non (*) │   non    │
 *  │ protected            │   OUI   │   OUI   │    OUI     │   non    │
 *  │ public               │   OUI   │   OUI   │    OUI     │   OUI    │
 *  └──────────────────────┴─────────┴─────────┴────────────┴──────────┘
 *   (*) sauf si la sous-classe est dans le même package.
 *
 *  Une classe de premier niveau ne peut être que public ou "package".
 *
 *  ---------------------------------------------------------------------------
 *  EXEMPLE COMPLET : le dossier demo_packages/
 *
 *      demo_packages/
 *      └── fr/cours/
 *          ├── app/Application.java       (package fr.cours.app)    <- main
 *          ├── modele/Article.java        (package fr.cours.modele)
 *          └── outils/Calculatrice.java   (package fr.cours.outils)
 *
 *  Pour le compiler et le lancer :
 *      cd demo_packages
 *      javac -d out fr/cours/app/Application.java fr/cours/modele/Article.java fr/cours/outils/Calculatrice.java
 *      java -cp out fr.cours.app.Application
 *
 *    -d out  : met les .class dans le dossier out/ (en respectant les packages)
 *    -cp out : "classpath" = où la JVM cherche les classes
 *    fr.cours.app.Application : nom COMPLET (qualifié) de la classe
 *  ---------------------------------------------------------------------------
 */

import java.time.LocalDate;            // import d'une classe
import static java.lang.Math.sqrt;     // import static : on écrit sqrt() au lieu de Math.sqrt()

public class L05_PackagesEtModificateursAcces {

    public static void main(String[] args) {
        System.out.println("Date du jour : " + LocalDate.now());
        System.out.println("Racine de 49 : " + sqrt(49));

        // Nom complet sans import :
        java.util.Random random = new java.util.Random();
        System.out.println("Nombre aléatoire : " + random.nextInt(100));

        // Démonstration des niveaux d'accès dans le même fichier (= même package)
        Coffre coffre = new Coffre();
        System.out.println(coffre.publique);       // OK
        System.out.println(coffre.protege);        // OK : même package
        System.out.println(coffre.paquet);         // OK : même package
        // System.out.println(coffre.secret);      // ERREUR : private
        System.out.println(coffre.lireSecret());   // OK : via une méthode publique
    }
}

class Coffre {
    public String publique = "public : visible partout";
    protected String protege = "protected : package + sous-classes";
    String paquet = "(package) : visible dans le même package";
    private String secret = "private : visible seulement dans Coffre";

    public String lireSecret() {
        return secret;
    }
}
