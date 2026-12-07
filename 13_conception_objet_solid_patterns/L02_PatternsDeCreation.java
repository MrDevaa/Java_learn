import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/*
 * =============================================================================
 *  CHAPITRE 13.2 — DESIGN PATTERNS DE CRÉATION : Singleton, Factory, Builder
 * =============================================================================
 *
 *  Un DESIGN PATTERN est une solution éprouvée à un problème de conception
 *  récurrent (catalogue du "Gang of Four", 1994).
 *
 *  SINGLETON : une seule instance de la classe dans toute l'application.
 *              (Spring : tous les beans sont des singletons par défaut.)
 *  FACTORY   : une méthode décide QUELLE classe instancier.
 *  BUILDER   : construire pas à pas un objet qui a beaucoup de paramètres,
 *              dont beaucoup optionnels (Lombok @Builder le génère).
 */

public class L02_PatternsDeCreation {

    // =========================================================================
    // SINGLETON — version recommandée : un enum (thread-safe, simple)
    // =========================================================================
    enum Configuration {
        INSTANCE;

        private String environnement = "dev";

        String environnement() { return environnement; }
        void changerEnvironnement(String env) { this.environnement = env; }
    }

    // Version "classique" avec initialisation paresseuse (holder idiom)
    static final class Journal {
        private final List<String> lignes = new ArrayList<>();

        private Journal() { }                              // constructeur privé

        private static final class Holder {
            private static final Journal INSTANCE = new Journal();
        }

        static Journal getInstance() {
            return Holder.INSTANCE;
        }

        synchronized void log(String message) {
            lignes.add(message);
            System.out.println("  [LOG] " + message);
        }
    }

    // =========================================================================
    // FACTORY
    // =========================================================================
    interface Notification {
        void envoyer(String message);
    }

    record EmailNotification(String adresse) implements Notification {
        public void envoyer(String message) { System.out.println("  Email à " + adresse + " : " + message); }
    }

    record SmsNotification(String numero) implements Notification {
        public void envoyer(String message) { System.out.println("  SMS au " + numero + " : " + message); }
    }

    record PushNotification(String appareil) implements Notification {
        public void envoyer(String message) { System.out.println("  Push sur " + appareil + " : " + message); }
    }

    static final class NotificationFactory {
        private NotificationFactory() { }

        static Notification creer(String canal, String destinataire) {
            return switch (canal.toLowerCase()) {
                case "email" -> new EmailNotification(destinataire);
                case "sms" -> new SmsNotification(destinataire);
                case "push" -> new PushNotification(destinataire);
                default -> throw new IllegalArgumentException("Canal inconnu : " + canal);
            };
        }
    }

    // =========================================================================
    // BUILDER
    // =========================================================================
    static final class Pizza {
        private final String taille;                 // obligatoire
        private final String pate;
        private final List<String> garnitures;
        private final boolean supplementFromage;

        private Pizza(Builder b) {
            this.taille = b.taille;
            this.pate = b.pate;
            this.garnitures = List.copyOf(b.garnitures);
            this.supplementFromage = b.supplementFromage;
        }

        static Builder builder(String taille) {
            return new Builder(taille);
        }

        @Override
        public String toString() {
            return "Pizza " + taille + ", pâte " + pate + ", " + garnitures
                    + (supplementFromage ? " + fromage" : "");
        }

        static final class Builder {
            private final String taille;
            private String pate = "classique";       // valeurs par défaut
            private final List<String> garnitures = new ArrayList<>();
            private boolean supplementFromage;

            private Builder(String taille) {
                this.taille = Objects.requireNonNull(taille);
            }

            Builder pate(String pate) {
                this.pate = pate;
                return this;                         // retourne this -> chaînage
            }

            Builder garniture(String garniture) {
                garnitures.add(garniture);
                return this;
            }

            Builder supplementFromage() {
                this.supplementFromage = true;
                return this;
            }

            Pizza build() {
                if (garnitures.isEmpty()) {
                    throw new IllegalStateException("Une pizza sans garniture ?");
                }
                return new Pizza(this);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Singleton :");
        Configuration.INSTANCE.changerEnvironnement("production");
        System.out.println("  Environnement : " + Configuration.INSTANCE.environnement());
        Journal.getInstance().log("Démarrage");
        System.out.println("  Même instance ? " + (Journal.getInstance() == Journal.getInstance()));

        System.out.println("Factory :");
        NotificationFactory.creer("email", "alice@mail.fr").envoyer("Votre colis arrive");
        NotificationFactory.creer("sms", "0601020304").envoyer("Code : 4821");

        System.out.println("Builder :");
        Pizza pizza = Pizza.builder("grande")
                .pate("fine")
                .garniture("tomate")
                .garniture("mozzarella")
                .garniture("basilic")
                .supplementFromage()
                .build();
        System.out.println("  " + pizza);
    }
}
