package org.example.rest_controllers;

import org.example.models.Taco;
import org.example.models.TacoOrder;
import org.example.repositories.OrderRepository;
import org.example.repositories.TacoRepository;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/tacos", produces = "application/json")
@CrossOrigin(origins = "http://tacocloud:8080")
public class TacoController {
    private TacoRepository tacoRepository;
    private OrderRepository orderRepository;

    public TacoController(TacoRepository tacoRepository) {
        this.tacoRepository = tacoRepository;
    }

    @GetMapping(params = "recent")
    // вызовется только если api/tacos?recent
    public Iterable<Taco> getTacos(){
        PageRequest page = PageRequest.of(
                0,12, Sort.by("createdAT").descending()
        );

        return tacoRepository.findAll(page);
    }

    @GetMapping("/{id}")
    public Taco getTaco(@PathVariable("id") long id){
        return tacoRepository.findById(id).orElse(null);
    }

    @PostMapping(consumes = "application/json")
    @ResponseStatus(HttpStatus.CREATED)
    public Taco postTaco(@RequestBody Taco taco){
        return tacoRepository.save(taco);
    }

    @PutMapping(path="/{orderId}", consumes = "application/json")
    public TacoOrder putOrder(
            @PathVariable("orderId") Long orderId,
            @RequestBody TacoOrder tacoOrder
    ){
        tacoOrder.setId(orderId);
        return orderRepository.save(tacoOrder);
    }

    @PatchMapping(path="/{orderId}", consumes = "application/json")
    public TacoOrder patchOrder(
            @PathVariable("orderId") Long orderId,
            @RequestBody TacoOrder patch
    ){
        TacoOrder order = orderRepository.getTacoOrderById(orderId);

        if (patch.getDeliveryCity() != null){
            order.setDeliveryCity(patch.getDeliveryCity());
        }

        if (patch.getDeliveryState() != null){
            order.setDeliveryState(patch.getDeliveryState());
        }

        if (patch.getDeliveryZip() != null){
            order.setDeliveryZip(patch.getDeliveryZip());
        }

        if (patch.getDeliveryStreet() != null){
            order.setDeliveryStreet(patch.getDeliveryStreet());
        }

        if (patch.getCcNumber() != null){
            order.setCcNumber(patch.getCcNumber());
        }

        if (patch.getCcExpiration() != null){
            order.setCcExpiration(patch.getCcExpiration());
        }
        return orderRepository.save(order);
    }

    @DeleteMapping("/{orderId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOrder(
            @PathVariable("orderId") Long orderId
    ){
        try {
            orderRepository.deleteById(orderId);
        }catch (EmptyResultDataAccessException e){

        }

    }
}
