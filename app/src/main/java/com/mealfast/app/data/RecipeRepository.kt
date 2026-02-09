package com.mealfast.app.data

import android.content.Context


object RecipeRepository {
    private var cachedRecipes: List<Recipe>? = null


    fun getRecipes(context: Context): List<Recipe> {
        cachedRecipes?.let { return it }

        val all = getBuiltInRecipes()
        cachedRecipes = all
        return all
    }

    fun getRecipesByMealType(context: Context, mealType: MealType): List<Recipe> {
        return getRecipes(context).filter { it.mealType == mealType }
    }

    private fun getBuiltInRecipes(): List<Recipe> =
        BreakfastRecipeRepository.getRecipes() +
        LunchRecipeRepository.getRecipes() +
        DinnerRecipeRepository.getRecipes() +
        SnackRecipeRepository.getRecipes()
}
