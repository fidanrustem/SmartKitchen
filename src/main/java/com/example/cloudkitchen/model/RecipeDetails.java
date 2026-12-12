package com.example.cloudkitchen.model;



import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.Id;
import java.util.*;

@Document(collection = "recipe_details")
public class RecipeDetails {
    @Id
    private String id;
    private Long recipeId;
    private Integer calories;
    private List<String> dietTags = new ArrayList<>();
    private List<String> steps = new ArrayList<>();
    private List<ReviewItem> reviews = new ArrayList<>();

    public RecipeDetails() {}

    public Long getRecipeId() {
        return recipeId;
    }

    public void setRecipeId(Long recipeId) {
        this.recipeId = recipeId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Integer getCalories() {
        return calories;
    }

    public void setCalories(Integer calories) {
        this.calories = calories;
    }

    public List<String> getDietTags() {
        return dietTags;
    }

    public void setDietTags(List<String> dietTags) {
        this.dietTags = dietTags;
    }

    public List<String> getSteps() {
        return steps;
    }

    public void setSteps(List<String> steps) {
        this.steps = steps;
    }

    public List<ReviewItem> getReviews() {
        return reviews;
    }

    public void setReviews(List<ReviewItem> reviews) {
        this.reviews = reviews;
    }
}
