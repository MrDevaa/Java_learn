import java.util.List;

/*
 * =============================================================================
 *  CHAPITRE 5.6 — final, OBJETS IMMUABLES ET RECORDS
 * =============================================================================
 *
 *  final signifie "ne peut plus changer" :
 *    - variable final   : ne peut être affectée qu'une fois (constante)
 *    - attribut final   : doit être initialisé dans le constructeur, puis fixe
 *    - méthode final    : ne peut pas être redéfinie dans une sous-classe (ch. 6)
 *    - classe final     : ne peut pas avoir de sous-classe (ex : String)
 *
 *  Un objet IMMUABLE ne change plus après sa création (comme String).
 *  Avantages : plus simple à comprendre, sûr à partager, pas d'effet de bord.
 *
 *  RECORD (Java 16+) : une classe immuable "porteuse de données" écrite en
 *  UNE ligne. Java génère automatiquement :
 *    - les attributs private final
 *    - le constructeur
 *    - les accesseurs (x() et non getX())
 *    - equals(), hashCode() et toString()
 *
 *      record Point(int x, int y) { }
 */

public class L06_FinalEtRecords {

    public static void main(String[] args) {

        // ---------------------------------------------------------------------
        // 1) Variable final
        // ---------------------------------------------------------------------
        final double TVA = 0.20;
        // TVA = 0.10;                     // ERREUR : final

        // ATTENTION : final sur une référence = la RÉFÉRENCE est fixe,
        // pas forcément le CONTENU de l'objet
        final int[] tableau = {1, 2, 3};
        tableau[0] = 99;                   // autorisé : on modifie le contenu
        // tableau = new int[5];           // ERREUR : on ne peut pas changer de tableau
        System.out.println("TVA = " + TVA + ", tableau[0] = " + tableau[0]);

        // ---------------------------------------------------------------------
        // 2) Classe immuable écrite "à la main"
        // ---------------------------------------------------------------------
        Adresse a1 = new Adresse("10 rue de la Paix", "Paris", "75002");
        Adresse a2 = a1.avecVille("Lyon");          // "modifier" = créer un nouvel objet
        System.out.println(a1);
        System.out.println(a2);

        // ---------------------------------------------------------------------
        // 3) Le même concept avec un record : beaucoup plus court !
        // ---------------------------------------------------------------------
        Coordonnee paris = new Coordonnee(48.85, 2.35);
        Coordonnee paris2 = new Coordonnee(48.85, 2.35);

        System.out.println(paris);                     // toString généré
        System.out.println("latitude : " + paris.latitude());  // accesseur généré
        System.out.println("equals : " + paris.equals(paris2)); // true : compare le contenu
        System.out.println("== : " + (paris == paris2));        // false : objets différents

        // ---------------------------------------------------------------------
        // 4) Record avec validation et méthodes
        // ---------------------------------------------------------------------
        Article clavier = new Article("Clavier", 49.90, 3);
        System.out.println(clavier + " -> total " + clavier.total() + " €");
        Article promo = clavier.avecPrix(39.90);
        System.out.println(promo);

        try {
            new Article("Souris", -10, 1);
        } catch (IllegalArgumentException e) {
            System.out.println("Refusé : " + e.getMessage());
        }

        // Méthode static dans un record
        Article gratuit = Article.cadeau("Autocollant");
        System.out.println(gratuit);

        // ---------------------------------------------------------------------
        // 5) Un record pour renvoyer plusieurs valeurs depuis une méthode
        // ---------------------------------------------------------------------
        Statistiques s = calculer(List.of(12, 15, 9, 18, 14));
        System.out.printf("min = %d, max = %d, moyenne = %.2f%n", s.min(), s.max(), s.moyenne());

        // ---------------------------------------------------------------------
        // 6) Record "déstructuré" avec le pattern matching (Java 21)
        // ---------------------------------------------------------------------
        Object obj = new Coordonnee(45.76, 4.83);
        if (obj instanceof Coordonnee(double lat, double lon)) {
            System.out.println("Latitude " + lat + ", longitude " + lon);
        }
    }

    // Record local à la classe (un record peut être déclaré dans une classe)
    record Statistiques(int min, int max, double moyenne) { }

    static Statistiques calculer(List<Integer> valeurs) {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE, somme = 0;
        for (int v : valeurs) {
            min = Math.min(min, v);
            max = Math.max(max, v);
            somme += v;
        }
        return new Statistiques(min, max, (double) somme / valeurs.size());
    }
}

/** Classe immuable écrite à la main : comparez avec le record Coordonnee ! */
final class Adresse {                       // final : pas de sous-classe qui casserait l'immuabilité
    private final String rue;
    private final String ville;
    private final String codePostal;

    Adresse(String rue, String ville, String codePostal) {
        this.rue = rue;
        this.ville = ville;
        this.codePostal = codePostal;
    }

    String getRue() { return rue; }
    String getVille() { return ville; }
    String getCodePostal() { return codePostal; }
    // Pas de setters !

    Adresse avecVille(String nouvelleVille) {
        return new Adresse(rue, nouvelleVille, codePostal);
    }

    @Override
    public String toString() {
        return rue + ", " + codePostal + " " + ville;
    }
}

/** Un record : tout est généré automatiquement. */
record Coordonnee(double latitude, double longitude) { }

record Article(String nom, double prix, int quantite) {

    // Constructeur "compact" : sert à valider (les affectations sont automatiques)
    Article {
        if (prix < 0) {
            throw new IllegalArgumentException("prix négatif : " + prix);
        }
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("nom obligatoire");
        }
    }

    double total() {
        return prix * quantite;
    }

    Article avecPrix(double nouveauPrix) {
        return new Article(nom, nouveauPrix, quantite);
    }

    static Article cadeau(String nom) {
        return new Article(nom, 0, 1);
    }
}
