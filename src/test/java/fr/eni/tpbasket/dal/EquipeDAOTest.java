package fr.eni.tpbasket.dal;

import fr.eni.tpbasket.bo.Equipe;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
public class EquipeDAOTest {
    @Autowired
    private EquipeDAO equipeDAO;

    @Test
    @DisplayName("Test DAO de findEquipeByNom Cas le nom de l'équipe existe")
    public void findEquipeByNom(){

        //Act
        Optional<Equipe> equipeOpt = equipeDAO.findEquipeByNom("U15F1");

        //Assert
        assertTrue(equipeOpt.isPresent());
        assertEquals(equipeOpt.get().getNom(), "U15F1");

    }

    @Test
    @DisplayName("Test DAO de findEquipeByNom Cas le nom de l'équipe existe pas")
    public void findEquipeByNomExistePas(){

        //Act
        Optional<Equipe> equipeOpt = equipeDAO.findEquipeByNom("XXXXX");

        //Assert
        assertTrue(equipeOpt.isEmpty());

    }

    @Test
    public  void testFindAllEquipes()  {

        //Arrange + Act
        List<Equipe> equipes = equipeDAO.findAllEquipes();

        System.out.println(equipes);

        assertEquals(equipes.size(), 2);
    }

    @Test
    @DisplayName("Test d'ajout d'équipe")
    public void testAddEquipe(){
        String nom = "U17F2";
        Long noEquipe = (Long) equipeDAO.addEquipeNom(nom);

        Optional<Equipe> equipe = equipeDAO.findEquipeByNom(nom);
        assertTrue(equipe.isPresent());
        assertEquals(nom, equipe.get().getNom());
    }

    /*@Test
    @DisplayName("Test de suppression d'équipe")
    public void testSuppressionEquipe() {
        String nom = "U12F1";

        // D’abord on ajoute une équipe à supprimer
        equipeDAO.addEquipeNom(nom);

        // Puis on la supprime
        int deleted = (int) equipeDAO.deleteEquipeNom(nom);
        assertEquals(1, deleted);

        // Et on vérifie qu’elle n’existe plus
        Optional<Equipe> equipe = equipeDAO.findEquipeByNom(nom);
        assertFalse(equipe.isPresent());
    }*/

    /*@Test
    @DisplayName("Test trouver joueurs d'une équipe")
    public void testTrouverJoueursEquipe() {
        // 🔹 Exécution de la méthode à tester
        List<Equipe> equipes = EquipeDAO.findAllJoueursEquipe();

        // 🔹 Vérifications de base
        assertNotNull(equipes, "La liste d'équipes ne doit pas être nulle");
        assertFalse(equipes.isEmpty(), "La liste d'équipes ne doit pas être vide");

        // 🔹 Exemple de vérification sur la première équipe
        Equipe equipe = equipes.get(0);
        System.out.println("Équipe : " + equipe.getNom());

        // Vérifie qu’elle a au moins un joueur
        assertNotNull(equipe.getJoueurs(), "Les joueurs de l'équipe ne doivent pas être nuls");
        assertFalse(equipe.getJoueurs().isEmpty(), "L'équipe doit avoir au moins un joueur");

        // Affiche les joueurs pour vérifier visuellement (facultatif)
        equipe.getJoueurs().forEach(j ->
                System.out.println(" - " + j.getPrenom() + " " + j.getNom())
        );
    }*/

}
