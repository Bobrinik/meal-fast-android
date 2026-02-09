package com.mealfast.app.data

import com.google.gson.annotations.SerializedName

enum class MealType {
    @SerializedName("breakfast", alternate = ["Breakfast"])
    BREAKFAST,
    @SerializedName("lunch", alternate = ["Lunch"])
    LUNCH,
    @SerializedName("dinner", alternate = ["Dinner"])
    DINNER,
    @SerializedName("snack", alternate = ["Snack", "snacks", "Snacks"])
    SNACK
}

data class Ingredient(
    val name: String,
    val grams: Int
)

data class Nutrition(
    val calories: Int = 0,
    val protein: Int = 0,
    val fat: Int = 0,
    val carbs: Int = 0
)

data class Recipe(
    val id: String,
    val name: String,
    val mealType: MealType,
    val prepTime: String,
    val servings: Int,
    val description: String,
    val nutrition: Nutrition,
    val ingredients: List<Ingredient>,
    val instructions: List<String>
)

// External recipe format from JSON files
data class ExternalRecipeEntry(
    val name: String,
    val type: String,
    val ingredients: List<String>,
    val instructions: String,
    @SerializedName("source_citations")
    val sourceCitations: List<Int>? = null
)

data class ExternalRecipesFile(
    val recipes: List<ExternalRecipeEntry>
)

// Meal type display info
data class MealTypeInfo(
    val label: String,
    val icon: String,
    val description: String
)

val mealTypeInfoMap = mapOf(
    MealType.BREAKFAST to MealTypeInfo("Breakfast", "☀️", "Start your day right"),
    MealType.LUNCH to MealTypeInfo("Lunch", "🌤️", "Midday fuel"),
    MealType.DINNER to MealTypeInfo("Dinner", "🌙", "Evening delights"),
    MealType.SNACK to MealTypeInfo("Snacks", "🍎", "Keep your energy up")
)
