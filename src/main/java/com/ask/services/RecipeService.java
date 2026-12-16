package com.ask.services;

import com.ask.model.Recipe;
import com.ask.model.User;

import java.util.List;

public interface RecipeService {

    Recipe createRecipe(Recipe recipe, User user);

    Recipe findRecipeById(Long id);

    void deleteRecipe(Long id);

    Recipe updateRecipe(Recipe recipe, Long id);

    List<Recipe> findAllRecipe();

    Recipe likeRecipe(Long recipeId, User user);
}
