package fr.eni.tpbasket.bll;

import fr.eni.tpbasket.bo.Equipe;
import fr.eni.tpbasket.dto.EquipeDTO;
import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class EquipeServiceTestImpl implements EquipeService {

    private Set<Equipe> equipes;
    private static int noEquipeIndex = 1;

    private EquipeServiceTestImpl() {
        this.equipes = new HashSet<Equipe>();
        this.equipes.add(new Equipe(noEquipeIndex++, "U15F1"));
        this.equipes.add(new Equipe(noEquipeIndex++, "U15F2"));
        this.equipes.add(new Equipe(noEquipeIndex++, "U18M1"));
    }

    public void setEquipes(List<Equipe> equipes) {
        this.equipes = new HashSet<>(equipes);
    }

    @Override
    public List<Equipe> getEquipes() {
        return equipes.stream().toList();
    }

    @Override
    public Equipe addEquipe(EquipeDTO equipeDto) {
        Equipe newEquipe = new Equipe();
        newEquipe.setNoEquipe(noEquipeIndex++);
        BeanUtils.copyProperties(equipeDto, newEquipe);
        equipes.add(newEquipe);
        return newEquipe;
    }

    @Override
    public void deleteEquipe(int noEquipe) {
        for(Equipe equipe : equipes){
            if(equipe.getNoEquipe() == noEquipe) {
                equipes.remove(equipe);
                break;
            }
        }
    }
}