package org.example.rest_controllers;

import org.example.models.Ingredient;
import org.example.repositories.IngredientRepository;
import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.StreamSupport;

@RestController
@RequestMapping(path = "/api/ingredients", consumes = "application/json")
public class IngredientsController {

    IngredientRepository ingredientRepository;

    public IngredientsController(IngredientRepository ingredientRepository) {
        this.ingredientRepository = ingredientRepository;
    }

    @GetMapping
    public List<EntityModel<Ingredient> >getIngredients(){
        List<Ingredient> ingredients = StreamSupport.stream(ingredientRepository.findAll().spliterator(),false).toList();

        return ingredients.stream().map(ingr ->
                EntityModel.of(ingr,
                        linkTo(methodOn(
                                IngredientsController.class)
                                .getIngredient(ingr.getId())
                        ).withSelfRel()
                )).toList();
    }

    @GetMapping("/{id}")
    public EntityModel<Ingredient> getIngredient(
            @PathVariable("id") String id
    ){
        Ingredient ingr = ingredientRepository.findById(id).orElse(null);
        if (ingr == null) {
            return null;
        }
        return EntityModel.of(ingr,
                linkTo(methodOn(IngredientsController.class).getIngredient(id)).withSelfRel(),
                linkTo(methodOn(IngredientsController.class).getIngredients()).withRel("ingredients"));
    }
}
