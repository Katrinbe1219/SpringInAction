package org.example.spring_repositories;

import org.example.models.Ingredient;
import org.example.models.IngredientRef;
import org.example.models.Taco;
import org.example.models.TacoOrder;
import org.example.repositories.OrderRepository;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.PreparedStatementCreatorFactory;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Types;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

@Repository
public class JdbcOrderRepository implements OrderRepository {

    private JdbcOperations jdbcOperations;

    public JdbcOrderRepository(JdbcOperations jdbcOperations) {
        this.jdbcOperations = jdbcOperations;
    }


    @Override
    @Transactional
    public TacoOrder save(TacoOrder order) {
        PreparedStatementCreatorFactory pscf = new PreparedStatementCreatorFactory(
                "INSERT INTO Taco_Order " +
                        " (delivery_name, delivery_street, delivery_city," +
                        " delivery_state, delivery_zip, cc_number, " +
                        " cc_expiration, cc_cvv, placed_at ) " +
                        " VALUES (?,?,?,?,?,?,?,?,?) ",
                Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,
                Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,
                Types.VARCHAR,Types.VARCHAR,Types.TIMESTAMP
        );

        pscf.setReturnGeneratedKeys(true);

        order.setPlacedAt(new Date());

        PreparedStatementCreator psc = pscf.newPreparedStatementCreator(
                Arrays.asList(
                        order.getDeliveryCity(),
                        order.getDeliveryStreet(),
                        order.getDeliveryCity(),
                        order.getDeliveryState(),
                        order.getDeliveryZip(),
                        order.getCcNumber(),
                        order.getCcExpiration(),
                        order.getCcCVV(),
                        order.getPlacedAt()
                )
        );

        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcOperations.update(psc, keyHolder);
        long orderId = keyHolder.getKey().longValue();
        order.setId(orderId);

        List<Taco> tacoes  =order.getTacos();
        int i = 0;
        for (Taco taco : tacoes) {
            saveTaco(orderId, i++, taco);
        }
        return order;
    }

    private long saveTaco(long orderId, int tacoId, Taco taco ){
        taco.setCreatedAT(new Date());
        PreparedStatementCreatorFactory pscf = new PreparedStatementCreatorFactory(
                "INSERT INTO Taco " +
                        "(name, created_at, taco_order, taco_order_key) " +
                        "values (?,?,?,?) ",
                Types.VARCHAR, Types.TIMESTAMP, Types.BIGINT, Types.BIGINT
        );
        pscf.setReturnGeneratedKeys(true);
        GeneratedKeyHolder keyHolder = new GeneratedKeyHolder();

        PreparedStatementCreator psc = pscf.newPreparedStatementCreator(
                Arrays.asList(
                        taco.getName(),
                        taco.getCreatedAT(),
                        orderId,
                        tacoId
                )
        );

        jdbcOperations.update(psc, keyHolder);
        long tacoNewId = keyHolder.getKey().longValue();
        taco.setId(tacoNewId);

        saveIngredientRefs(tacoNewId, taco.getIngredients());
        return tacoNewId;

    }

    private void saveIngredientRefs(long tacoId, List<IngredientRef> ingredients) {
        int key = 0;

        for (IngredientRef ingrRef : ingredients){
            jdbcOperations.update(
                    "insert into Ingredient_Ref (ingredient, taco, taco_key) " +
                            "values (?,?,?) ",
                    ingrRef.getIngredient(), tacoId, key++
            );
        }
    }
}
