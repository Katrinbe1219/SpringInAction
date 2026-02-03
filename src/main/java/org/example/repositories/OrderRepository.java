package org.example.repositories;

import org.example.models.TacoOrder;

public interface OrderRepository {
    TacoOrder save(TacoOrder order);
}
