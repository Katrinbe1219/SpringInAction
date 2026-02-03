package org.example.controllers;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.models.TacoOrder;
import org.example.spring_repositories.JdbcOrderRepository;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

@Slf4j
@Controller
@RequestMapping("/orders")
@SessionAttributes("tacoOrder")
public class OrderController {

    private JdbcOrderRepository jdbcOrderRepository;

    public OrderController(JdbcOrderRepository jdbcOrderRepository) {
        this.jdbcOrderRepository = jdbcOrderRepository;
    }

    @GetMapping("/current")
    public String orderForm(){
        return "orderForm";
    }

    @PostMapping
    public String proccessTacoOrder(@Valid TacoOrder order,
                                    Errors errors,
                                    SessionStatus sessionStatus){

        if (errors.hasErrors()) {
            return"orderForm";
        }
        jdbcOrderRepository.save(order);
        log.info("Order submitted: {}", order);
        sessionStatus.setComplete();
        return "redirect:/";
    }
}
