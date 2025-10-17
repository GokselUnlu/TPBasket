package fr.eni.tpbasket.dal;

import fr.eni.tpbasket.bo.Equipe;
import fr.eni.tpbasket.dto.EquipeDTO;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

public interface EquipeDAO {


    List<Equipe> findAllEquipes();

    Optional<Equipe> findEquipeByNom(String nom);

    Object addEquipeNom(String nom);

    Object deleteEquipeNoEquipe(int noEquipe);

    Equipe insertEquipe(EquipeDTO equipeDTO);

    List<Equipe> findAllJoueursEquipe();

}
