import java.util.List;
import java.util.Map;
import java.util.Optional;

/*
 * =============================================================================
 *  CHAPITRE 9.5 — Optional : EN FINIR AVEC LES NullPointerException
 * =============================================================================
 *
 *  Optional<T> est une "boîte" qui contient UNE valeur OU RIEN.
 *  Une méthode qui renvoie Optional<T> dit clairement : "attention, il est
 *  possible qu'il n'y ait pas de résultat".
 *
 *  Créer :  Optional.of(valeur)          (valeur non null)
 *           Optional.ofNullable(valeur)  (valeur peut être null)
 *           Optional.empty()
 *
 *  Utiliser (sans jamais appeler get() à l'aveugle) :
 *           orElse(défaut), orElseGet(() -> ...), orElseThrow()
 *           map(...), filter(...), ifPresent(...), ifPresentOrElse(...)
 *
 *  BONNES PRATIQUES :
 *   ✔ comme TYPE DE RETOUR d'une méthode de recherche
 *   ✘ pas comme attribut de classe ni comme paramètre de méthode
 *   ✘ ne jamais renvoyer null à la place d'un Optional
 */

public class L05_Optional {

    record Adresse(String ville) { }
    record Client(String nom, Adresse adresse) { }

    private static final Map<Integer, Client> CLIENTS = Map.of(
            1, new Client("Alice", new Adresse("Lyon")),
            2, new Client("Bob", null));

    static Optional<Client> trouverClient(int id) {
        return Optional.ofNullable(CLIENTS.get(id));
    }

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Récupérer la valeur avec une alternative
        // ---------------------------------------------------------------------
        String nom1 = trouverClient(1).map(Client::nom).orElse("Inconnu");
        String nom9 = trouverClient(9).map(Client::nom).orElse("Inconnu");
        System.out.println(nom1 + " / " + nom9);

        // ---------------------------------------------------------------------
        // 2) Chaîner sans aucun "if (x != null)"
        // ---------------------------------------------------------------------
        for (int id : new int[]{1, 2, 9}) {
            String ville = trouverClient(id)
                    .map(Client::adresse)       // peut devenir vide si adresse == null
                    .map(Adresse::ville)
                    .orElse("ville non renseignée");
            System.out.println("Client " + id + " : " + ville);
        }

        // ---------------------------------------------------------------------
        // 3) Agir seulement si présent
        // ---------------------------------------------------------------------
        trouverClient(1).ifPresent(c -> System.out.println("Bonjour " + c.nom()));
        trouverClient(9).ifPresentOrElse(
                c -> System.out.println("Bonjour " + c.nom()),
                () -> System.out.println("Aucun client n°9"));

        // ---------------------------------------------------------------------
        // 4) filter
        // ---------------------------------------------------------------------
        boolean lyonnais = trouverClient(1)
                .filter(c -> c.adresse() != null && "Lyon".equals(c.adresse().ville()))
                .isPresent();
        System.out.println("Alice est lyonnaise ? " + lyonnais);

        // ---------------------------------------------------------------------
        // 5) orElseThrow : quand l'absence est une erreur
        // ---------------------------------------------------------------------
        try {
            trouverClient(42).orElseThrow(() -> new IllegalArgumentException("Client 42 introuvable"));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        // ---------------------------------------------------------------------
        // 6) orElse vs orElseGet : orElseGet n'est évalué QUE si vide
        // ---------------------------------------------------------------------
        String valeur = Optional.of("présent").orElseGet(L05_Optional::calculCouteux);
        System.out.println(valeur + " (calculCouteux n'a pas été appelé)");

        // ---------------------------------------------------------------------
        // 7) Les streams renvoient des Optional
        // ---------------------------------------------------------------------
        Optional<String> plusLong = List.of("chat", "hippopotame", "chien").stream()
                .max((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println("Mot le plus long : " + plusLong.orElseThrow());
    }

    static String calculCouteux() {
        System.out.println("Calcul coûteux...");
        return "défaut";
    }
}
