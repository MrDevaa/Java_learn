import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/*
 * =============================================================================
 *  CHAPITRE 6.6 — CLASSES IMBRIQUÉES, INTERNES, LOCALES ET ANONYMES
 * =============================================================================
 *
 *  On peut déclarer une classe À L'INTÉRIEUR d'une autre :
 *
 *  1. Classe imbriquée STATIQUE (static nested class)
 *     -> liée à la classe externe, pas à un objet. Ex : Map.Entry, Builder.
 *  2. Classe INTERNE (inner class, non static)
 *     -> liée à UN objet de la classe externe, accède à ses attributs.
 *  3. Classe LOCALE : déclarée dans une méthode.
 *  4. Classe ANONYME : classe sans nom, créée et instanciée en une fois.
 *     -> souvent remplacée par une lambda (chapitre 9) quand l'interface
 *        n'a qu'une méthode.
 *
 *  Intérêt : regrouper des classes qui ne servent qu'à une autre classe,
 *  et améliorer l'encapsulation.
 */

public class L06_ClassesInternesEtAnonymes {

    // -------------------------------------------------------------------------
    // 1) Classe imbriquée STATIQUE : le patron "Builder"
    // -------------------------------------------------------------------------
    static class Pizza {
        private final String taille;
        private final List<String> garnitures;

        private Pizza(Builder b) {
            this.taille = b.taille;
            this.garnitures = b.garnitures;
        }

        @Override
        public String toString() {
            return "Pizza " + taille + " avec " + garnitures;
        }

        static class Builder {                     // classe imbriquée dans une classe imbriquée
            private String taille = "moyenne";
            private final List<String> garnitures = new ArrayList<>();

            Builder taille(String taille) {
                this.taille = taille;
                return this;
            }

            Builder ajouter(String garniture) {
                garnitures.add(garniture);
                return this;
            }

            Pizza construire() {
                return new Pizza(this);
            }
        }
    }

    // -------------------------------------------------------------------------
    // 2) Classe INTERNE : accède aux attributs de l'objet externe
    // -------------------------------------------------------------------------
    static class Playlist implements Iterable<String> {
        private final String nom;
        private final String[] titres;

        Playlist(String nom, String... titres) {
            this.nom = nom;
            this.titres = titres;
        }

        @Override
        public Iterator<String> iterator() {
            return new Parcours();                // crée un objet de la classe interne
        }

        // Classe interne (pas static) : elle "voit" titres et nom de SA playlist
        private class Parcours implements Iterator<String> {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < titres.length;
            }

            @Override
            public String next() {
                return nom + " #" + (index + 1) + " : " + titres[index++];
            }
        }
    }

    public static void main(String[] args) {

        // 1) Builder (classe imbriquée statique)
        Pizza pizza = new Pizza.Builder()
                .taille("grande")
                .ajouter("mozzarella")
                .ajouter("champignons")
                .construire();
        System.out.println(pizza);

        // 2) Classe interne (utilisée via for-each grâce à Iterable)
        Playlist p = new Playlist("Road trip", "Song A", "Song B", "Song C");
        for (String titre : p) {
            System.out.println(titre);
        }

        // 3) Classe LOCALE : déclarée dans une méthode
        class Compteur {
            private int valeur;

            void incrementer() { valeur++; }
        }
        Compteur c = new Compteur();
        c.incrementer();
        c.incrementer();
        System.out.println("Compteur local : " + c.valeur);

        // 4) Classe ANONYME : implémente une interface "à la volée"
        String[] mots = {"banane", "kiwi", "pomme", "abricot"};
        Arrays.sort(mots, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                return Integer.compare(a.length(), b.length());   // tri par longueur
            }
        });
        System.out.println("Trié par longueur (classe anonyme) : " + Arrays.toString(mots));

        // La même chose avec une lambda (chapitre 9) : beaucoup plus court
        Arrays.sort(mots, (a, b) -> a.compareTo(b));
        System.out.println("Trié alphabétiquement (lambda)     : " + Arrays.toString(mots));

        // Classe anonyme qui hérite d'une classe et redéfinit une méthode
        Thread tache = new Thread() {
            @Override
            public void run() {
                System.out.println("Tâche exécutée dans un thread (classe anonyme)");
            }
        };
        tache.start();
        try {
            tache.join();                         // attendre la fin du thread
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Variables "effectivement final" : une classe anonyme / lambda peut lire
        // une variable locale seulement si elle n'est jamais modifiée
        String prefixe = ">> ";
        Runnable r = new Runnable() {
            @Override
            public void run() {
                System.out.println(prefixe + "accès à une variable locale effectivement final");
            }
        };
        r.run();
    }
}
