import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Comparator;
import java.util.stream.Stream;

/*
 * =============================================================================
 *  CHAPITRE 11.2 — DOSSIERS, CHEMINS, COPIE, PARCOURS
 * =============================================================================
 *
 *    Files.createDirectories(path)   créer (avec les parents)
 *    Files.copy / move / delete      copier, déplacer, supprimer
 *    Files.list(dossier)             contenu direct (Stream<Path>)
 *    Files.walk(dossier)             contenu récursif (Stream<Path>)
 *    path.resolve("x")               ajouter un élément au chemin
 *    path.relativize(autre)          chemin relatif entre deux chemins
 *    path.normalize()                supprime les "." et ".."
 */

public class L02_DossiersEtChemins {

    public static void main(String[] args) throws IOException {
        Path racine = Files.createTempDirectory("projet");

        // Créer une arborescence
        Path src = Files.createDirectories(racine.resolve("src/main/java"));
        Path docs = Files.createDirectories(racine.resolve("docs"));
        Files.writeString(src.resolve("App.java"), "class App {}");
        Files.writeString(src.resolve("Util.java"), "class Util {}");
        Files.writeString(docs.resolve("README.md"), "# Projet");

        // Copier et déplacer
        Path copie = Files.copy(docs.resolve("README.md"), racine.resolve("README.md"),
                StandardCopyOption.REPLACE_EXISTING);
        Files.move(copie, racine.resolve("LISEZMOI.md"), StandardCopyOption.REPLACE_EXISTING);

        // Lister le contenu direct
        System.out.println("Contenu de la racine :");
        try (Stream<Path> contenu = Files.list(racine)) {
            contenu.sorted().forEach(p -> System.out.println("  " + p.getFileName()
                    + (Files.isDirectory(p) ? "/" : "")));
        }

        // Parcourir récursivement : trouver tous les .java
        System.out.println("Fichiers Java :");
        try (Stream<Path> tout = Files.walk(racine)) {
            tout.filter(p -> p.toString().endsWith(".java"))
                .map(racine::relativize)
                .forEach(p -> System.out.println("  " + p));
        }

        // Manipuler des chemins (sans toucher au disque)
        Path p = Path.of("/home/alice/projets/../documents/./cv.pdf");
        System.out.println("Normalisé : " + p.normalize());
        System.out.println("Extension : " + p.getFileName().toString().substring(p.getFileName().toString().lastIndexOf('.') + 1));

        // Supprimer un dossier non vide : du plus profond au moins profond
        try (Stream<Path> tout = Files.walk(racine)) {
            tout.sorted(Comparator.reverseOrder()).forEach(L02_DossiersEtChemins::supprimer);
        }
        System.out.println("Dossier supprimé ? " + !Files.exists(racine));
    }

    private static void supprimer(Path chemin) {
        try {
            Files.delete(chemin);
        } catch (IOException e) {
            // Une lambda ne peut pas lever d'exception vérifiée : on l'enveloppe.
            throw new java.io.UncheckedIOException(e);
        }
    }
}
