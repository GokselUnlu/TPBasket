package fr.eni.tpbasket.dal;

import fr.eni.tpbasket.bo.Equipe;
import fr.eni.tpbasket.bo.Joueur;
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
import java.util.List;
import java.util.Optional;

@Repository
public class JoueursDAOImpl implements JoueursDAO {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public JoueursDAOImpl(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
        this.jdbcTemplate = namedParameterJdbcTemplate.getJdbcTemplate();
    }

    // RowMapper pour un Joueur avec la clé étrangère noEquipe (et éventuellement nomEquipe)
    static class JoueursRowMapper implements RowMapper<Joueur> {
        @Override
        public Joueur mapRow(ResultSet rs, int rowNum) throws SQLException {
            Joueur joueur = new Joueur();
            joueur.setId((int) rs.getLong("id"));
            joueur.setNom(rs.getString("nom"));
            joueur.setPrenom(rs.getString("prenom"));
            joueur.setEmail(rs.getString("email"));

            Equipe equipe = new Equipe();
            // on suppose que la colonne noEquipe est bien présente dans le SELECT
            equipe.setNoEquipe(rs.getInt("noEquipe"));
            // si tu as aussi sélectionné le nom de l'équipe avec alias 'nomEquipe', tu peux :
            // equipe.setNom(rs.getString("nomEquipe"));
            joueur.setEquipe(equipe);

            return joueur;
        }
    }

    @Override
    public List<Joueur> findAllJoueurs() {
        String sql = """
            SELECT j.id, j.nom, j.prenom, j.email, j.noEquipe
            FROM joueurs j
            /* si tu veux le nom de l'équipe: JOIN equipes e ON j.noEquipe = e.noEquipe and SELECT e.nom AS nomEquipe */
        """;
        return jdbcTemplate.query(sql, new JoueursRowMapper());
    }

    @Override
    public Optional<Joueur> findJoueursByNom(String nom) {
        String sql = """
            SELECT j.id, j.nom, j.prenom, j.email, j.noEquipe
            FROM joueurs j
            WHERE j.nom = :nom
        """;

        MapSqlParameterSource params = new MapSqlParameterSource().addValue("nom", nom);

        try {
            Joueur joueur = namedParameterJdbcTemplate.queryForObject(sql, params, new JoueursRowMapper());
            return Optional.ofNullable(joueur);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Joueur> findJoueursEquipe(String nomEquipe) {
        String sql = """
            SELECT j.id, j.nom, j.prenom, j.email, j.noEquipe
            FROM joueurs j
            INNER JOIN equipes e ON j.noEquipe = e.noEquipe
            WHERE e.nom = :nomEquipe
        """;

        MapSqlParameterSource params = new MapSqlParameterSource().addValue("nomEquipe", nomEquipe);
        return namedParameterJdbcTemplate.query(sql, params, new JoueursRowMapper());
    }

    @Override
    public Joueur addJoueurEquipe(Joueur joueur) {
        // safeguard: vérifie que joueur.getEquipe() n'est pas null
        if (joueur.getEquipe() == null) {
            throw new IllegalArgumentException("L'objet Joueur doit contenir une Equipé (noEquipe).");
        }

        String sql = """
            INSERT INTO joueurs (nom, prenom, email, noEquipe)
            VALUES (:nom, :prenom, :email, :noEquipe)
        """;

        KeyHolder keyHolder = new GeneratedKeyHolder();

        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("nom", joueur.getNom())
                .addValue("prenom", joueur.getPrenom())
                .addValue("email", joueur.getEmail())
                .addValue("noEquipe", joueur.getEquipe().getNoEquipe());

        namedParameterJdbcTemplate.update(sql, params, keyHolder, new String[]{"id"});

        Number key = keyHolder.getKey();
        if (key != null) {
            joueur.setId(key.intValue());
        }
        return joueur;
    }
}