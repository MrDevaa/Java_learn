package fr.cours.todovaadin;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

/**
 * Service métier (bean Spring). Stockage en mémoire pour rester simple :
 * remplacez-le par un repository Spring Data JPA (chapitre 15.1) pour persister.
 */
@Service
public class TacheService {

    private final Map<Long, Tache> taches = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong();

    public TacheService() {
        Tache exemple = new Tache();
        exemple.setTitre("Découvrir Vaadin");
        exemple.setEcheance(LocalDate.now().plusDays(3));
        enregistrer(exemple);
    }

    public List<Tache> lister() {
        return taches.values().stream()
                .sorted(Comparator.comparing(Tache::isTerminee)
                        .thenComparing(Tache::getEcheance, Comparator.nullsLast(Comparator.naturalOrder())))
                .toList();
    }

    public Tache enregistrer(Tache tache) {
        if (tache.getId() == null) {
            tache.setId(sequence.incrementAndGet());
        }
        taches.put(tache.getId(), tache);
        return tache;
    }

    public void supprimer(Tache tache) {
        taches.remove(tache.getId());
    }

    public long nombreRestantes() {
        return taches.values().stream().filter(t -> !t.isTerminee()).count();
    }
}
