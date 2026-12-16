package com.ask.services;

import com.ask.model.Recipe;
import com.ask.model.User;
import com.ask.repository.RecipeRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class RecipeServiceImpl  implements RecipeService{

    @Autowired
    RecipeRepository recipeRepository;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public Recipe createRecipe(Recipe recipe, User user) {
        Recipe newRecipe = new Recipe();
        newRecipe.setImage(recipe.getImage());
        newRecipe.setCreatedDate(LocalDate.now());
        newRecipe.setDescription(recipe.getDescription());
        newRecipe.setTitle(recipe.getTitle());
        newRecipe.setVegetarian(recipe.isVegetarian());
        newRecipe.setUser(user);
        return recipeRepository.save(newRecipe);
    }

    @Override
    public Recipe findRecipeById(Long id) {
       Optional<Recipe> recipe =  recipeRepository.findById(id);
       return recipe.orElse(
               recipe.orElseThrow()
       );
    }

    @Override
    public void deleteRecipe(Long id) {
        findRecipeById(id);
        recipeRepository.deleteById(id);
    }

    @Override
    public Recipe updateRecipe(Recipe recipe, Long id) {
        Recipe oldrecipe  = findRecipeById(id);
        oldrecipe.setTitle(recipe.getTitle());
//        modelMapper.map(recipe, oldrecipe);
        return recipeRepository.save(oldrecipe);
    }

    @Override
    public List<Recipe> findAllRecipe() {
        return recipeRepository.findAll();
    }

    @Override
    public Recipe likeRecipe(Long recipeId, User user) {
        Recipe recipe = findRecipeById(recipeId);
        if(recipe.getLikes().contains(user.getId())){
            recipe.getLikes().remove(user.getId());
        } else {
            recipe.getLikes().add(user.getId());
        }
        return recipeRepository.save(recipe);
    }
}
