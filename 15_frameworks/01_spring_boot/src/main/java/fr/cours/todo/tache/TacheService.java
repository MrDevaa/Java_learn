package fr.cours.todo.tache;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * La couche MÉTIER : les règles de l'application, indépendantes du HTTP.
 *
 * <p>{@code @Service} : Spring crée UNE instance (singleton) et l'injecte là où on en a besoin.
 * <p>{@code @Transactional(readOnly = true)} au niveau de la classe : toutes les méthodes
 * lisent dans une transaction ; celles qui écrivent redéfinissent {@code @Transactional}.
 */
@Service
@Transactional(readOnly = true)
public class TacheService {

    private final TacheRepository repository;

    /** Injection par constructeur : Spring fournit automatiquement le repository. */
    public TacheService(TacheRepository repository) {
        this.repository = repository;
    }

    public List<TacheResponse> lister(Boolean terminee) {
        List<Tache> taches = (terminee == null)
                ? repository.findAll()
                : repository.findByTermineeOrderByCreeeLeDesc(terminee);
        return taches.stream().map(TacheResponse::depuis).toList();
    }

    public List<TacheResponse> rechercher(String motCle) {
        return repository.findByTitreContainingIgnoreCase(motCle).stream()
                .map(TacheResponse::depuis)
                .toList();
    }

    public TacheResponse trouver(Long id) {
        return TacheResponse.depuis(chargerOuEchouer(id));
    }

    @Transactional
    public TacheResponse creer(TacheRequest requete) {
        Tache tache = new Tache(requete.titre().strip(), requete.description(), requete.priorite());
        return TacheResponse.depuis(repository.save(tache));
    }

    @Transactional
    public TacheResponse modifier(Long id, TacheRequest requete) {
        Tache tache = chargerOuEchouer(id);
        tache.modifier(requete.titre().strip(), requete.description(), requete.priorite());
        // Pas besoin d'appeler save() : dans une transaction, Hibernate détecte la
        // modification de l'entité et génère l'UPDATE automatiquement ("dirty checking").
        return TacheResponse.depuis(tache);
    }

    @Transactional
    public TacheResponse terminer(Long id) {
        Tache tache = chargerOuEchouer(id);
        tache.terminer();
        return TacheResponse.depuis(tache);
    }

    @Transactional
    public void supprimer(Long id) {
        if (!repository.existsById(id)) {
            throw new TacheIntrouvableException(id);
        }
        repository.deleteById(id);
    }

    private Tache chargerOuEchouer(Long id) {
        return repository.findById(id).orElseThrow(() -> new TacheIntrouvableException(id));
    }
}
