import java.io.IOException;

/*
 * =============================================================================
 *  CHAPITRE 7.2 — LANCER UNE EXCEPTION : throw et throws
 * =============================================================================
 *
 *  throw  (dans le corps) : LANCE une exception maintenant.
 *          throw new IllegalArgumentException("message");
 *
 *  throws (dans la signature) : DÉCLARE que la méthode peut laisser
 *          passer une exception VÉRIFIÉE à son appelant.
 *          void lire() throws IOException { ... }
 *
 *  Règle pour une exception vérifiée : "attrape-la OU déclare-la".
 *
 *  Exceptions standard à réutiliser (plutôt que d'en inventer) :
 *    IllegalArgumentException  -> argument invalide
 *    IllegalStateException     -> l'objet n'est pas dans le bon état
 *    NullPointerException      -> valeur null interdite (Objects.requireNonNull)
 *    UnsupportedOperationException -> opération non prise en charge
 */

public class L02_ThrowEtThrows {

    // -------------------------------------------------------------------------
    // 1) throw : valider ses paramètres ("fail fast")
    // -------------------------------------------------------------------------
    static double racineCarree(double x) {
        if (x < 0) {
            throw new IllegalArgumentException("x doit être positif, reçu : " + x);
        }
        return Math.sqrt(x);
    }

    // -------------------------------------------------------------------------
    // 2) throws : on laisse l'appelant gérer une exception vérifiée
    // -------------------------------------------------------------------------
    static String lireConfiguration(String fichier) throws IOException {
        if (!fichier.endsWith(".properties")) {
            throw new IOException("Format non supporté : " + fichier);
        }
        return "port=8080";
    }

    // -------------------------------------------------------------------------
    // 3) Propagation : l'exception "remonte" la pile d'appels
    // -------------------------------------------------------------------------
    static void niveau3() { throw new IllegalStateException("Problème au niveau 3"); }
    static void niveau2() { niveau3(); }
    static void niveau1() { niveau2(); }

    // -------------------------------------------------------------------------
    // 4) Relancer en enveloppant (chaînage avec "cause")
    // -------------------------------------------------------------------------
    static int chargerPort(String fichier) {
        try {
            String config = lireConfiguration(fichier);
            return Integer.parseInt(config.split("=")[1]);
        } catch (IOException e) {
            // On transforme une exception technique en exception non vérifiée
            // en GARDANT la cause d'origine (2e argument).
            throw new IllegalStateException("Impossible de charger le port", e);
        }
    }

    public static void main(String[] args) {
        System.out.println(racineCarree(16));
        try {
            racineCarree(-4);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        try {
            System.out.println(lireConfiguration("app.properties"));
            System.out.println(lireConfiguration("app.txt"));
        } catch (IOException e) {
            System.out.println("IOException : " + e.getMessage());
        }

        try {
            niveau1();
        } catch (IllegalStateException e) {
            System.out.println("Attrapée dans main : " + e.getMessage());
            StackTraceElement origine = e.getStackTrace()[0];
            System.out.println("Lancée depuis : " + origine.getMethodName());
        }

        System.out.println("Port : " + chargerPort("app.properties"));
        try {
            chargerPort("app.yml");
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage() + " | cause : " + e.getCause().getMessage());
        }
    }
}
