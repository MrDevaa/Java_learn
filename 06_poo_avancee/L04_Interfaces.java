import java.util.Arrays;

/*
 * =============================================================================
 *  CHAPITRE 6.4 — LES INTERFACES
 * =============================================================================
 *
 *  Une INTERFACE est un CONTRAT : elle déclare des méthodes qu'une classe
 *  s'engage à fournir. Elle décrit une CAPACITÉ ("peut voler", "est payable",
 *  "est comparable").
 *
 *      interface Volant {
 *          void voler();                 // implicitement public abstract
 *      }
 *      class Oiseau implements Volant { public void voler() { ... } }
 *
 *  Ce qu'une interface peut contenir :
 *    - méthodes abstraites (par défaut)
 *    - constantes (implicitement public static final)
 *    - méthodes default (Java 8)  : avec un corps, héritées par les classes
 *    - méthodes static  (Java 8)  : utilitaires appelées via l'interface
 *    - méthodes private (Java 9)  : aides internes aux méthodes default
 *
 *  UNE classe peut implémenter PLUSIEURS interfaces (≈ héritage multiple) :
 *      class Canard extends Animal implements Volant, Nageur { ... }
 *
 *  CLASSE ABSTRAITE vs INTERFACE :
 *  ┌────────────────────────────┬──────────────────────┬────────────────────┐
 *  │                            │ Classe abstraite     │ Interface          │
 *  ├────────────────────────────┼──────────────────────┼────────────────────┤
 *  │ Combien par classe ?       │ une seule (extends)  │ plusieurs          │
 *  │ Attributs d'instance       │ oui                  │ non (constantes)   │
 *  │ Constructeur               │ oui                  │ non                │
 *  │ Relation                   │ "EST UN"             │ "SAIT FAIRE"       │
 *  └────────────────────────────┴──────────────────────┴────────────────────┘
 */

public class L04_Interfaces {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Plusieurs interfaces sur une même classe
        // ---------------------------------------------------------------------
        Canard donald = new Canard("Donald");
        donald.voler();
        donald.nager();
        donald.atterrir();                      // méthode default héritée de Volant

        // Le type d'une variable peut être une interface
        Volant[] volants = {donald, new Avion("A320")};
        for (Volant v : volants) {
            v.voler();
        }
        System.out.println("Altitude max autorisée : " + Volant.ALTITUDE_MAX + " m");   // constante

        // ---------------------------------------------------------------------
        // 2) Interface = contrat : le code ne dépend pas de la classe concrète
        // ---------------------------------------------------------------------
        MoyenDePaiement[] moyens = {
            new CarteBancaire("1234567812345678"),
            new Paypal("alice@mail.com"),
            new CarteBancaire("8765432187654321")
        };
        for (MoyenDePaiement m : moyens) {
            finaliserCommande(59.90, m);
        }
        System.out.println("Frais pour 200 € : " + MoyenDePaiement.calculerFrais(200));  // static

        // ---------------------------------------------------------------------
        // 3) Une interface standard de Java : Comparable (pour trier)
        // ---------------------------------------------------------------------
        Joueur[] joueurs = {
            new Joueur("Alice", 1200),
            new Joueur("Bob", 3400),
            new Joueur("Chloé", 800)
        };
        Arrays.sort(joueurs);                   // utilise compareTo()
        System.out.println("Classement : " + Arrays.toString(joueurs));

        // ---------------------------------------------------------------------
        // 4) Interface fonctionnelle + lambda (aperçu du chapitre 9)
        // ---------------------------------------------------------------------
        Operation addition = (a, b) -> a + b;   // une lambda implémente l'unique méthode
        Operation produit = (a, b) -> a * b;
        System.out.println("3 + 4 = " + addition.calculer(3, 4));
        System.out.println("3 * 4 = " + produit.calculer(3, 4));
    }

    // Ce code fonctionne avec TOUT moyen de paiement, même ceux créés plus tard
    static void finaliserCommande(double montant, MoyenDePaiement moyen) {
        if (moyen.payer(montant)) {
            System.out.println("Commande validée.");
        }
    }
}

// =============================================================================
interface Volant {
    int ALTITUDE_MAX = 12_000;               // constante (public static final implicite)

    void voler();                            // méthode abstraite (public abstract implicite)

    default void atterrir() {                // méthode default : comportement fourni
        System.out.println(description() + " atterrit en douceur.");
    }

    private String description() {           // méthode private (Java 9+) : aide interne
        return "L'objet volant " + getClass().getSimpleName();
    }
}

interface Nageur {
    void nager();
}

class Canard implements Volant, Nageur {
    private final String nom;

    Canard(String nom) { this.nom = nom; }

    @Override
    public void voler() {                    // les méthodes d'interface sont public : obligatoire
        System.out.println(nom + " vole en battant des ailes.");
    }

    @Override
    public void nager() {
        System.out.println(nom + " nage sur l'étang.");
    }
}

class Avion implements Volant {
    private final String modele;

    Avion(String modele) { this.modele = modele; }

    @Override
    public void voler() {
        System.out.println("L'avion " + modele + " vole à " + ALTITUDE_MAX + " m.");
    }
}

// =============================================================================
interface MoyenDePaiement {
    boolean payer(double montant);

    static double calculerFrais(double montant) {     // méthode static d'interface
        return montant * 0.015;
    }
}

class CarteBancaire implements MoyenDePaiement {
    private final String numero;

    CarteBancaire(String numero) { this.numero = numero; }

    @Override
    public boolean payer(double montant) {
        System.out.printf("%.2f € payés par carte ****%s%n", montant, numero.substring(12));
        return true;
    }
}

class Paypal implements MoyenDePaiement {
    private final String email;

    Paypal(String email) { this.email = email; }

    @Override
    public boolean payer(double montant) {
        System.out.printf("%.2f € payés via PayPal (%s)%n", montant, email);
        return true;
    }
}

// =============================================================================
class Joueur implements Comparable<Joueur> {
    private final String nom;
    private final int score;

    Joueur(String nom, int score) {
        this.nom = nom;
        this.score = score;
    }

    @Override
    public int compareTo(Joueur autre) {
        // négatif si this vient AVANT autre ; ici : score décroissant
        return Integer.compare(autre.score, this.score);
    }

    @Override
    public String toString() {
        return nom + "(" + score + ")";
    }
}

@FunctionalInterface                 // une seule méthode abstraite -> utilisable avec une lambda
interface Operation {
    int calculer(int a, int b);
}

/*
 * EXERCICE
 *  Créez une interface Notifiable avec envoyer(String message), puis les
 *  classes Email, Sms et NotificationPush. Envoyez un message à travers un
 *  tableau de Notifiable.
 */
