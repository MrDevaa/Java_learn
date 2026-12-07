package fr.cours.todo;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.NotFoundException;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Bean CDI de portée application : une seule instance partagée par toutes les requêtes.
 * Il sera injecté dans la ressource REST avec @Inject.
 */
@ApplicationScoped
public class TacheService {

    private final Map<Long, Tache> taches = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public List<Tache> lister() {
        return taches.values().stream().sorted(Comparator.comparingLong(Tache::id)).toList();
    }

    public Tache trouver(long id) {
        Tache tache = taches.get(id);
        if (tache == null) {
            throw new NotFoundException("Aucune tâche avec l'identifiant " + id);   // -> 404
        }
        return tache;
    }

    public Tache creer(String titre) {
        long id = sequence.incrementAndGet();
        Tache tache = new Tache(id, titre.strip(), false, Instant.now());
        taches.put(id, tache);
        return tache;
    }

    public Tache renommer(long id, String titre) {
        Tache modifiee = trouver(id).renommer(titre.strip());
        taches.put(id, modifiee);
        return modifiee;
    }

    public Tache terminer(long id) {
        Tache modifiee = trouver(id).terminer();
        taches.put(id, modifiee);
        return modifiee;
    }

    public void supprimer(long id) {
        if (taches.remove(id) == null) {
            throw new NotFoundException("Aucune tâche avec l'identifiant " + id);
        }
    }
}
