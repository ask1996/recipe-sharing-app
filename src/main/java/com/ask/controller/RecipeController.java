package com.ask.controller;

import com.ask.model.Recipe;
import com.ask.model.User;
import com.ask.repository.UserRepository;
import com.ask.services.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@RestController
public class RecipeController {
    @Autowired
    RecipeService recipeService;

    @Autowired
    UserRepository userRepository;

    @PostMapping("/recipe/user/{userId}")
    public Recipe createRecipe(@RequestBody Recipe recipe, @PathVariable Long userId){
        Optional<User> user = userRepository.findById(userId);
        return  recipeService.createRecipe(recipe, user.get());
    }


    @GetMapping("/recipes")
    public List<Recipe> getAllRecipes(){
        return recipeService.findAllRecipe();
    }

    @DeleteMapping("/recipes/{recipeId}")
    public void deleteRecipe(@PathVariable Long recipeId){
        recipeService.deleteRecipe(recipeId);
    }
    @PutMapping("/recipes/{recipeId}")
    public Recipe updateRecipe(@RequestBody Recipe recipe,@PathVariable Long recipeId){
        return recipeService.updateRecipe(recipe,recipeId);
    }

    @PutMapping("/recipes/{recipeId}/like/user/{userId}")
    public Recipe likeRecipe(@PathVariable Long recipeId, @PathVariable Long userId){
        Optional<User> user = userRepository.findById(userId);
        return recipeService.likeRecipe(recipeId, user.get());
    }


}
