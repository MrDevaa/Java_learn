import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

/*
 * =============================================================================
 *  PROJET CHAPITRE 8 — GESTION D'UNE BIBLIOTHÈQUE
 * =============================================================================
 *
 *  Fonctionnalités :
 *    - catalogue de livres indexé par ISBN       (Map)
 *    - emprunts en cours par adhérent            (Map<String, List<...>>)
 *    - file d'attente de réservation par livre   (Deque / Queue)
 *    - statistiques triées                        (TreeMap, Comparator)
 *
 *  Architecture en couches (simplifiée) :
 *    Livre, Adherent, Emprunt  -> le MODÈLE (records)
 *    Bibliotheque              -> le SERVICE (règles métier)
 *    main                      -> le scénario de démonstration
 *
 *  Lancer :  java Projet_Bibliotheque.java
 */

public class Projet_Bibliotheque {

    public static void main(String[] args) {
        Bibliotheque biblio = new Bibliotheque();

        biblio.ajouterLivre(new Livre("978-1", "Effective Java", "Joshua Bloch", Genre.INFORMATIQUE));
        biblio.ajouterLivre(new Livre("978-2", "Clean Code", "Robert C. Martin", Genre.INFORMATIQUE));
        biblio.ajouterLivre(new Livre("978-3", "Le Petit Prince", "Saint-Exupéry", Genre.ROMAN));
        biblio.ajouterLivre(new Livre("978-4", "Dune", "Frank Herbert", Genre.SCIENCE_FICTION));

        Adherent alice = new Adherent("A1", "Alice");
        Adherent bob = new Adherent("A2", "Bob");

        biblio.emprunter(alice, "978-1");
        biblio.emprunter(alice, "978-4");
        biblio.emprunter(bob, "978-1");          // déjà emprunté -> mis en réservation
        biblio.emprunter(bob, "978-3");

        biblio.afficherEmprunts();

        biblio.rendre(alice, "978-1");           // Bob le récupère automatiquement
        biblio.afficherEmprunts();

        System.out.println("\nRecherche 'code' : " + biblio.rechercher("code"));
        System.out.println("Livre 978-9 : " + biblio.trouver("978-9").map(Livre::titre).orElse("introuvable"));
        System.out.println("Livres par genre : " + biblio.compterParGenre());
    }
}

// ---------------------------------------------------------------------------
//  Modèle
// ---------------------------------------------------------------------------
enum Genre { ROMAN, INFORMATIQUE, SCIENCE_FICTION }

record Livre(String isbn, String titre, String auteur, Genre genre) { }

record Adherent(String id, String nom) { }

record Emprunt(Livre livre, Adherent adherent, LocalDate dateRetourPrevue) { }

// ---------------------------------------------------------------------------
//  Service
// ---------------------------------------------------------------------------
class Bibliotheque {

    private static final int DUREE_EMPRUNT_JOURS = 21;

    private final Map<String, Livre> catalogue = new HashMap<>();
    private final Map<String, Emprunt> empruntsParIsbn = new HashMap<>();
    private final Map<String, Deque<Adherent>> reservations = new HashMap<>();

    public void ajouterLivre(Livre livre) {
        if (catalogue.putIfAbsent(livre.isbn(), livre) != null) {
            throw new IllegalArgumentException("ISBN déjà présent : " + livre.isbn());
        }
    }

    public Optional<Livre> trouver(String isbn) {
        return Optional.ofNullable(catalogue.get(isbn));
    }

    public void emprunter(Adherent adherent, String isbn) {
        Livre livre = trouver(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Livre inconnu : " + isbn));

        if (empruntsParIsbn.containsKey(isbn)) {
            reservations.computeIfAbsent(isbn, k -> new ArrayDeque<>()).offer(adherent);
            System.out.println(adherent.nom() + " réserve « " + livre.titre() + " » (déjà emprunté)");
            return;
        }
        empruntsParIsbn.put(isbn, new Emprunt(livre, adherent, LocalDate.now().plusDays(DUREE_EMPRUNT_JOURS)));
        System.out.println(adherent.nom() + " emprunte « " + livre.titre() + " »");
    }

    public void rendre(Adherent adherent, String isbn) {
        Emprunt emprunt = empruntsParIsbn.get(isbn);
        if (emprunt == null || !emprunt.adherent().equals(adherent)) {
            throw new IllegalStateException(adherent.nom() + " n'a pas emprunté " + isbn);
        }
        empruntsParIsbn.remove(isbn);
        System.out.println(adherent.nom() + " rend « " + emprunt.livre().titre() + " »");

        Deque<Adherent> file = reservations.getOrDefault(isbn, new ArrayDeque<>());
        if (!file.isEmpty()) {
            emprunter(file.poll(), isbn);
        }
    }

    public List<Livre> rechercher(String motCle) {
        String recherche = motCle.toLowerCase();
        List<Livre> resultats = new ArrayList<>();
        for (Livre l : catalogue.values()) {
            if (l.titre().toLowerCase().contains(recherche) || l.auteur().toLowerCase().contains(recherche)) {
                resultats.add(l);
            }
        }
        resultats.sort(Comparator.comparing(Livre::titre));
        return resultats;
    }

    public Map<Genre, Integer> compterParGenre() {
        Map<Genre, Integer> compteur = new TreeMap<>();
        for (Livre l : catalogue.values()) {
            compteur.merge(l.genre(), 1, Integer::sum);
        }
        return compteur;
    }

    public void afficherEmprunts() {
        System.out.println("\n--- Emprunts en cours ---");
        empruntsParIsbn.values().stream()
                .sorted(Comparator.comparing((Emprunt e) -> e.adherent().nom()))
                .forEach(e -> System.out.printf("  %-6s : %-16s (retour le %s)%n",
                        e.adherent().nom(), e.livre().titre(), e.dateRetourPrevue()));
    }
}
