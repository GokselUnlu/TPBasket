package fr.eni.tpbasket.dal;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
public class JoueurDAOTest {

    @Autowired
    private EquipeDAO equipeDAO;
    @Autowired
    private JoueursDAO joueursDAO;

    /*
    @Test
    @DisplayName("Test d'ajout d'un joueur à une équipe")
    public void testAddJoueurEquipe() {
        // 1️⃣ Créer une équipe
        Long noEquipe = (Long) equipeDAO.addEquipeNom("U17F2");

        // 2️⃣ Ajouter un joueur à cette équipe
        Long id = (Long) joueursDAO.addJoueurEquipe("Dupont", "Lucas", "lucas.dupont@mail.com",1);

        // 3️⃣ Vérifications
        assertNotNull(id);
        assertTrue(id > 0);
    }*/
}

