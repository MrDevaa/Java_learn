/*
 * =============================================================================
 *  CHAPITRE 6.1 — L'HÉRITAGE (extends, super, protected)
 * =============================================================================
 *
 *  L'HÉRITAGE permet de créer une classe ENFANT (sous-classe) à partir d'une
 *  classe PARENT (super-classe). L'enfant HÉRITE des attributs et méthodes
 *  du parent, et peut :
 *    - en AJOUTER de nouveaux
 *    - REDÉFINIR (override) des méthodes du parent
 *
 *      class Chien extends Animal { ... }
 *
 *  Relation "EST UN" : un Chien EST UN Animal.
 *
 *  Règles importantes en Java :
 *    - Héritage SIMPLE : une classe n'a qu'UN seul parent (pas d'héritage
 *      multiple de classes ; on utilise les interfaces pour ça, voir L04).
 *    - Toute classe hérite (directement ou non) de java.lang.Object.
 *    - Les membres private ne sont PAS accessibles dans l'enfant
 *      (on passe par les getters, ou on utilise protected).
 *    - Les constructeurs ne sont PAS hérités. Le constructeur de l'enfant
 *      doit appeler celui du parent avec super(...) en PREMIÈRE instruction.
 *      Si on ne le fait pas, Java appelle super() (sans argument) automatiquement.
 *
 *  super :
 *    super(...)        -> appelle le constructeur du parent
 *    super.methode()   -> appelle la version du parent d'une méthode redéfinie
 */

public class L01_Heritage {

    public static void main(String[] args) {
        Chien rex = new Chien("Rex", 5, "Labrador");
        Chat felix = new Chat("Félix", 3, true);

        rex.manger();            // héritée d'Animal
        rex.parler();            // redéfinie dans Chien
        rex.rapporter();         // propre à Chien
        System.out.println(rex.decrire());

        felix.manger();
        felix.parler();
        System.out.println(felix.decrire());

        // Ordre d'appel des constructeurs : parent PUIS enfant
        System.out.println("--- Création d'un chiot ---");
        Chiot petit = new Chiot("Pupuce");
        petit.parler();

        // Vérifier les relations d'héritage
        System.out.println("rex instanceof Chien  : " + (rex instanceof Chien));
        System.out.println("rex instanceof Animal : " + (rex instanceof Animal));
        System.out.println("rex instanceof Object : " + (rex instanceof Object));
        System.out.println("Parent de Chien : " + Chien.class.getSuperclass().getSimpleName());

        // super.methode() pour enrichir le comportement du parent
        Employe alice = new Employe("Alice", 3000);
        Manager bob = new Manager("Bob", 4500, 5);
        System.out.println(alice.fiche());
        System.out.println(bob.fiche());
        System.out.println("Salaire annuel de Bob (avec prime) : " + bob.salaireAnnuel());
    }
}

// =============================================================================
class Animal {
    private String nom;              // private : PAS accessible directement dans Chien
    protected int age;               // protected : accessible dans les sous-classes

    Animal(String nom, int age) {
        System.out.println("  [Animal] constructeur pour " + nom);
        this.nom = nom;
        this.age = age;
    }

    String getNom() { return nom; }

    void manger() {
        System.out.println(nom + " mange.");
    }

    void parler() {
        System.out.println(nom + " fait un bruit.");
    }

    String decrire() {
        return nom + ", " + age + " an(s)";
    }
}

class Chien extends Animal {
    private final String race;       // attribut supplémentaire

    Chien(String nom, int age, String race) {
        super(nom, age);             // OBLIGATOIRE en 1re ligne : Animal n'a pas de constructeur vide
        System.out.println("  [Chien] constructeur");
        this.race = race;
    }

    @Override                        // annotation : le compilateur vérifie qu'on redéfinit bien
    void parler() {
        System.out.println(getNom() + " aboie : Wouf !");   // getNom() car nom est private
    }

    void rapporter() {               // nouvelle méthode
        System.out.println(getNom() + " rapporte la balle (il a " + age + " ans)");  // age est protected
    }

    @Override
    String decrire() {
        return "Chien : " + super.decrire() + ", race " + race;   // réutilise la version du parent
    }
}

class Chat extends Animal {
    private final boolean interieur;

    Chat(String nom, int age, boolean interieur) {
        super(nom, age);
        this.interieur = interieur;
    }

    @Override
    void parler() {
        System.out.println(getNom() + " miaule : Miaou !");
    }

    @Override
    String decrire() {
        return "Chat : " + super.decrire() + (interieur ? ", d'intérieur" : ", d'extérieur");
    }
}

// Héritage sur plusieurs niveaux : Chiot -> Chien -> Animal -> Object
class Chiot extends Chien {
    Chiot(String nom) {
        super(nom, 0, "inconnue");
        System.out.println("  [Chiot] constructeur");
    }

    @Override
    void parler() {
        System.out.println(getNom() + " jappe : Wif !");
    }
}

// =============================================================================
class Employe {
    protected final String nom;
    protected double salaire;

    Employe(String nom, double salaire) {
        this.nom = nom;
        this.salaire = salaire;
    }

    String fiche() {
        return nom + " - " + salaire + " €/mois";
    }

    double salaireAnnuel() {
        return salaire * 12;
    }
}

class Manager extends Employe {
    private final int tailleEquipe;

    Manager(String nom, double salaire, int tailleEquipe) {
        super(nom, salaire);
        this.tailleEquipe = tailleEquipe;
    }

    @Override
    String fiche() {
        return super.fiche() + " - manage " + tailleEquipe + " personne(s)";
    }

    @Override
    double salaireAnnuel() {
        return super.salaireAnnuel() + 500 * tailleEquipe;   // prime selon l'équipe
    }
}

/*
 * EXERCICE
 *  Créez une classe Vehicule (marque, vitesseMax) avec une méthode decrire(),
 *  puis Voiture (nombrePortes) et Moto (avecSideCar) qui en héritent et
 *  redéfinissent decrire() en utilisant super.decrire().
 */
