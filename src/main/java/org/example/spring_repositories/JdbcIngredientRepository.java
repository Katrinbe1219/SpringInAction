package org.example.spring_repositories;

import org.example.models.Ingredient;
import org.example.repositories.IngredientRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

@Repository
public class JdbcIngredientRepository implements IngredientRepository {

    private JdbcTemplate jdbcTemplate;

    public JdbcIngredientRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Iterable<Ingredient> findAll() {
        return jdbcTemplate.query("select  id,name,type FROM Ingredient", this::mapRowTOingredient);
    }

    @Override
    public Optional<Ingredient> findById(String id) {
        return jdbcTemplate.queryForObject("SELECT id, name, type FROM Ingredient WHERE id=?",
                new RowMapper  <Optional<Ingredient>>() {

                    public Optional<Ingredient> mapRow(ResultSet rs, int rowNum) throws SQLException {
                        return Optional.of (new Ingredient(rs.getString("id"), rs.getString("name"), Ingredient.Type.valueOf(rs.getString("type"))));
                    };
                }, id);

    }

    @Override
    public Ingredient save(Ingredient ingredient) {
        jdbcTemplate.update(
                "INSERT INTO Ingredient (id,name, type) VALUES (?,?,?)",
                ingredient.getId(), ingredient.getName(), ingredient.getType().toString()
        );
        return ingredient;
    }

    private Ingredient mapRowTOingredient(ResultSet row, int rowNum) throws SQLException {
        return new Ingredient(
                row.getString("id"),
                row.getString("name"),
                Ingredient.Type.valueOf(row.getString("type"))
        );

    }
}
