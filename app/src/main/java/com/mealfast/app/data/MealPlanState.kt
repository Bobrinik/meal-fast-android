package com.mealfast.app.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * State management for meal planning, equivalent to the Zustand store in the React app.
 * Uses Compose mutableStateOf for reactivity.
 */
class MealPlanState {
    var selectedMealTypes by mutableStateOf<List<MealType>>(emptyList())
        private set

    var selectedRecipes by mutableStateOf<Map<MealType, List<Recipe>>>(
        mapOf(
            MealType.BREAKFAST to emptyList(),
            MealType.LUNCH to emptyList(),
            MealType.DINNER to emptyList(),
            MealType.SNACK to emptyList()
        )
    )
        private set

    var currentMealTypeIndex by mutableStateOf(0)
        private set

    fun toggleMealType(type: MealType) {
        selectedMealTypes = if (selectedMealTypes.contains(type)) {
            selectedMealTypes - type
        } else {
            selectedMealTypes + type
        }
    }

    fun addRecipe(recipe: Recipe) {
        val current = selectedRecipes[recipe.mealType] ?: emptyList()
        selectedRecipes = selectedRecipes + (recipe.mealType to current + recipe)
    }

    fun removeRecipe(recipeId: String, mealType: MealType) {
        val current = selectedRecipes[mealType] ?: emptyList()
        selectedRecipes = selectedRecipes + (mealType to current.filter { it.id != recipeId })
    }

    fun nextMealType(): Boolean {
        return if (currentMealTypeIndex < selectedMealTypes.size - 1) {
            currentMealTypeIndex++
            true
        } else {
            false
        }
    }

    fun previousMealType() {
        currentMealTypeIndex = maxOf(0, currentMealTypeIndex - 1)
    }

    fun resetSelection() {
        selectedMealTypes = emptyList()
        selectedRecipes = mapOf(
            MealType.BREAKFAST to emptyList(),
            MealType.LUNCH to emptyList(),
            MealType.DINNER to emptyList(),
            MealType.SNACK to emptyList()
        )
        currentMealTypeIndex = 0
    }

    fun loadPlan(plan: com.mealfast.app.data.SavedMealPlan) {
        selectedMealTypes = plan.selectedMealTypes
        selectedRecipes = plan.recipes
        currentMealTypeIndex = 0
    }

    fun isRecipeSelected(recipeId: String): Boolean {
        return selectedRecipes.values.any { recipes ->
            recipes.any { it.id == recipeId }
        }
    }

    fun getCurrentMealType(): MealType? {
        return selectedMealTypes.getOrNull(currentMealTypeIndex)
    }

    fun getAllSelectedRecipes(): List<Recipe> {
        return selectedRecipes.values.flatten()
    }

    fun getAggregatedIngredients(): Map<String, Int> {
        val ingredients = mutableMapOf<String, Int>()
        getAllSelectedRecipes().forEach { recipe ->
            recipe.ingredients.forEach { ingredient ->
                val key = ingredient.name.lowercase().trim()
                ingredients[key] = (ingredients[key] ?: 0) + ingredient.grams
            }
        }
        return ingredients.toSortedMap()
    }

    companion object {
        val mainMealTypes = listOf(MealType.BREAKFAST, MealType.LUNCH, MealType.DINNER)
    }
}
