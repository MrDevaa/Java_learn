import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Properties;

/*
 * =============================================================================
 *  CHAPITRE 11.3 — FORMATS COURANTS : CSV ET FICHIERS .properties
 * =============================================================================
 *
 *  - CSV : une ligne = un enregistrement, colonnes séparées par ";" ou ",".
 *    On écrit un "mapper" : objet -> ligne et ligne -> objet.
 *    (En entreprise on utilise une bibliothèque : OpenCSV, Apache Commons CSV.)
 *
 *  - .properties : fichier clé=valeur pour la CONFIGURATION.
 *    C'est exactement le format du "application.properties" de Spring Boot !
 *
 *  - JSON : nécessite une bibliothèque (Jackson, Gson) -> voir les frameworks.
 */

public class L03_CsvEtProperties {

    record Contact(String nom, String email, int age) {

        String versCsv() {
            return String.join(";", nom, email, String.valueOf(age));
        }

        static Contact depuisCsv(String ligne) {
            String[] c = ligne.split(";", -1);
            if (c.length != 3) {
                throw new IllegalArgumentException("Ligne CSV invalide : " + ligne);
            }
            return new Contact(c[0], c[1], Integer.parseInt(c[2]));
        }
    }

    public static void main(String[] args) throws IOException {
        Path dossier = Files.createTempDirectory("formats");

        // ---------------------------------------------------------------------
        // CSV
        // ---------------------------------------------------------------------
        Path csv = dossier.resolve("contacts.csv");
        List<Contact> contacts = List.of(
                new Contact("Alice", "alice@mail.fr", 30),
                new Contact("Bob", "bob@mail.fr", 25));

        List<String> lignes = new java.util.ArrayList<>();
        lignes.add("nom;email;age");                                        // en-tête
        contacts.stream().map(Contact::versCsv).forEach(lignes::add);
        Files.write(csv, lignes);

        List<Contact> relus = Files.readAllLines(csv).stream()
                .skip(1)                                                    // ignorer l'en-tête
                .map(Contact::depuisCsv)
                .toList();
        System.out.println("Contacts relus : " + relus);
        System.out.println("Identiques ? " + relus.equals(contacts));

        // ---------------------------------------------------------------------
        // Properties
        // ---------------------------------------------------------------------
        Path config = dossier.resolve("application.properties");
        Properties aEcrire = new Properties();
        aEcrire.setProperty("server.port", "8080");
        aEcrire.setProperty("app.nom", "Ma Super Appli");
        try (Writer w = Files.newBufferedWriter(config)) {
            aEcrire.store(w, "Configuration de l'application");
        }

        Properties proprietes = new Properties();
        try (Reader r = Files.newBufferedReader(config)) {
            proprietes.load(r);
        }
        int port = Integer.parseInt(proprietes.getProperty("server.port"));
        String mode = proprietes.getProperty("app.mode", "developpement");   // valeur par défaut
        System.out.println(proprietes.getProperty("app.nom") + " sur le port " + port + " en mode " + mode);
    }
}
