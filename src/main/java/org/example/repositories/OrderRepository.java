package org.example.repositories;

import org.example.models.TacoOrder;
import org.springframework.data.repository.CrudRepository;

public interface OrderRepository  extends CrudRepository<TacoOrder, Long> {
    TacoOrder getTacoOrderById(Long id);
}
