import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/*
 * =============================================================================
 *  PROJET CHAPITRE 13 — LE CŒUR D'UNE BOUTIQUE EN LIGNE (architecture propre)
 * =============================================================================
 *
 *  Ce projet assemble TOUT ce qui précède, comme dans une vraie application
 *  d'entreprise — c'est l'architecture qu'on retrouvera avec Spring Boot.
 *
 *    Modèle (records)        : Produit, LigneCommande, Commande, Client
 *    Repository (interface)  : ProduitRepository, CommandeRepository
 *                              + implémentations en mémoire
 *    Stratégies              : PolitiqueRemise (Strategy)
 *    Événements              : EcouteurCommande (Observer)
 *    Service                 : CommandeService (règles métier)
 *    Assemblage              : main = "injection de dépendances à la main"
 *
 *  Principes SOLID appliqués :
 *    S : chaque classe a un seul rôle
 *    O : nouvelle remise / nouvel écouteur = nouvelle classe, rien à modifier
 *    D : le service ne connaît que des INTERFACES
 *
 *  Lancer :  java Projet_BoutiqueEnLigne.java
 */

public class Projet_BoutiqueEnLigne {

    public static void main(String[] args) {
        // ----- Assemblage des dépendances (ce que Spring fera automatiquement) -----
        ProduitRepository produits = new ProduitRepositoryEnMemoire();
        CommandeRepository commandes = new CommandeRepositoryEnMemoire();
        PolitiqueRemise remise = PolitiqueRemise.cumul(
                new RemiseClientFidele(),
                new RemiseAuDessusDe(200, 10));

        CommandeService service = new CommandeService(produits, commandes, remise);
        service.abonner(new EcouteurEmail());
        service.abonner(new EcouteurStock(produits));

        // ----- Données -----
        produits.sauvegarder(new Produit("CLV-01", "Clavier mécanique", 89.90, 10));
        produits.sauvegarder(new Produit("SOU-01", "Souris sans fil", 29.90, 3));
        produits.sauvegarder(new Produit("ECR-27", "Écran 27 pouces", 249.00, 5));

        Client alice = new Client("alice@mail.fr", "Alice", true);
        Client bob = new Client("bob@mail.fr", "Bob", false);

        // ----- Scénario -----
        passer(service, alice, Map.of("CLV-01", 1, "ECR-27", 1));
        passer(service, bob, Map.of("SOU-01", 2));
        passer(service, bob, Map.of("SOU-01", 5));          // stock insuffisant
        passer(service, bob, Map.of("XXX-99", 1));          // produit inconnu

        System.out.println("\nHistorique de Bob : " + commandes.parClient(bob.email()).size() + " commande(s)");
    }

    private static void passer(CommandeService service, Client client, Map<String, Integer> panier) {
        System.out.println("\n> " + client.nom() + " commande " + panier);
        try {
            Commande c = service.passerCommande(client, panier);
            System.out.println(c.recapitulatif());
        } catch (CommandeException e) {
            System.out.println("  ✘ Refusée : " + e.getMessage());
        }
    }
}

// =============================================================================
//  MODÈLE
// =============================================================================
record Client(String email, String nom, boolean fidele) { }

record Produit(String reference, String nom, double prix, int stock) {
    Produit {
        if (prix < 0 || stock < 0) throw new IllegalArgumentException("Prix et stock doivent être positifs");
    }

    Produit retirerDuStock(int quantite) {
        return new Produit(reference, nom, prix, stock - quantite);
    }
}

record LigneCommande(Produit produit, int quantite) {
    double sousTotal() {
        return produit.prix() * quantite;
    }
}

record Commande(long numero, Client client, List<LigneCommande> lignes, double remise) {

    double totalBrut() {
        return lignes.stream().mapToDouble(LigneCommande::sousTotal).sum();
    }

    double totalNet() {
        return totalBrut() - remise;
    }

    String recapitulatif() {
        StringBuilder sb = new StringBuilder("  Commande n°" + numero + "\n");
        lignes.forEach(l -> sb.append(String.format("    %-20s x%d %10.2f €%n",
                l.produit().nom(), l.quantite(), l.sousTotal())));
        sb.append(String.format("    %-23s %10.2f €%n", "Remise", -remise));
        sb.append(String.format("    %-23s %10.2f €", "TOTAL", totalNet()));
        return sb.toString();
    }
}

class CommandeException extends RuntimeException {
    CommandeException(String message) {
        super(message);
    }
}

// =============================================================================
//  REPOSITORIES (accès aux données)
// =============================================================================
interface ProduitRepository {
    Optional<Produit> parReference(String reference);
    void sauvegarder(Produit produit);
}

interface CommandeRepository {
    Commande sauvegarder(Commande commande);
    List<Commande> parClient(String email);
}

