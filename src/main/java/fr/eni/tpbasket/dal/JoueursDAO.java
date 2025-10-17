package fr.eni.tpbasket.dal;

import fr.eni.tpbasket.bo.Joueur;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface JoueursDAO {

    List<Joueur> findAllJoueurs();

    Optional<Joueur> findJoueursByNom(String nom);

    List<Joueur> findJoueursEquipe(String nomEquipe);

    Joueur addJoueurEquipe(Joueur joueur);
}
