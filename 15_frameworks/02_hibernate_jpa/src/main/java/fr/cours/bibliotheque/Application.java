package fr.cours.bibliotheque;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

/**
 * Démonstration pas à pas de JPA / Hibernate.
 *
 * <p>Chaque étape utilise un NOUVEL EntityManager, comme le ferait une
 * application réelle (une requête HTTP = une unité de travail).
 *
 * <p>{@code emf.runInTransaction(...)} / {@code emf.callInTransaction(...)} (JPA 3.2) :
 * ouvrent un EntityManager, démarrent la transaction, la valident (commit)
 * ou l'annulent (rollback) en cas d'exception, puis ferment tout.
 */
public class Application {

    public static void main(String[] args) {
        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("bibliotheque")) {

            titre("1. INSERTION (persist)");
            Long idHugo = emf.callInTransaction(em -> {
                Auteur hugo = new Auteur("Victor Hugo", "française");
                hugo.ajouterLivre("Les Misérables", 1862, 1900);
                hugo.ajouterLivre("Notre-Dame de Paris", 1831, 940);

                Auteur asimov = new Auteur("Isaac Asimov", "américaine");
                asimov.ajouterLivre("Fondation", 1951, 255);
                asimov.ajouterLivre("Les Robots", 1950, 253);
                asimov.ajouterLivre("La Fin de l'éternité", 1955, 191);

                em.persist(hugo);            // grâce à la cascade, les livres sont aussi insérés
                em.persist(asimov);
                return hugo.getId();
            });

            titre("2. LECTURE par identifiant (find)");
            emf.runInTransaction(em -> {
                Auteur hugo = em.find(Auteur.class, idHugo);
                System.out.println("Trouvé : " + hugo);
                System.out.println("Ses livres (chargés à la demande -> nouvelle requête SQL) :");
                hugo.getLivres().forEach(l -> System.out.println("  " + l));
            });

            titre("3. MISE À JOUR automatique (dirty checking)");
            emf.runInTransaction(em -> {
                Livre livre = premierLivreParTitre(em, "Les Robots");
                livre.changerTitre("Les Robots (édition intégrale)");
                // Aucun appel à update() ou save() : Hibernate génère l'UPDATE au commit.
            });

            titre("4. REQUÊTES JPQL");
            emf.runInTransaction(em -> {
                List<Livre> recents = em.createQuery(
                                "SELECT l FROM Livre l WHERE l.annee > :annee ORDER BY l.annee", Livre.class)
                        .setParameter("annee", 1900)
                        .getResultList();
                System.out.println("Livres après 1900 : " + recents);

                // JOIN FETCH : charge les auteurs dans la MÊME requête (évite le problème N+1)
                List<Livre> avecAuteurs = em.createQuery(
                        "SELECT l FROM Livre l JOIN FETCH l.auteur a WHERE a.nationalite = 'française'", Livre.class)
                        .getResultList();
                avecAuteurs.forEach(l -> System.out.println("  " + l.getTitre() + " par " + l.getAuteur().getNom()));
            });

            titre("5. AGRÉGATS dans un record (SELECT new)");
            emf.runInTransaction(em -> {
                List<StatistiqueAuteur> stats = em.createQuery("""
                        SELECT new fr.cours.bibliotheque.StatistiqueAuteur(a.nom, COUNT(l), AVG(l.pages))
                        FROM Auteur a JOIN a.livres l
                        GROUP BY a.nom
                        ORDER BY COUNT(l) DESC
                        """, StatistiqueAuteur.class).getResultList();
                stats.forEach(s -> System.out.printf("  %-14s %d livre(s), %.0f pages en moyenne%n",
                        s.auteur(), s.nombreDeLivres(), s.pagesEnMoyenne()));
            });

            titre("6. TRANSACTION ANNULÉE (rollback)");
            try {
                emf.runInTransaction(em -> {
                    em.persist(new Auteur("Auteur fantôme", "inconnue"));
                    throw new IllegalStateException("Erreur métier : on annule tout !");
                });
            } catch (IllegalStateException e) {
                System.out.println("Exception : " + e.getMessage());
            }
            Long nombre = emf.callInTransaction(em ->
                    em.createQuery("SELECT COUNT(a) FROM Auteur a", Long.class).getSingleResult());
            System.out.println("Nombre d'auteurs (le fantôme n'a pas été enregistré) : " + nombre);

            titre("7. SUPPRESSION en cascade (remove)");
            emf.runInTransaction(em -> em.remove(em.find(Auteur.class, idHugo)));
            Long livresRestants = emf.callInTransaction(em ->
                    em.createQuery("SELECT COUNT(l) FROM Livre l", Long.class).getSingleResult());
            System.out.println("Livres restants après suppression de Hugo : " + livresRestants);
        }
    }

    private static Livre premierLivreParTitre(EntityManager em, String titre) {
        return em.createQuery("SELECT l FROM Livre l WHERE l.titre = :titre", Livre.class)
                .setParameter("titre", titre)
                .getSingleResult();
    }

    private static void titre(String texte) {
        System.out.println("\n========== " + texte + " ==========");
    }
}
