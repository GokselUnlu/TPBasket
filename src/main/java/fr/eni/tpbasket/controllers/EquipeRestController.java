package fr.eni.tpbasket.controllers;

import fr.eni.tpbasket.bo.Equipe;
import fr.eni.tpbasket.dal.EquipeDAO;
import fr.eni.tpbasket.dto.EquipeDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class EquipeRestController {
    private EquipeDAO equipeDAO;

    public EquipeRestController( EquipeDAO equipeDAO){
        this.equipeDAO = equipeDAO;
    }

    @GetMapping("/equipes")
    public List<Equipe> findAllEquipes(){
        return equipeDAO.findAllEquipes();
    }

    @GetMapping("/equipes/{nom}")
    public ResponseEntity<Equipe> findEquipeByNom(@PathVariable("nom") String nom){
        Optional<Equipe> equipeOpt = equipeDAO.findEquipeByNom(nom);

        if(equipeOpt.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(equipeOpt.get());
    }

/*
    @PostMapping("/equipes")
    public Equipe addEquipe(@RequestBody EquipeDTO equipeDto) {
        System.out.println("add equipe " + equipeDto    );

        Equipe newEquipe = equipeService.addEquipe(equipeDto);

        return newEquipe;
    }
*/

    /*@PostMapping("/equipes")
    public ResponseEntity<Equipe> addEquipe(@Valid @RequestBody EquipeDTO equipeDto, BindingResult result ) {
        System.out.println("add equipe " + equipeDto    );

        if(result.hasErrors()){
            return ResponseEntity.badRequest().build();
        }

        Equipe newEquipe = equipeService.addEquipe(equipeDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(newEquipe);
    }*/

    @DeleteMapping(value = "/equipes/{noEquipe}")
    public ResponseEntity<?> deleteEquipeNoEquipe(@PathVariable("noEquipe") int noEquipe) {

        equipeDAO.deleteEquipeNoEquipe(noEquipe);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

}