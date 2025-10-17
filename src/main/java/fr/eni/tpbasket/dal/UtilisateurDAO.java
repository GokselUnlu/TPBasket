package fr.eni.tpbasket.dal;

import fr.eni.tpbasket.bo.Utilisateur;

import java.util.Optional;

public interface UtilisateurDAO {

    Optional<Utilisateur> getUtilisateurByUsername(String username);
}
