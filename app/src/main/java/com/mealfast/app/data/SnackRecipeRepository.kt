package com.mealfast.app.data

object SnackRecipeRepository {

    fun getRecipes(): List<Recipe> = listOf(
        Recipe(
            id = "s1",
            name = "Banana & Almond Butter Snack",
            mealType = MealType.SNACK,
            prepTime = "5 min",
            servings = 1,
            description = "Quick and easy banana almond butter smoothie bowl",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Medium banana", 0),
                Ingredient("Almond butter", 20),
                Ingredient("Whey protein", 40),
                Ingredient("Corn flakes", 30),
                Ingredient("Almond milk", 300)
            ),
            instructions = listOf(
                "Mix everything until smoothie texture and enjoy as a smoothie bowl or shake."
            )
        ),
        Recipe(
            id = "s2",
            name = "Granola, Almond Milk & Almonds",
            mealType = MealType.SNACK,
            prepTime = "2 min",
            servings = 1,
            description = "Simple and quick granola snack",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Granola", 60),
                Ingredient("Almond milk", 150),
                Ingredient("Almonds/almond butter", 40)
            ),
            instructions = listOf(
                "Combine all ingredients in a bowl and enjoy"
            )
        ),
        Recipe(
            id = "s3",
            name = "Apple, Cashew Butter & Bread",
            mealType = MealType.SNACK,
            prepTime = "5 min",
            servings = 1,
            description = "Quick and healthy apple and cashew butter snack",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Apple", 300),
                Ingredient("Cashew butter", 40),
                Ingredient("3 slices whole grain bread", 0)
            ),
            instructions = listOf(
                "Slice the apple and spread cashew butter on bread",
                "Serve together"
            )
        )
    )
}
