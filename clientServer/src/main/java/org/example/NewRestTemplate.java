package org.example;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;

@Service
public class NewRestTemplate  implements IngredientService{
    private final RestTemplate restTemplate = new RestTemplate();




    @Override
    public Iterable<Ingredient> findAll(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        HttpEntity<?> entity = new HttpEntity<>(headers);

        ResponseEntity<Ingredient[]> response = restTemplate.exchange(
                "http://localhost:8080/ingredients",
                HttpMethod.GET,
                entity,
                Ingredient[].class);
        return Arrays.asList(response.getBody());
    }

}
