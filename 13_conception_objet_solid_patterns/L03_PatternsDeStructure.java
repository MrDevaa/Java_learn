/*
 * =============================================================================
 *  CHAPITRE 13.3 — DESIGN PATTERNS DE STRUCTURE : Adapter, Decorator, Facade
 * =============================================================================
 *
 *  ADAPTER   : rendre compatible une classe existante avec l'interface attendue
 *              (comme un adaptateur de prise électrique).
 *  DECORATOR : ajouter des comportements à un objet en l'ENVELOPPANT, sans
 *              modifier sa classe (java.io : new BufferedReader(new FileReader(..))).
 *  FACADE    : offrir une interface SIMPLE devant un ensemble complexe.
 */

public class L03_PatternsDeStructure {

    // =========================================================================
    // ADAPTER
    // =========================================================================
    /** L'interface utilisée par NOTRE application. */
    interface PaiementService {
        boolean payer(String client, double montantEuros);
    }

    /** Une bibliothèque externe qu'on ne peut PAS modifier (autre API, centimes). */
    static class StripeLikeApi {
        String charge(long amountInCents, String customerId) {
            return amountInCents > 0 ? "SUCCESS" : "FAILED";
        }
    }

    /** L'adaptateur traduit notre interface vers l'API externe. */
    static class StripeAdapter implements PaiementService {
        private final StripeLikeApi api;

        StripeAdapter(StripeLikeApi api) {
            this.api = api;
        }

        @Override
        public boolean payer(String client, double montantEuros) {
            long centimes = Math.round(montantEuros * 100);
            return "SUCCESS".equals(api.charge(centimes, client));
        }
    }

    // =========================================================================
    // DECORATOR
    // =========================================================================
    interface Boisson {
        String description();
        double prix();
    }

    record Cafe() implements Boisson {
        public String description() { return "Café"; }
        public double prix() { return 1.50; }
    }

    /** Décorateur de base : enveloppe une autre boisson. */
    abstract static class Supplement implements Boisson {
        protected final Boisson boisson;

        Supplement(Boisson boisson) {
            this.boisson = boisson;
        }
    }

    static class Lait extends Supplement {
        Lait(Boisson b) { super(b); }
        public String description() { return boisson.description() + " + lait"; }
        public double prix() { return boisson.prix() + 0.30; }
    }

    static class Caramel extends Supplement {
        Caramel(Boisson b) { super(b); }
        public String description() { return boisson.description() + " + caramel"; }
        public double prix() { return boisson.prix() + 0.50; }
    }

    // =========================================================================
    // FACADE
    // =========================================================================
    static class Stock { boolean reserver(String produit) { System.out.println("  Stock réservé : " + produit); return true; } }
    static class Livraison { String planifier(String adresse) { System.out.println("  Livraison planifiée : " + adresse); return "COLIS-42"; } }
    static class Email { void confirmer(String client, String colis) { System.out.println("  Email à " + client + " (suivi " + colis + ")"); } }

    /** Le client n'a qu'UNE méthode à appeler. */
    static class CommandeFacade {
        private final Stock stock = new Stock();
        private final PaiementService paiement = new StripeAdapter(new StripeLikeApi());
        private final Livraison livraison = new Livraison();
        private final Email email = new Email();

        boolean commander(String client, String produit, double prix, String adresse) {
            if (!stock.reserver(produit) || !paiement.payer(client, prix)) {
                return false;
            }
            System.out.println("  Paiement accepté : " + prix + " €");
            email.confirmer(client, livraison.planifier(adresse));
            return true;
        }
    }

    public static void main(String[] args) {
        System.out.println("Adapter :");
        PaiementService paiement = new StripeAdapter(new StripeLikeApi());
        System.out.println("  Paiement de 19,99 € : " + paiement.payer("cus_123", 19.99));

        System.out.println("Decorator :");
        Boisson commande = new Caramel(new Lait(new Lait(new Cafe())));
        System.out.printf("  %s = %.2f €%n", commande.description(), commande.prix());

        System.out.println("Facade :");
        boolean ok = new CommandeFacade().commander("alice@mail.fr", "Clavier", 49.9, "12 rue de Java, Paris");
        System.out.println("  Commande réussie ? " + ok);
    }
}