class ProduitRepositoryEnMemoire implements ProduitRepository {
    private final Map<String, Produit> donnees = new HashMap<>();

    public Optional<Produit> parReference(String reference) {
        return Optional.ofNullable(donnees.get(reference));
    }

    public void sauvegarder(Produit produit) {
        donnees.put(produit.reference(), produit);
    }
}

class CommandeRepositoryEnMemoire implements CommandeRepository {
    private final List<Commande> donnees = new ArrayList<>();

    public Commande sauvegarder(Commande commande) {
        donnees.add(commande);
        return commande;
    }

    public List<Commande> parClient(String email) {
        return donnees.stream().filter(c -> c.client().email().equals(email)).toList();
    }
}

// =============================================================================
//  STRATEGY : politiques de remise
// =============================================================================
@FunctionalInterface
interface PolitiqueRemise {
    double calculer(Client client, double totalBrut);

    /** Combine plusieurs politiques (méthode statique d'interface). */
    static PolitiqueRemise cumul(PolitiqueRemise... politiques) {
        return (client, total) -> {
            double somme = 0;
            for (PolitiqueRemise p : politiques) {
                somme += p.calculer(client, total);
            }
            return Math.min(somme, total);          // jamais plus que le total
        };
    }
}

class RemiseClientFidele implements PolitiqueRemise {
    public double calculer(Client client, double totalBrut) {
        return client.fidele() ? totalBrut * 0.05 : 0;
    }
}

class RemiseAuDessusDe implements PolitiqueRemise {
    private final double seuil;
    private final double montant;

    RemiseAuDessusDe(double seuil, double montant) {
        this.seuil = seuil;
        this.montant = montant;
    }

    public double calculer(Client client, double totalBrut) {
        return totalBrut >= seuil ? montant : 0;
    }
}

// =============================================================================
//  OBSERVER : réagir aux commandes validées
// =============================================================================
interface EcouteurCommande {
    void commandeValidee(Commande commande);
}

class EcouteurEmail implements EcouteurCommande {
    public void commandeValidee(Commande c) {
        System.out.printf("  [email] Merci %s, votre commande n°%d est confirmée.%n", c.client().nom(), c.numero());
    }
}

class EcouteurStock implements EcouteurCommande {
    private static final int SEUIL_ALERTE = 3;
    private final ProduitRepository produits;

    EcouteurStock(ProduitRepository produits) {
        this.produits = produits;
    }

    public void commandeValidee(Commande c) {
        c.lignes().forEach(l -> produits.parReference(l.produit().reference())
                .filter(p -> p.stock() <= SEUIL_ALERTE)
                .ifPresent(p -> System.out.println("  [stock] Alerte : plus que " + p.stock() + " « " + p.nom() + " »")));
    }
}

// =============================================================================
//  SERVICE : les règles métier
// =============================================================================
class CommandeService {

    private final ProduitRepository produits;
    private final CommandeRepository commandes;
    private final PolitiqueRemise politiqueRemise;
    private final List<EcouteurCommande> ecouteurs = new ArrayList<>();
    private final AtomicLong sequence = new AtomicLong(1000);

    CommandeService(ProduitRepository produits, CommandeRepository commandes, PolitiqueRemise politiqueRemise) {
        this.produits = produits;
        this.commandes = commandes;
        this.politiqueRemise = politiqueRemise;
    }

    void abonner(EcouteurCommande ecouteur) {
        ecouteurs.add(ecouteur);
    }

    Commande passerCommande(Client client, Map<String, Integer> panier) {
        if (panier.isEmpty()) {
            throw new CommandeException("Panier vide");
        }

        // 1) Vérifier TOUT avant de modifier quoi que ce soit
        List<LigneCommande> lignes = new ArrayList<>();
        panier.forEach((reference, quantite) -> {
            Produit p = produits.parReference(reference)
                    .orElseThrow(() -> new CommandeException("Produit inconnu : " + reference));
            if (p.stock() < quantite) {
                throw new CommandeException("Stock insuffisant pour " + p.nom() + " (" + p.stock() + " restant)");
            }
            lignes.add(new LigneCommande(p, quantite));
        });

        // 2) Appliquer les changements
        lignes.forEach(l -> produits.sauvegarder(l.produit().retirerDuStock(l.quantite())));

        double totalBrut = lignes.stream().mapToDouble(LigneCommande::sousTotal).sum();
        double remise = politiqueRemise.calculer(client, totalBrut);
        Commande commande = commandes.sauvegarder(
                new Commande(sequence.incrementAndGet(), client, List.copyOf(lignes), remise));

        // 3) Prévenir les abonnés
        ecouteurs.forEach(e -> e.commandeValidee(commande));
        return commande;
    }
}
