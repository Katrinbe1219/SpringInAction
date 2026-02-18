package org.example.repositories;

import org.example.models.Taco;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;

import java.util.List;


public interface TacoRepository extends CrudRepository<Taco, Long> {
    List<Taco> findAll (Pageable pageable);
}
