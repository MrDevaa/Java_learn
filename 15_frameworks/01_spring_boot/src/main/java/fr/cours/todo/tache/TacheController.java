package fr.cours.todo.tache;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * La couche WEB : traduit les requêtes HTTP en appels au service.
 *
 * <p>Un contrôleur reste FIN : pas de logique métier ici, seulement
 * HTTP -> service -> réponse HTTP.
 */
@RestController
@RequestMapping("/api/taches")
public class TacheController {

    private final TacheService service;

    public TacheController(TacheService service) {
        this.service = service;
    }

    /** GET /api/taches  ou  GET /api/taches?terminee=false */
    @GetMapping
    public List<TacheResponse> lister(@RequestParam(required = false) Boolean terminee) {
        return service.lister(terminee);
    }

    /** GET /api/taches/recherche?q=spring */
    @GetMapping("/recherche")
    public List<TacheResponse> rechercher(@RequestParam("q") String motCle) {
        return service.rechercher(motCle);
    }

    /** GET /api/taches/42 */
    @GetMapping("/{id}")
    public TacheResponse trouver(@PathVariable Long id) {
        return service.trouver(id);
    }

    /** POST /api/taches  ->  201 Created + en-tête Location */
    @PostMapping
    public ResponseEntity<TacheResponse> creer(@Valid @RequestBody TacheRequest requete) {
        TacheResponse creee = service.creer(requete);
        return ResponseEntity.created(URI.create("/api/taches/" + creee.id())).body(creee);
    }

    /** PUT /api/taches/42 */
    @PutMapping("/{id}")
    public TacheResponse modifier(@PathVariable Long id, @Valid @RequestBody TacheRequest requete) {
        return service.modifier(id, requete);
    }

    /** PUT /api/taches/42/terminer */
    @PutMapping("/{id}/terminer")
    public TacheResponse terminer(@PathVariable Long id) {
        return service.terminer(id);
    }

    /** DELETE /api/taches/42  ->  204 No Content */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        service.supprimer(id);
        return ResponseEntity.noContent().build();
    }
}
