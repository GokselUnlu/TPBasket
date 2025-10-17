package fr.eni.tpbasket.controllers;

import fr.eni.tpbasket.bo.Joueur;
import fr.eni.tpbasket.dal.JoueursDAO;
import fr.eni.tpbasket.dto.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class InscriptionsController {
    private final JoueursDAO joueursDAO;

    public InscriptionsController(JoueursDAO joueursDAO) {
        this.joueursDAO = joueursDAO;
    }

    @GetMapping("/joueurs")
    public List<Joueur> findAllJoueurs() {
        return joueursDAO.findAllJoueurs();
    }

    /* Lister les joueurs d'une équipe connaissant le nom de l'équipe */
    @GetMapping(value = "/joueurs", params = "nomEquipe")
    public List<Joueur> getJoueursByNomEquipe(@RequestParam(name = "nomEquipe") String nomEquipe) {
        return joueursDAO.findJoueursEquipe(nomEquipe);
    }

    // Ajouter des joueurs
    @PostMapping("/joueurs")
    public ResponseEntity<ApiResponse<Joueur>> addJoueurEquipe(@Valid @RequestBody Joueur joueur, BindingResult result) {
        if (result.hasErrors()) {
            // Concatène les erreurs pour le message (simple)
            String message = result.getAllErrors().stream()
                    .map(e -> e.getDefaultMessage())
                    .reduce((a, b) -> a + "; " + b)
                    .orElse("Données invalides");
            return ResponseEntity.badRequest().body(new ApiResponse<>(false, message, null));
        }

        Joueur newJoueur = joueursDAO.addJoueurEquipe(joueur);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "Joueur créé", newJoueur));
    }
}