import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;

/*
 * =============================================================================
 *  CHAPITRE 12.4 — CompletableFuture : LA PROGRAMMATION ASYNCHRONE
 * =============================================================================
 *
 *  Avec Future, on doit appeler get() et BLOQUER. CompletableFuture permet
 *  d'ENCHAÎNER des traitements qui s'exécuteront quand le résultat arrivera,
 *  comme les Promises de JavaScript.
 *
 *    supplyAsync(() -> ...)        lancer une tâche asynchrone avec résultat
 *    thenApply(x -> ...)           transformer le résultat         (comme map)
 *    thenCompose(x -> autreCF)     enchaîner une autre tâche async (comme flatMap)
 *    thenCombine(autreCF, (a,b))   combiner deux résultats indépendants
 *    allOf(...) / anyOf(...)       attendre toutes / la première
 *    exceptionally(e -> ...)       valeur de secours en cas d'erreur
 *    join()                        attendre le résultat final
 */

public class L04_CompletableFuture {

    record Utilisateur(int id, String nom) { }
    record Commande(String reference, double montant) { }

    static Utilisateur chargerUtilisateur(int id) {
        attendre(300);
        return new Utilisateur(id, "Client-" + id);
    }

    static List<Commande> chargerCommandes(Utilisateur u) {
        attendre(400);
        return List.of(new Commande("C1-" + u.id(), 49.9), new Commande("C2-" + u.id(), 120));
    }

    static double chargerRemise(int id) {
        attendre(200);
        if (id == 13) {
            throw new IllegalStateException("Service de remise indisponible");
        }
        return 0.10;
    }

    public static void main(String[] args) {
        long debut = System.currentTimeMillis();

        // ---------------------------------------------------------------------
        // 1) Enchaînement : utilisateur -> ses commandes -> total
        // ---------------------------------------------------------------------
        CompletableFuture<Double> total = CompletableFuture
                .supplyAsync(() -> chargerUtilisateur(7))
                .thenApply(L04_CompletableFuture::chargerCommandes)
                .thenApply(commandes -> commandes.stream().mapToDouble(Commande::montant).sum());

        // ---------------------------------------------------------------------
        // 2) Combinaison de deux appels INDÉPENDANTS lancés en parallèle
        // ---------------------------------------------------------------------
        CompletableFuture<Double> remise = CompletableFuture.supplyAsync(() -> chargerRemise(7));

        double aPayer = total.thenCombine(remise, (t, r) -> t * (1 - r)).join();
        System.out.printf("À payer : %.2f € (en %d ms)%n", aPayer, System.currentTimeMillis() - debut);

        // ---------------------------------------------------------------------
        // 3) Gestion d'erreur
        // ---------------------------------------------------------------------
        double remise13 = CompletableFuture.supplyAsync(() -> chargerRemise(13))
                .exceptionally(erreur -> {
                    System.out.println("Erreur : " + erreur.getCause().getMessage() + " -> remise 0");
                    return 0.0;
                })
                .join();
        System.out.println("Remise client 13 : " + remise13);

        // ---------------------------------------------------------------------
        // 4) Lancer N tâches et attendre toutes
        // ---------------------------------------------------------------------
        List<CompletableFuture<Utilisateur>> chargements = List.of(1, 2, 3, 4, 5).stream()
                .map(id -> CompletableFuture.supplyAsync(() -> chargerUtilisateur(id)))
                .toList();

        CompletableFuture.allOf(chargements.toArray(CompletableFuture[]::new)).join();
        chargements.stream().map(CompletableFuture::join).forEach(System.out::println);

        // ---------------------------------------------------------------------
        // 5) La plus rapide gagne
        // ---------------------------------------------------------------------
        Object premier = CompletableFuture.anyOf(
                CompletableFuture.supplyAsync(() -> { attendre(ThreadLocalRandom.current().nextInt(100, 500)); return "serveur Europe"; }),
                CompletableFuture.supplyAsync(() -> { attendre(ThreadLocalRandom.current().nextInt(100, 500)); return "serveur USA"; })
        ).join();
        System.out.println("Réponse la plus rapide : " + premier);
    }

    static void attendre(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
