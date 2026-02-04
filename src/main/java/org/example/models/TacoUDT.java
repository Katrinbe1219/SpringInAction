package org.example.models;

import lombok.Data;
import org.springframework.data.cassandra.core.mapping.UserDefinedType;

import java.util.List;

@UserDefinedType("taco")
@Data
public class TacoUDT {
    private final String name;
    private List<IngredientUDT> ingredientUDTS;
}
