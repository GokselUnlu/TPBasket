package fr.eni.tpbasket.bll;

import fr.eni.tpbasket.bo.Equipe;
import fr.eni.tpbasket.dto.EquipeDTO;

import java.util.List;

public interface EquipeService {

    /* Retourne la liste de toutes les équipes */
    public List<Equipe> getEquipes();

    Equipe addEquipe(EquipeDTO equipeDto);

    void deleteEquipe(int noEquipe);

}