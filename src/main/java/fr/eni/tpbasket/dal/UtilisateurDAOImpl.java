package fr.eni.tpbasket.dal;

import fr.eni.tpbasket.bo.Utilisateur;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UtilisateurDAOImpl implements UtilisateurDAO {

    private JdbcTemplate jdbcTemplate;

    public  UtilisateurDAOImpl(JdbcTemplate jdbcTemplace) {
        this.jdbcTemplate = jdbcTemplace;
    }

    @Override
    public Optional<Utilisateur> getUtilisateurByUsername(String username){
        String sql = "SELECT noUtilisateur, login, password FROM utilisateurs WHERE login = ?";

        Utilisateur utilisateur = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Utilisateur.class), username);

        return Optional.ofNullable(utilisateur);
    }



}
