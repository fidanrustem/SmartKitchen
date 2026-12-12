package com.example.cloudkitchen.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Entity
public class Ingredient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    @NotBlank
    private String name;
    @JsonIgnore
    private String category;
    @OneToMany(mappedBy = "ingredient")
    private List<RecipeIngredient> recipeIngredients;


}
