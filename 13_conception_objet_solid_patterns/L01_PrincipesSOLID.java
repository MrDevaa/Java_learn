import java.util.List;

/*
 * =============================================================================
 *  CHAPITRE 13.1 — LES PRINCIPES SOLID : ÉCRIRE DU CODE OBJET PROPRE
 * =============================================================================
 *
 *  S — Single Responsibility  : une classe = UNE seule raison de changer.
 *  O — Open / Closed          : ouverte à l'EXTENSION, fermée à la MODIFICATION.
 *  L — Liskov Substitution    : une sous-classe doit pouvoir remplacer sa mère
 *                               sans surprise.
 *  I — Interface Segregation  : plusieurs petites interfaces valent mieux
 *                               qu'une grosse.
 *  D — Dependency Inversion   : dépendre d'ABSTRACTIONS (interfaces), pas
 *                               de classes concrètes. -> base de Spring (IoC/DI)
 *
 *  Chaque principe est illustré ci-dessous par un "✘ mauvais" et un "✔ bon".
 */

public class L01_PrincipesSOLID {

    // =========================================================================
    // S — RESPONSABILITÉ UNIQUE
    // =========================================================================
    // ✘ Une classe qui calcule, formate ET envoie par email : 3 raisons de changer.
    //   class Facture { double total(); String enHtml(); void envoyerEmail(); }
    //
    // ✔ Une responsabilité par classe :
    record Facture(String client, List<Double> lignes) {
        double total() {
            return lignes.stream().mapToDouble(Double::doubleValue).sum();
        }
    }

    static class FactureFormateur {
        String enTexte(Facture f) {
            return "Facture " + f.client() + " : " + f.total() + " €";
        }
    }

    static class FactureEnvoyeur {
        void envoyer(String contenu, String destinataire) {
            System.out.println("  [email à " + destinataire + "] " + contenu);
        }
    }

    // =========================================================================
    // O — OUVERT / FERMÉ
    // =========================================================================
    // ✘ Ajouter un type de remise = modifier ce if/else à chaque fois :
    //   if (type.equals("NOEL")) ... else if (type.equals("SOLDES")) ...
    //
    // ✔ On AJOUTE une classe sans toucher au code existant :
    interface Remise {
        double appliquer(double montant);
    }

    record RemisePourcentage(double pourcentage) implements Remise {
        public double appliquer(double montant) { return montant * (1 - pourcentage / 100); }
    }

    record RemiseFixe(double valeur) implements Remise {
        public double appliquer(double montant) { return Math.max(0, montant - valeur); }
    }

    // =========================================================================
    // L — SUBSTITUTION DE LISKOV
    // =========================================================================
    // ✘ Classique : Carre extends Rectangle. setLargeur() sur un carré modifie
    //   aussi la hauteur -> un code qui attend un Rectangle est surpris.
    //
    // ✔ Deux formes indépendantes derrière une abstraction commune :
    interface Forme { double aire(); }
    record Rectangle(double largeur, double hauteur) implements Forme {
        public double aire() { return largeur * hauteur; }
    }
    record Carre(double cote) implements Forme {
        public double aire() { return cote * cote; }
    }

    // =========================================================================
    // I — SÉGRÉGATION DES INTERFACES
    // =========================================================================
    // ✘ interface Machine { imprimer(); scanner(); faxer(); }
    //   -> une simple imprimante doit implémenter faxer() en lançant une exception.
    //
    // ✔ Petites interfaces combinables :
    interface Imprimante { void imprimer(String doc); }
    interface Scanner { String scanner(); }

    static class ImprimanteSimple implements Imprimante {
        public void imprimer(String doc) { System.out.println("  Impression : " + doc); }
    }

    static class Multifonction implements Imprimante, Scanner {
        public void imprimer(String doc) { System.out.println("  [MF] Impression : " + doc); }
        public String scanner() { return "document scanné"; }
    }

    // =========================================================================
    // D — INVERSION DES DÉPENDANCES
    // =========================================================================
    // ✘ class ServiceCommande { private MySqlRepository repo = new MySqlRepository(); }
    //   -> impossible de changer de base ou de tester sans MySQL.
    //
    // ✔ Le service dépend d'une INTERFACE, l'implémentation est INJECTÉE :
    interface NotificationSender {
        void notifier(String message);
    }

    static class SmsSender implements NotificationSender {
        public void notifier(String message) { System.out.println("  [SMS] " + message); }
    }

    static class EmailSender implements NotificationSender {
        public void notifier(String message) { System.out.println("  [EMAIL] " + message); }
    }

    static class ServiceCommande {
        private final NotificationSender sender;

        ServiceCommande(NotificationSender sender) {     // INJECTION PAR CONSTRUCTEUR
            this.sender = sender;
        }

        void valider(String reference) {
            sender.notifier("Commande " + reference + " validée");
        }
    }

    public static void main(String[] args) {
        System.out.println("S :");
        Facture f = new Facture("Alice", List.of(19.9, 5.1));
        new FactureEnvoyeur().envoyer(new FactureFormateur().enTexte(f), "alice@mail.fr");

        System.out.println("O :");
        for (Remise r : List.of(new RemisePourcentage(20), new RemiseFixe(15))) {
            System.out.println("  100 € avec " + r + " -> " + r.appliquer(100));
        }

        System.out.println("L :");
        List<Forme> formes = List.of(new Rectangle(2, 5), new Carre(3));
        formes.forEach(forme -> System.out.println("  " + forme + " aire = " + forme.aire()));

        System.out.println("I :");
        List<Imprimante> imprimantes = List.of(new ImprimanteSimple(), new Multifonction());
        imprimantes.forEach(i -> i.imprimer("rapport.pdf"));

        System.out.println("D :");
        new ServiceCommande(new SmsSender()).valider("CMD-1");
        new ServiceCommande(new EmailSender()).valider("CMD-2");
        // C'est exactement ce que fait Spring : il crée les objets et les injecte.
    }
}
