import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.stream.Stream;

/*
 * =============================================================================
 *  CHAPITRE 11.1 — LIRE ET ÉCRIRE DES FICHIERS (java.nio.file)
 * =============================================================================
 *
 *  L'API moderne (NIO.2, Java 7+, enrichie en Java 11) :
 *
 *    Path   : un CHEMIN vers un fichier ou dossier       Path.of("data", "notes.txt")
 *    Files  : des méthodes statiques pour tout faire     Files.readString(path)
 *
 *  Petits fichiers (tout en mémoire) :
 *    Files.writeString / Files.readString     -> une seule String
 *    Files.write       / Files.readAllLines   -> une List<String>
 *
 *  Gros fichiers (ligne par ligne, peu de mémoire) :
 *    Files.lines(path)              -> Stream<String>  (à fermer : try-with-resources)
 *    Files.newBufferedReader/Writer -> lecture/écriture bufferisée
 *
 *  TOUJOURS préciser l'encodage : UTF-8 (c'est le défaut depuis Java 18).
 *  Les opérations sur fichiers lèvent IOException (exception vérifiée).
 */

public class L01_LireEtEcrireDesFichiers {

    public static void main(String[] args) throws IOException {
        Path dossier = Files.createTempDirectory("cours-java");
        Path fichier = dossier.resolve("notes.txt");            // dossier/notes.txt

        // ---------------------------------------------------------------------
        // 1) Écrire / lire tout le fichier
        // ---------------------------------------------------------------------
        Files.writeString(fichier, "Alice;15\nBob;12\n", StandardCharsets.UTF_8);
        Files.writeString(fichier, "Chloé;18\n", StandardOpenOption.APPEND);   // ajouter à la fin
        System.out.println("Contenu :\n" + Files.readString(fichier));

        List<String> lignes = Files.readAllLines(fichier);
        System.out.println("Nombre de lignes : " + lignes.size());

        // ---------------------------------------------------------------------
        // 2) Lire ligne par ligne avec un Stream (gros fichiers)
        // ---------------------------------------------------------------------
        try (Stream<String> flux = Files.lines(fichier)) {
            double moyenne = flux
                    .map(ligne -> ligne.split(";"))
                    .mapToInt(colonnes -> Integer.parseInt(colonnes[1]))
                    .average()
                    .orElse(0);
            System.out.println("Moyenne : " + moyenne);
        }

        // ---------------------------------------------------------------------
        // 3) BufferedWriter / BufferedReader
        // ---------------------------------------------------------------------
        Path rapport = dossier.resolve("rapport.csv");
        try (BufferedWriter writer = Files.newBufferedWriter(rapport)) {
            writer.write("nom;note;mention");
            writer.newLine();
            for (String ligne : lignes) {
                String[] c = ligne.split(";");
                int note = Integer.parseInt(c[1]);
                writer.write(c[0] + ";" + note + ";" + (note >= 14 ? "Bien" : "Passable"));
                writer.newLine();
            }
        }

        try (BufferedReader reader = Files.newBufferedReader(rapport)) {
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                System.out.println("  | " + ligne);
            }
        }

        // ---------------------------------------------------------------------
        // 4) Informations sur un fichier
        // ---------------------------------------------------------------------
        System.out.println("Existe ?        " + Files.exists(rapport));
        System.out.println("Taille (octets) " + Files.size(rapport));
        System.out.println("Nom             " + rapport.getFileName());
        System.out.println("Dossier parent  " + rapport.getParent());

        // ---------------------------------------------------------------------
        // 5) Gérer l'absence d'un fichier proprement
        // ---------------------------------------------------------------------
        try {
            Files.readString(dossier.resolve("inexistant.txt"));
        } catch (java.nio.file.NoSuchFileException e) {
            System.out.println("Fichier introuvable : " + e.getFile());
        }
    }
}
