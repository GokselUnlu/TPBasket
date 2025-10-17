package fr.eni.tpbasket.dal;

import fr.eni.tpbasket.bo.Equipe;
import fr.eni.tpbasket.bo.Joueur;
import fr.eni.tpbasket.dto.EquipeDTO;
import fr.eni.tpbasket.exceptions.EquipeDejaExistante;
import org.springframework.beans.BeanUtils;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

@Repository
public class EquipeDAOImpl implements EquipeDAO {
    private JdbcTemplate jdbcTemplate;
    private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public EquipeDAOImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
        this.jdbcTemplate = namedParameterJdbcTemplate.getJdbcTemplate();
    }

    @Override
    public List<Equipe> findAllEquipes() {
        String sql = "SELECT noEquipe, nom  FROM equipes";
        List<Equipe> equipes = jdbcTemplate.query(sql, new EquipeRowMapper());
        return equipes;
    }


    @Override
    public Optional<Equipe> findEquipeByNom(String nom) {
        String sql =  "SELECT noEquipe, nom FROM equipes WHERE nom =:nom";

        Equipe equipe = null;
        try{
            MapSqlParameterSource source = new MapSqlParameterSource();
            source.addValue("nom", nom);

            equipe = namedParameterJdbcTemplate.queryForObject(sql, source, new EquipeRowMapper());
        }
        catch (EmptyResultDataAccessException e){
            //rien: equipe = null
        }

        return Optional.ofNullable(equipe);
    }

    class EquipeRowMapper implements RowMapper<Equipe> {

        @Override
        public Equipe mapRow(ResultSet rs, int rowNum) throws SQLException {
            Equipe equipe = new Equipe();
            equipe.setNoEquipe(rs.getInt("noEquipe"));
            equipe.setNom(rs.getString("nom"));

            return equipe;
        }
    }

    @Override
    public Object addEquipeNom(String nom) {
        String sql = "INSERT INTO equipes (nom) VALUES (:nom)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        MapSqlParameterSource source = new MapSqlParameterSource();
        source.addValue("nom", nom);

        namedParameterJdbcTemplate.update(sql, source, keyHolder, new String[]{"noEquipe"});

        return keyHolder.getKey().longValue();
    }

    @Override
    public Object deleteEquipeNoEquipe(int noEquipe){
        String sql = "DELETE FROM equipes WHERE noEquipe =:noEquipe";
        MapSqlParameterSource source = new MapSqlParameterSource();
        source.addValue("noEquipe", noEquipe);

        return namedParameterJdbcTemplate.update(sql, source);
    }

    @Override
    public Equipe insertEquipe(EquipeDTO equipeDTO) {
        String sql = "insert into equipes (nom) VALUES (:nom)";

        Equipe newEquipe;
        KeyHolder keyHolder = new GeneratedKeyHolder();
        Map<String, Object> params = new HashMap<>();
        params.put("nom", equipeDTO.nom());

        try {
            namedParameterJdbcTemplate.update(
                    sql,
                    new MapSqlParameterSource(params),
                    keyHolder,
                    new String[]{"noEquipe"}
            );
            newEquipe = new Equipe();
            BeanUtils.copyProperties(equipeDTO, newEquipe);
            newEquipe.setNoEquipe(keyHolder.getKey().intValue());
        } catch (DuplicateKeyException exc) {
            throw new EquipeDejaExistante(equipeDTO.nom());
        }
        return newEquipe;
    }

    @Override
    public List<Equipe> findAllJoueursEquipe() {
        String sql = "SELECT noEquipe, nom, joueurs.nom, joueurs.prenom  FROM equipes inner join joueurs on equipes.noEquipe = joueurs.noEquipe";
        List<Equipe> equipes = jdbcTemplate.query(sql, new EquipeRowMapper());
        return equipes;
    }


}