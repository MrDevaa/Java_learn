package fr.cours.todo.tache;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Accès aux données des tâches.
 *
 * <p>Magie de Spring Data : on écrit seulement l'INTERFACE, Spring génère
 * l'implémentation au démarrage. JpaRepository fournit déjà :
 * save, findById, findAll, deleteById, count, existsById...
 *
 * <p>On peut ajouter des requêtes simplement en NOMMANT la méthode :
 * {@code findByTermineeOrderByCreeeLeDesc} devient
 * {@code SELECT * FROM tache WHERE terminee = ? ORDER BY creee_le DESC}.
 */
public interface TacheRepository extends JpaRepository<Tache, Long> {

    List<Tache> findByTermineeOrderByCreeeLeDesc(boolean terminee);

    List<Tache> findByTitreContainingIgnoreCase(String motCle);
}
