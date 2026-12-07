/*
 * =============================================================================
 *  CHAPITRE 5.1 — CLASSES ET OBJETS
 * =============================================================================
 *
 *  La Programmation Orientée Objet (POO) organise le code autour d'OBJETS
 *  qui regroupent :
 *    - des DONNÉES   -> les ATTRIBUTS (ou champs)  : ce que l'objet "a"
 *    - des ACTIONS   -> les MÉTHODES               : ce que l'objet "fait"
 *
 *  CLASSE = le plan, le moule      (ex : le plan d'une voiture)
 *  OBJET  = une INSTANCE concrète  (ex : MA voiture rouge)
 *
 *      Voiture maVoiture = new Voiture();
 *        │        │         │
 *        │        │         └─ new crée l'objet en mémoire (sur le tas / heap)
 *        │        └─ variable qui contient la RÉFÉRENCE (l'adresse) de l'objet
 *        └─ type de la variable = la classe
 *
 *  Les 4 piliers de la POO (vus dans ce chapitre et le suivant) :
 *    1. Encapsulation  2. Héritage  3. Polymorphisme  4. Abstraction
 *
 *  Note : dans ce fichier, la classe Voiture est écrite APRÈS la classe
 *  principale. Dans un vrai projet, chaque classe publique a son propre fichier.
 */

public class L01_ClassesEtObjets {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Créer des objets (instancier)
        // ---------------------------------------------------------------------
        Voiture v1 = new Voiture();
        v1.marque = "Peugeot";
        v1.couleur = "rouge";

        Voiture v2 = new Voiture();
        v2.marque = "Renault";
        v2.couleur = "bleue";

        // ---------------------------------------------------------------------
        // 2) Appeler des méthodes : objet.methode()
        // ---------------------------------------------------------------------
        System.out.println(v1.decrire());
        System.out.println(v2.decrire());

        v1.accelerer(50);
        v1.accelerer(30);
        v2.accelerer(90);
        // Chaque objet a SON propre état :
        System.out.println("Vitesse v1 : " + v1.vitesse + " | vitesse v2 : " + v2.vitesse);
        v1.freiner();

        // ---------------------------------------------------------------------
        // 3) Valeurs par défaut des attributs
        // ---------------------------------------------------------------------
        Voiture v3 = new Voiture();
        System.out.println("Marque par défaut : " + v3.marque + ", vitesse : " + v3.vitesse);
        // null pour les objets (String), 0 pour les nombres, false pour boolean

        // ---------------------------------------------------------------------
        // 4) Les variables contiennent des RÉFÉRENCES
        // ---------------------------------------------------------------------
        Voiture v4 = v1;          // v4 et v1 désignent le MÊME objet
        v4.couleur = "verte";
        System.out.println("Couleur de v1 : " + v1.couleur);   // verte !
        System.out.println("v1 == v4 ? " + (v1 == v4));        // true : même objet
        System.out.println("v1 == v2 ? " + (v1 == v2));        // false

        // ---------------------------------------------------------------------
        // 5) null : une variable qui ne désigne aucun objet
        // ---------------------------------------------------------------------
        Voiture aucune = null;
        try {
            aucune.freiner();     // NullPointerException !
        } catch (NullPointerException e) {
            System.out.println("NullPointerException : on ne peut pas appeler une méthode sur null");
        }

        // ---------------------------------------------------------------------
        // 6) Un tableau d'objets
        // ---------------------------------------------------------------------
        Voiture[] garage = {v1, v2, v3};
        for (Voiture v : garage) {
            System.out.println(" - " + v.decrire());
        }

        // ---------------------------------------------------------------------
        // 7) Autre exemple
        // ---------------------------------------------------------------------
        Chien rex = new Chien();
        rex.nom = "Rex";
        rex.age = 4;
        rex.aboyer();
        System.out.println(rex.nom + " a " + rex.ageEnAnneesHumaines() + " ans en années humaines");
    }
}

/**
 * Le "plan" d'une voiture.
 * (Classe non publique : elle peut être dans le même fichier que la classe principale.)
 */
class Voiture {
    // ----- ATTRIBUTS (état de l'objet) -----
    String marque;
    String couleur;
    int vitesse;              // vaut 0 par défaut

    // ----- MÉTHODES (comportement) -----
    void accelerer(int increment) {
        vitesse += increment;
        System.out.println("La " + marque + " roule à " + vitesse + " km/h");
    }

    void freiner() {
        vitesse = 0;
        System.out.println("La " + marque + " est arrêtée");
    }

    String decrire() {
        return "Voiture " + marque + " de couleur " + couleur;
    }
}

class Chien {
    String nom;
    int age;

    void aboyer() {
        System.out.println(nom + " : Wouf !");
    }

    int ageEnAnneesHumaines() {
        return age * 7;
    }
}

/*
 * EXERCICES
 *  1. Créez une classe Rectangle (longueur, largeur) avec les méthodes
 *     aire(), perimetre() et estCarre().
 *  2. Créez 3 rectangles dans un tableau et affichez celui qui a la plus
 *     grande aire.
 */
