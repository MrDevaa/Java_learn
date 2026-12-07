/*
 * =============================================================================
 *  CHAPITRE 5.2 — LES CONSTRUCTEURS ET LE MOT-CLÉ this
 * =============================================================================
 *
 *  Un CONSTRUCTEUR est une méthode spéciale appelée AUTOMATIQUEMENT par new.
 *  Il sert à INITIALISER l'objet.
 *    - même nom que la classe
 *    - AUCUN type de retour (même pas void)
 *    - peut être SURCHARGÉ (plusieurs constructeurs)
 *
 *  Constructeur par défaut : si on n'écrit AUCUN constructeur, Java en
 *  fournit un vide, sans paramètre. Dès qu'on en écrit un, il disparaît.
 *
 *  this = référence vers l'objet courant. Utilisé pour :
 *    1. distinguer un attribut d'un paramètre de même nom : this.nom = nom;
 *    2. appeler un autre constructeur de la même classe : this(...)
 *       (doit être la PREMIÈRE instruction du constructeur)
 *    3. passer l'objet courant à une autre méthode : autre.ajouter(this)
 *    4. renvoyer l'objet courant (chaînage) : return this;
 */

public class L02_ConstructeursEtThis {

    public static void main(String[] args) {

        // Les différents constructeurs (surcharge)
        Personne alice = new Personne("Alice", 30, "Paris");
        Personne bob = new Personne("Bob", 25);          // ville par défaut
        Personne inconnu = new Personne();               // tout par défaut

        System.out.println(alice.sePresenter());
        System.out.println(bob.sePresenter());
        System.out.println(inconnu.sePresenter());

        alice.anniversaire();
        System.out.println("Après l'anniversaire : " + alice.age + " ans");

        // this passé en argument
        alice.devenirAmiAvec(bob);
        System.out.println(bob.nom + " a " + bob.nombreAmis + " ami(s)");

        // Chaînage de méthodes grâce à "return this"
        Commande cmd = new Commande("CMD-001")
                .ajouter("Clavier", 49.90)
                .ajouter("Souris", 19.90)
                .ajouter("Tapis", 9.90);
        cmd.afficher();

        // Validation dans le constructeur
        try {
            new Produit("", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Création refusée : " + e.getMessage());
        }
        Produit p = new Produit("Écran", 189.0);
        System.out.println(p.nom + " : " + p.prix + " €");
    }
}

class Personne {
    String nom;
    int age;
    String ville;
    int nombreAmis;

    // Constructeur complet
    Personne(String nom, int age, String ville) {
        this.nom = nom;         // this.nom = l'attribut ; nom = le paramètre
        this.age = age;
        this.ville = ville;
        System.out.println("  [constructeur] création de " + nom);
    }

    // Constructeur avec moins de paramètres -> appelle le constructeur complet
    Personne(String nom, int age) {
        this(nom, age, "Inconnue");       // this(...) : PREMIÈRE instruction
    }

    // Constructeur sans paramètre
    Personne() {
        this("Anonyme", 0);
    }

    String sePresenter() {
        return "Je m'appelle " + nom + ", j'ai " + age + " ans, j'habite à " + ville + ".";
    }

    void anniversaire() {
        age++;                  // this.age++ (this est implicite quand il n'y a pas d'ambiguïté)
    }

    void devenirAmiAvec(Personne autre) {
        this.nombreAmis++;
        autre.recevoirAmi(this);          // on passe l'objet courant
    }

    void recevoirAmi(Personne ami) {
        nombreAmis++;
        System.out.println(nom + " et " + ami.nom + " sont maintenant amis");
    }
}

class Commande {
    String reference;
    double total;
    int nbArticles;

    Commande(String reference) {
        this.reference = reference;
    }

    Commande ajouter(String article, double prix) {
        total += prix;
        nbArticles++;
        System.out.println("  + " + article);
        return this;                      // permet d'enchaîner les appels
    }

    void afficher() {
        System.out.printf("Commande %s : %d article(s), total %.2f €%n", reference, nbArticles, total);
    }
}

class Produit {
    String nom;
    double prix;

    Produit(String nom, double prix) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("le nom est obligatoire");
        }
        if (prix < 0) {
            throw new IllegalArgumentException("le prix ne peut pas être négatif");
        }
        this.nom = nom;
        this.prix = prix;
    }
}

/*
 * EXERCICE
 *  Créez une classe Etudiant avec deux constructeurs :
 *    Etudiant(String nom)               -> notes vides
 *    Etudiant(String nom, double[] notes)
 *  et les méthodes moyenne() et meilleureNote().
 */
