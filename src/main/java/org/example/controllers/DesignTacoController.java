package org.example.controllers;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.models.Ingredient;
import org.example.models.Taco;
import org.example.models.TacoOrder;
import org.example.repositories.IngredientRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("/design")
@SessionAttributes("tacoOrder")
public class  DesignTacoController{

    private final IngredientRepository ingredientRepository;

    public DesignTacoController(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }


    @ModelAttribute
    // will be invoked when a request is handled
    // will construct list of Ingredietns objects to be put into the model
    public void addIngredientsToModel(Model model){
        Iterable<Ingredient> ingredients = ingredientRepository.findAll();

        Ingredient.Type[ ] types = Ingredient.Type.values();
        for (Ingredient.Type type: types){
            // ключ-значение ; String - Object
            model.addAttribute(type.toString().toLowerCase(), filterByType((List<Ingredient>) ingredients, type));
        }
    }

    private Iterable<Ingredient> filterByType(List<Ingredient> ingredients, Ingredient.Type type){
        return ingredients.stream().filter(x -> x.getType().equals(type))
                .collect(Collectors.toList());
    }

    @ModelAttribute(name="tacoOrder")
    public TacoOrder order(){
        // the tacoOrder object as being referred in SessionAttribute
        // holds state for the order being build as the user creates tacos across multiple requests
        return new TacoOrder();
    }

    @ModelAttribute(name="taco")
    public Taco taco(){
        return new Taco();
    }

    @GetMapping
    public String showDesignForm(){
        // returns logical name of the view
        // that will be used to render the model to the browser
        return "design";
    }

    @PostMapping
    // when form i submitted, the fields int the form are bound to properties into processTaco
    // Taco is created automatically , we have a function to create it
    public String processTaco(
            @Valid Taco taco,
            Errors errors,
            @ModelAttribute TacoOrder tacoOrder){
        if (errors.hasErrors()){
            // если оставлять код, как в прошлые разы, то будут выходить ошибки из-за того,
            // что rejected value [TMTO,SLSA,SRCR]; - вот что берет spring из это штуки
            System.out.println(taco);
            System.out.println(errors.getAllErrors());
            return "design";
        }

        tacoOrder.addTaco(taco);
        log.info("Processing taco: {}", taco);
        return "redirect:/orders/current";
    }


}
