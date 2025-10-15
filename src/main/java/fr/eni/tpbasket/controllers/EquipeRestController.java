package fr.eni.tpbasket.controllers;

import fr.eni.tpbasket.bll.EquipeService;
import fr.eni.tpbasket.bo.Equipe;
import fr.eni.tpbasket.dto.EquipeDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EquipeRestController {
    private EquipeService equipeService;

    public EquipeRestController( EquipeService equipeService){
        this.equipeService = equipeService;
    }

    @GetMapping("/equipes")
    public List<Equipe> findAllEquipes() {
        return equipeService.getEquipes();
    }

   /*
    @GetMapping("/equipes/{nom}")
    public ResponseEntity<Equipe> findEquipeByNom(@PathVariable("nom") String nom){

    }
    */
/*
    @PostMapping("/equipes")
    public Equipe addEquipe(@RequestBody EquipeDTO equipeDto) {
        System.out.println("add equipe " + equipeDto    );

        Equipe newEquipe = equipeService.addEquipe(equipeDto);

        return newEquipe;
    }
*/

    @PostMapping("/equipes")
    public ResponseEntity<Equipe> addEquipe(@RequestBody EquipeDTO equipeDto) {
        System.out.println("add equipe " + equipeDto    );

        Equipe newEquipe = equipeService.addEquipe(equipeDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(newEquipe);
    }

    @DeleteMapping("/equipes/{noEquipe}")
    public ResponseEntity<?> deleteEquipe(@PathVariable("noEquipe") Integer noEquipe) {

        equipeService.deleteEquipe(noEquipe);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }

}
