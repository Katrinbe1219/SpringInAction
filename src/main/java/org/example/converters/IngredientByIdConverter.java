package org.example.converters;



import org.example.models.Ingredient;
import org.example.repositories.IngredientRepository;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import org.example.models.Ingredient.Type;

@Component // to make it discoverable as a bean in the Spring application context
// will auto register them with Spring MVC to be used when the conversion of request parameters to bound properties is needed
public class IngredientByIdConverter implements Converter<String, Ingredient> {
    private final IngredientRepository ingredientRepository;

    public IngredientByIdConverter(IngredientRepository ingredientRepository){
        this.ingredientRepository = ingredientRepository;
    }

    @Override
    public Ingredient convert(String s) {
        return ingredientRepository.findById(s).orElse(null);
    }


}
