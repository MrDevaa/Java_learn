import java.time.Duration;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/*
 * =============================================================================
 *  PROJET CHAPITRE 12 — COMPARATEUR DE PRIX MULTI-BOUTIQUES
 * =============================================================================
 *
 *  Comme un site comparateur : pour un produit, on interroge PLUSIEURS
 *  boutiques EN PARALLÈLE et on affiche la meilleure offre.
 *
 *  Contraintes réalistes :
 *    - chaque boutique répond en un temps variable
 *    - certaines tombent en panne (exception)
 *    - on n'attend pas plus de 800 ms par boutique (timeout)
 *
 *  Notions : threads virtuels, ExecutorService, Future, timeout, records,
 *            interface + polymorphisme, Optional, streams.
 *
 *  Lancer :  java Projet_AgregateurDePrix.java
 */

public class Projet_AgregateurDePrix {

    public static void main(String[] args) {
        List<Boutique> boutiques = List.of(
                new BoutiqueSimulee("MegaStore", 200, 120.0, 0.0),
                new BoutiqueSimulee("PrixMalins", 400, 99.0, 0.2),
                new BoutiqueSimulee("TechDiscount", 600, 95.0, 0.3),
                new BoutiqueSimulee("LentMaisPasCher", 1500, 80.0, 0.0),
                new BoutiqueSimulee("BoutiqueFragile", 300, 90.0, 0.9));

        ComparateurPrix comparateur = new ComparateurPrix(boutiques, Duration.ofMillis(800));

        for (String produit : List.of("Casque audio", "Clavier mécanique")) {
            System.out.println("\n=== Recherche : " + produit + " ===");
            Rapport rapport = comparateur.comparer(produit);
            rapport.resultats().forEach(r -> System.out.println("  " + r));
            rapport.meilleureOffre().ifPresentOrElse(
                    o -> System.out.printf("  >>> Meilleure offre : %s à %.2f €%n", o.boutique(), o.prix()),
                    () -> System.out.println("  >>> Aucune offre disponible"));
            System.out.println("  Durée totale : " + rapport.duree().toMillis() + " ms");
        }
    }
}

// ---------------------------------------------------------------------------
//  Modèle : le résultat d'une boutique est SOIT une offre, SOIT un échec
// ---------------------------------------------------------------------------
sealed interface Resultat permits Offre, Echec { }

record Offre(String boutique, double prix, long delaiMs) implements Resultat {
    @Override
    public String toString() {
        return String.format("✔ %-16s %8.2f €  (%d ms)", boutique, prix, delaiMs);
    }
}

record Echec(String boutique, String raison) implements Resultat {
    @Override
    public String toString() {
        return String.format("✘ %-16s %s", boutique, raison);
    }
}

record Rapport(List<Resultat> resultats, Duration duree) {
    Optional<Offre> meilleureOffre() {
        return resultats.stream()
                .filter(r -> r instanceof Offre)
                .map(r -> (Offre) r)
                .min(Comparator.comparingDouble(Offre::prix));
    }
}

// ---------------------------------------------------------------------------
//  Boutiques
// ---------------------------------------------------------------------------
interface Boutique {
    String nom();
    double prixDe(String produit) throws InterruptedException;
}

/** Simule une boutique distante (délai réseau + taux de panne). */
record BoutiqueSimulee(String nom, long delaiMoyenMs, double prixBase, double tauxPanne) implements Boutique {

    @Override
    public double prixDe(String produit) throws InterruptedException {
        var aleatoire = ThreadLocalRandom.current();
        Thread.sleep(delaiMoyenMs / 2 + aleatoire.nextLong(delaiMoyenMs));
        if (aleatoire.nextDouble() < tauxPanne) {
            throw new IllegalStateException("erreur 503 (service indisponible)");
        }
        return prixBase + produit.length() + aleatoire.nextInt(-5, 6);
    }
}

// ---------------------------------------------------------------------------
//  Service
// ---------------------------------------------------------------------------
class ComparateurPrix {

    private final List<Boutique> boutiques;
    private final Duration delaiMax;

    ComparateurPrix(List<Boutique> boutiques, Duration delaiMax) {
        this.boutiques = List.copyOf(boutiques);
        this.delaiMax = delaiMax;
    }

    Rapport comparer(String produit) {
        Instant debut = Instant.now();

        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            // 1) On lance TOUTES les requêtes en même temps
            List<Future<Double>> futures = boutiques.stream()
                    .map(b -> executor.submit(() -> b.prixDe(produit)))
                    .toList();

            // 2) On récupère chaque résultat avec une limite de temps globale
            Instant limite = debut.plus(delaiMax);
            List<Resultat> resultats = new java.util.ArrayList<>();
            for (int i = 0; i < boutiques.size(); i++) {
                resultats.add(attendreResultat(boutiques.get(i).nom(), futures.get(i), limite, debut));
            }
            return new Rapport(resultats, Duration.between(debut, Instant.now()));
        }
    }

    private Resultat attendreResultat(String boutique, Future<Double> future, Instant limite, Instant debut) {
        long resteMs = Math.max(0, Duration.between(Instant.now(), limite).toMillis());
        try {
            double prix = future.get(resteMs, TimeUnit.MILLISECONDS);
            return new Offre(boutique, prix, Duration.between(debut, Instant.now()).toMillis());
        } catch (TimeoutException e) {
            future.cancel(true);
            return new Echec(boutique, "trop lent (> " + delaiMax.toMillis() + " ms)");
        } catch (ExecutionException e) {
            return new Echec(boutique, e.getCause().getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return new Echec(boutique, "interrompu");
        }
    }
}
