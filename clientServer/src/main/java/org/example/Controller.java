package org.example;

import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@RestController
public class Controller {

    private final IngredientService ingredientService;
    public Controller(IngredientService ingredientService) {
        this.ingredientService = ingredientService;
    }

    @GetMapping("/ingr")
    public List<Ingredient> listIngredients(
            @RegisteredOAuth2AuthorizedClient("taco-admin-client")
            OAuth2AuthorizedClient authorizedClient) {

        String accessToken = authorizedClient.getAccessToken().getTokenValue();
        Iterable<Ingredient> ingredients = ingredientService.findAll(accessToken);
        // Преобразуем Iterable в List, если нужно (или можно оставить Iterable, Jackson тоже поймёт)
        return ingredients instanceof List ? (List<Ingredient>) ingredients :
                StreamSupport.stream(ingredients.spliterator(), false).collect(Collectors.toList());
    }

}
