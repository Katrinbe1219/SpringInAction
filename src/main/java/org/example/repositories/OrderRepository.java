package org.example.repositories;

import org.example.models.TacoOrder;
import org.springframework.data.repository.CrudRepository;

import java.util.UUID;

public interface OrderRepository  extends CrudRepository<TacoOrder, String> {

}
