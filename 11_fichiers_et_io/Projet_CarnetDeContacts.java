import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/*
 * =============================================================================
 *  PROJET CHAPITRE 11 — CARNET DE CONTACTS PERSISTANT (fichier CSV)
 * =============================================================================
 *
 *  Les contacts sont SAUVEGARDÉS dans un fichier "contacts.csv" (dans le
 *  dossier courant) : on les retrouve au prochain lancement.
 *
 *  Architecture propre en 3 couches — la même que dans une application Spring :
 *
 *     ┌──────────────┐   ┌────────────────┐   ┌──────────────────────────┐
 *     │ Interface    │──►│ Service        │──►│ Repository (interface)   │
 *     │ (menu)       │   │ (règles métier)│   │  └ CsvContactRepository  │
 *     └──────────────┘   └────────────────┘   └──────────────────────────┘
 *
 *  Grâce à l'INTERFACE ContactRepository, on pourrait remplacer le CSV par une
 *  base de données sans toucher au service (principe "D" de SOLID, chapitre 13).
 *
 *  Lancer :  java Projet_CarnetDeContacts.java
 */

public class Projet_CarnetDeContacts {

    public static void main(String[] args) {
        ContactRepository repository = new CsvContactRepository(Path.of("contacts.csv"));
        ContactService service = new ContactService(repository);
        new MenuContacts(service, new Scanner(System.in)).demarrer();
    }
}

// ---------------------------------------------------------------------------
//  Modèle
// ---------------------------------------------------------------------------
record Contact(String nom, String telephone, String email) {
    Contact {
        if (nom.isBlank()) throw new IllegalArgumentException("Nom obligatoire");
        if (nom.contains(";") || telephone.contains(";") || email.contains(";")) {
            throw new IllegalArgumentException("Le caractère ';' est interdit");
        }
    }
}

// ---------------------------------------------------------------------------
//  Accès aux données
// ---------------------------------------------------------------------------
interface ContactRepository {
    List<Contact> chargerTous();
    void sauvegarderTous(List<Contact> contacts);
}

class CsvContactRepository implements ContactRepository {

    private static final String EN_TETE = "nom;telephone;email";
    private final Path fichier;

    CsvContactRepository(Path fichier) {
        this.fichier = fichier;
    }

    @Override
    public List<Contact> chargerTous() {
        if (Files.notExists(fichier)) {
            return new ArrayList<>();
        }
        try {
            return Files.readAllLines(fichier).stream()
                    .skip(1)
                    .filter(ligne -> !ligne.isBlank())
                    .map(ligne -> ligne.split(";", -1))
                    .map(c -> new Contact(c[0], c[1], c[2]))
                    .collect(java.util.stream.Collectors.toCollection(ArrayList::new));
        } catch (IOException e) {
            throw new UncheckedIOException("Lecture impossible de " + fichier, e);
        }
    }

    @Override
    public void sauvegarderTous(List<Contact> contacts) {
        List<String> lignes = new ArrayList<>();
        lignes.add(EN_TETE);
        contacts.forEach(c -> lignes.add(String.join(";", c.nom(), c.telephone(), c.email())));
        try {
            Files.write(fichier, lignes);
        } catch (IOException e) {
            throw new UncheckedIOException("Écriture impossible dans " + fichier, e);
        }
    }
}

// ---------------------------------------------------------------------------
//  Service
// ---------------------------------------------------------------------------
class ContactService {

    private final ContactRepository repository;
    private final List<Contact> contacts;

    ContactService(ContactRepository repository) {
        this.repository = repository;
        this.contacts = repository.chargerTous();
    }

    void ajouter(Contact contact) {
        if (trouverParNom(contact.nom()).isPresent()) {
            throw new IllegalStateException("Un contact nommé " + contact.nom() + " existe déjà");
        }
        contacts.add(contact);
        repository.sauvegarderTous(contacts);
    }

    boolean supprimer(String nom) {
        boolean supprime = contacts.removeIf(c -> c.nom().equalsIgnoreCase(nom));
        if (supprime) {
            repository.sauvegarderTous(contacts);
        }
        return supprime;
    }

    Optional<Contact> trouverParNom(String nom) {
        return contacts.stream().filter(c -> c.nom().equalsIgnoreCase(nom)).findFirst();
    }

    List<Contact> rechercher(String texte) {
        String t = texte.toLowerCase();
        return contacts.stream()
                .filter(c -> (c.nom() + c.telephone() + c.email()).toLowerCase().contains(t))
                .sorted(Comparator.comparing(Contact::nom))
                .toList();
    }

    List<Contact> tous() {
        return contacts.stream().sorted(Comparator.comparing(Contact::nom)).toList();
    }
}

// ---------------------------------------------------------------------------
//  Interface utilisateur (console)
// ---------------------------------------------------------------------------
class MenuContacts {

    private final ContactService service;
    private final Scanner scanner;

    MenuContacts(ContactService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    void demarrer() {
        while (true) {
            System.out.println("\n1. Lister  2. Ajouter  3. Rechercher  4. Supprimer  0. Quitter");
            switch (demander("Choix")) {
                case "1" -> afficher(service.tous());
                case "2" -> ajouter();
                case "3" -> afficher(service.rechercher(demander("Texte recherché")));
                case "4" -> System.out.println(service.supprimer(demander("Nom")) ? "Supprimé." : "Introuvable.");
                case "0" -> { return; }
                default -> System.out.println("Choix invalide");
            }
        }
    }

    private void ajouter() {
        try {
            service.ajouter(new Contact(demander("Nom"), demander("Téléphone"), demander("Email")));
            System.out.println("Contact enregistré dans contacts.csv");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    private void afficher(List<Contact> liste) {
        if (liste.isEmpty()) {
            System.out.println("(aucun contact)");
        }
        liste.forEach(c -> System.out.printf("  %-15s %-14s %s%n", c.nom(), c.telephone(), c.email()));
    }

    private String demander(String libelle) {
        System.out.print(libelle + " : ");
        return scanner.hasNextLine() ? scanner.nextLine().strip() : "0";
    }
}
