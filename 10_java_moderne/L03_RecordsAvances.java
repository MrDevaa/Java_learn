import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/*
 * =============================================================================
 *  CHAPITRE 10.3 — LES RECORDS EN PROFONDEUR (Java 16)
 * =============================================================================
 *
 *  Un record est une classe de DONNÉES IMMUABLE en une ligne :
 *
 *      record Personne(String nom, int age) { }
 *
 *  Le compilateur génère automatiquement :
 *      - des attributs private final        (nom, age)
 *      - le constructeur "canonique"        Personne(String nom, int age)
 *      - les accesseurs                      nom(), age()   (pas getNom() !)
 *      - equals(), hashCode(), toString()
 *
 *  On peut y ajouter :
 *      - un constructeur COMPACT pour valider / normaliser
 *      - d'autres constructeurs (qui appellent this(...))
 *      - des méthodes, des méthodes statiques ("fabriques")
 *      - implémenter des interfaces
 *  Impossible : hériter d'une classe (un record est final) ou ajouter des
 *  attributs d'instance.
 *
 *  Usages typiques : DTO d'API REST, résultats de calcul, clés de Map,
 *  valeurs métier (Montant, Email, Coordonnees...).
 */

public class L03_RecordsAvances {

    // -------------------------------------------------------------------------
    // 1) Constructeur compact : validation et normalisation
    // -------------------------------------------------------------------------
    record Email(String valeur) {
        Email {                                       // pas de parenthèses !
            Objects.requireNonNull(valeur, "email obligatoire");
            valeur = valeur.trim().toLowerCase();     // normalisation
            if (!valeur.contains("@")) {
                throw new IllegalArgumentException("Email invalide : " + valeur);
            }
        }

        String domaine() {
            return valeur.substring(valeur.indexOf('@') + 1);
        }
    }

    // -------------------------------------------------------------------------
    // 2) Value object avec méthodes "with" (immuable : on renvoie une copie)
    // -------------------------------------------------------------------------
    record Montant(long centimes, String devise) implements Comparable<Montant> {

        static Montant euros(double valeur) {                 // méthode fabrique
            return new Montant(Math.round(valeur * 100), "EUR");
        }

        Montant plus(Montant autre) {
            verifierDevise(autre);
            return new Montant(centimes + autre.centimes, devise);
        }

        Montant fois(int quantite) {
            return new Montant(centimes * quantite, devise);
        }

        private void verifierDevise(Montant autre) {
            if (!devise.equals(autre.devise)) {
                throw new IllegalArgumentException("Devises différentes");
            }
        }

        @Override
        public int compareTo(Montant autre) {
            verifierDevise(autre);
            return Long.compare(centimes, autre.centimes);
        }

        @Override
        public String toString() {                            // on peut redéfinir
            return String.format("%d,%02d %s", centimes / 100, centimes % 100, devise);
        }
    }

    // -------------------------------------------------------------------------
    // 3) Copie défensive : un record contenant une liste reste immuable
    // -------------------------------------------------------------------------
    record Commande(String reference, List<String> articles) {
        Commande {
            articles = List.copyOf(articles);   // copie immuable
        }

        Commande avecArticle(String article) {
            List<String> nouvelle = new ArrayList<>(articles);
            nouvelle.add(article);
            return new Commande(reference, nouvelle);
        }
    }

    // -------------------------------------------------------------------------
    // 4) Record générique et record local
    // -------------------------------------------------------------------------
    record Resultat<T>(T valeur, long dureeMs) { }

    public static void main(String[] args) {
        Email email = new Email("  Alice@Exemple.FR ");
        System.out.println(email + " | domaine : " + email.domaine());

        try {
            new Email("pas-un-email");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        Montant panier = Montant.euros(19.99).fois(3).plus(Montant.euros(5));
        System.out.println("Panier : " + panier);
        System.out.println("Égalité par valeur : " + Montant.euros(10).equals(Montant.euros(10)));

        Commande c1 = new Commande("CMD-1", List.of("Livre"));
        Commande c2 = c1.avecArticle("Stylo");
        System.out.println(c1 + "\n" + c2);

        // Record LOCAL : défini dans une méthode, pour un calcul intermédiaire
        record Statistique(String nom, double valeur) { }
        var stats = List.of(new Statistique("min", 2), new Statistique("max", 18));
        stats.forEach(s -> System.out.println(s.nom() + " = " + s.valeur()));

        Resultat<String> r = new Resultat<>("OK", 12);
        System.out.println(r);
    }
}
