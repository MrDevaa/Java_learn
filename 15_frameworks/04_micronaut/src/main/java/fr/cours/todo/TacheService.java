package fr.cours.todo;

import jakarta.inject.Singleton;
import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Service métier avec stockage en mémoire.
 *
 * <p>{@code @Singleton} (jakarta.inject) : une seule instance, injectée partout.
 * Les requêtes HTTP arrivent sur plusieurs threads en même temps : on utilise
 * donc des structures thread-safe (chapitre 12).
 */
@Singleton
public class TacheService {

    private final Map<Long, Tache> taches = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public List<Tache> lister() {
        return taches.values().stream()
                .sorted(Comparator.comparingLong(Tache::id))
                .toList();
    }

    public Tache trouver(long id) {
        Tache tache = taches.get(id);
        if (tache == null) {
            throw new TacheIntrouvableException(id);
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
        return remplacer(id, trouver(id).renommer(titre.strip()));
    }

    public Tache terminer(long id) {
        return remplacer(id, trouver(id).terminer());
    }

    public void supprimer(long id) {
        if (taches.remove(id) == null) {
            throw new TacheIntrouvableException(id);
        }
    }

    private Tache remplacer(long id, Tache nouvelle) {
        taches.put(id, nouvelle);
        return nouvelle;
    }
}
