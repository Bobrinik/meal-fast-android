package com.mealfast.app.data

object BreakfastRecipeRepository {

    fun getRecipes(): List<Recipe> = listOf(
        Recipe(
            id = "b1",
            name = "Avocado Toast with Poached Eggs",
            mealType = MealType.BREAKFAST,
            prepTime = "15 min",
            servings = 2,
            description = "Creamy avocado on toasted sourdough topped with perfectly poached eggs",
            nutrition = Nutrition(calories = 412, protein = 18, fat = 24, carbs = 32),
            ingredients = listOf(
                Ingredient("Sourdough bread", 120),
                Ingredient("Ripe avocado", 150),
                Ingredient("Eggs", 100),
                Ingredient("White vinegar", 15),
                Ingredient("Salt", 2),
                Ingredient("Black pepper", 1),
                Ingredient("Red pepper flakes", 1),
                Ingredient("Fresh chives, chopped", 5)
            ),
            instructions = listOf(
                "Toast the sourdough bread until golden",
                "Mash avocado with salt and pepper",
                "Poach eggs in simmering water with vinegar for 3-4 minutes",
                "Spread avocado on toast and top with poached eggs",
                "Garnish with chives and red pepper flakes"
            )
        ),
        Recipe(
            id = "b2",
            name = "Greek Yogurt Parfait",
            mealType = MealType.BREAKFAST,
            prepTime = "10 min",
            servings = 1,
            description = "Layers of creamy yogurt, crunchy granola, and fresh berries",
            nutrition = Nutrition(calories = 388, protein = 22, fat = 12, carbs = 48),
            ingredients = listOf(
                Ingredient("Greek yogurt", 200),
                Ingredient("Granola", 50),
                Ingredient("Mixed berries", 80),
                Ingredient("Honey", 30),
                Ingredient("Chia seeds", 10)
            ),
            instructions = listOf(
                "Layer half the yogurt in a glass or bowl",
                "Add half the granola and berries",
                "Repeat with remaining yogurt, granola, and berries",
                "Drizzle with honey and sprinkle chia seeds"
            )
        ),
        Recipe(
            id = "b3",
            name = "Fluffy Banana Pancakes",
            mealType = MealType.BREAKFAST,
            prepTime = "20 min",
            servings = 4,
            description = "Light and fluffy pancakes with mashed banana and maple syrup",
            nutrition = Nutrition(calories = 398, protein = 12, fat = 10, carbs = 65),
            ingredients = listOf(
                Ingredient("All-purpose flour", 250),
                Ingredient("Ripe bananas, mashed", 200),
                Ingredient("Eggs", 100),
                Ingredient("Milk", 360),
                Ingredient("Sugar", 30),
                Ingredient("Baking powder", 10),
                Ingredient("Salt", 3),
                Ingredient("Butter for cooking", 30),
                Ingredient("Maple syrup", 60)
            ),
            instructions = listOf(
                "Mix flour, sugar, baking powder, and salt",
                "Whisk eggs, milk, and mashed bananas",
                "Combine wet and dry ingredients until just mixed",
                "Cook pancakes on buttered griddle until bubbles form",
                "Flip and cook until golden brown",
                "Serve with maple syrup"
            )
        ),
        Recipe(
            id = "b4",
            name = "Veggie Breakfast Burrito",
            mealType = MealType.BREAKFAST,
            prepTime = "25 min",
            servings = 2,
            description = "Scrambled eggs with peppers, onions, and cheese wrapped in a warm tortilla",
            nutrition = Nutrition(calories = 446, protein = 24, fat = 22, carbs = 38),
            ingredients = listOf(
                Ingredient("Eggs", 200),
                Ingredient("Large flour tortillas", 120),
                Ingredient("Bell pepper, diced", 80),
                Ingredient("Onion, diced", 40),
                Ingredient("Shredded cheese", 60),
                Ingredient("Salsa", 40),
                Ingredient("Salt", 2),
                Ingredient("Black pepper", 1),
                Ingredient("Butter", 15)
            ),
            instructions = listOf(
                "Sauté peppers and onions in butter until soft",
                "Add beaten eggs and scramble until cooked",
                "Warm tortillas in a dry pan",
                "Fill tortillas with eggs, cheese, and salsa",
                "Fold and roll into burritos"
            )
        ),
        Recipe(
            id = "b5",
            name = "Overnight Oats",
            mealType = MealType.BREAKFAST,
            prepTime = "5 min + overnight",
            servings = 1,
            description = "No-cook oats soaked overnight for a creamy, ready-to-eat breakfast",
            nutrition = Nutrition(calories = 398, protein = 16, fat = 14, carbs = 52),
            ingredients = listOf(
                Ingredient("Rolled oats", 50),
                Ingredient("Milk", 120),
                Ingredient("Greek yogurt", 60),
                Ingredient("Maple syrup", 20),
                Ingredient("Berries", 50),
                Ingredient("Almond butter", 20)
            ),
            instructions = listOf(
                "Combine oats, milk, yogurt, and maple syrup in a jar",
                "Stir well and refrigerate overnight",
                "In the morning, top with berries and almond butter",
                "Enjoy cold or microwave for 1-2 minutes"
            )
        ),
        Recipe(
            id = "b6",
            name = "Protein Oat Pancakes",
            mealType = MealType.BREAKFAST,
            prepTime = "15 min",
            servings = 1,
            description = "High protein pancakes with oats and egg whites",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Oats", 130),
                Ingredient("2 eggs + 2 egg whites", 0),
                Ingredient("Low fat Greek yogurt", 120),
                Ingredient("Topping: honey/maple syrup", 15),
                Ingredient("Topping: berries", 100),
                Ingredient("Topping: chopped almonds", 10)
            ),
            instructions = listOf(
                "Add all ingredients into a blender and blend until smooth",
                "Cook on medium low heat for a minute each side",
                "Stack it up, add maple syrup and fruits"
            )
        ),
        Recipe(
            id = "b7",
            name = "Apple Walnut Oatmeal",
            mealType = MealType.BREAKFAST,
            prepTime = "10 min",
            servings = 1,
            description = "Warm oatmeal with apple, cinnamon, and walnuts",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Oats", 40),
                Ingredient("Almond milk", 150),
                Ingredient("Water", 150),
                Ingredient("Grated apple", 150),
                Ingredient("Whey protein", 30),
                Ingredient("Flaxseeds", 15),
                Ingredient("Walnuts", 15),
                Ingredient("Cinnamon", 0)
            ),
            instructions = listOf(
                "Cook oats and flaxseed in milk and water",
                "At the end add grated apple, cinnamon, walnuts and protein powder"
            )
        ),
        Recipe(
            id = "b8",
            name = "Healthy French Toast",
            mealType = MealType.BREAKFAST,
            prepTime = "15 min",
            servings = 1,
            description = "French toast made with almond milk and whey protein",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Almond milk", 100),
                Ingredient("Whey protein", 20),
                Ingredient("3 slices whole grain toast", 50),
                Ingredient("2 eggs", 0),
                Ingredient("Topping: whey protein", 15),
                Ingredient("Topping: milk", 40),
                Ingredient("Topping: berries", 120),
                Ingredient("Topping: chopped almonds/hazelnuts", 40)
            ),
            instructions = listOf(
                "Whisk eggs, vanilla and cinnamon (if you like)",
                "Add mixture of whey and milk. Dip bread slices, turning to coat evenly on both sides",
                "Cook bread slices on a non-stick pan until cooked through and browned on both sides",
                "Add topping"
            )
        ),
        Recipe(
            id = "b9",
            name = "Chocolate Hazelnut Mug Cake",
            mealType = MealType.BREAKFAST,
            prepTime = "20 min",
            servings = 1,
            description = "Quick microwave mug cake with chocolate and hazelnuts",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Oat flour", 110),
                Ingredient("Whey protein", 40),
                Ingredient("Dark chocolate", 30),
                Ingredient("Ground hazelnuts", 10),
                Ingredient("Full fat Greek yogurt", 80),
                Ingredient("2 eggs", 0)
            ),
            instructions = listOf(
                "Mix all ingredients and transfer into a mug",
                "Add chocolate and hazelnuts on top",
                "Bake for 15-20 minutes at 200°C",
                "Serve with 100g berries"
            )
        ),
        Recipe(
            id = "b10",
            name = "Green Smoothie Bowl",
            mealType = MealType.BREAKFAST,
            prepTime = "5 min",
            servings = 1,
            description = "Nutrient-packed green smoothie bowl with spinach and fruits",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Baby spinach", 0),
                Ingredient("Chia seeds", 0),
                Ingredient("Oats", 90),
                Ingredient("Whey protein", 30),
                Ingredient("Almond milk", 200),
                Ingredient("Full fat Greek yogurt", 150),
                Ingredient("Almond butter", 30),
                Ingredient("1 medium banana (frozen)", 0)
            ),
            instructions = listOf(
                "Mix everything until smoothie texture"
            )
        ),
        Recipe(
            id = "b11",
            name = "Overnight Oats (Cocoa)",
            mealType = MealType.BREAKFAST,
            prepTime = "5 min + overnight",
            servings = 1,
            description = "Chocolate flavored overnight oats",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Oats", 90),
                Ingredient("Chia seeds", 20),
                Ingredient("Whey protein", 40),
                Ingredient("Almond milk", 150),
                Ingredient("Full fat Greek yogurt", 150),
                Ingredient("Cocoa powder", 0)
            ),
            instructions = listOf(
                "Combine ingredients and refrigerate overnight"
            )
        ),
        Recipe(
            id = "b12",
            name = "Turkey & Avocado Toast Plate",
            mealType = MealType.BREAKFAST,
            prepTime = "10 min",
            servings = 1,
            description = "Scrambled eggs with turkey and avocado toast",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("3 eggs + 1 tsp olive oil", 0),
                Ingredient("Smoked turkey breast", 40),
                Ingredient("Light cream cheese", 50),
                Ingredient("Avocado", 80),
                Ingredient("Whole grain bread", 50)
            ),
            instructions = listOf(
                "Scramble eggs in oil",
                "Toast bread, top with turkey, cream cheese, and avocado"
            )
        ),
        Recipe(
            id = "b13",
            name = "Cottage Cheese Pancakes",
            mealType = MealType.BREAKFAST,
            prepTime = "15 min",
            servings = 1,
            description = "Protein-rich pancakes made with cottage cheese",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Oats", 80),
                Ingredient("Cottage cheese", 150),
                Ingredient("Banana", 100),
                Ingredient("Honey", 10),
                Ingredient("2 Eggs", 0)
            ),
            instructions = listOf(
                "Blend all ingredients except honey",
                "Cook small pancakes on a lightly oiled pan",
                "Drizzle honey on top"
            )
        ),
        Recipe(
            id = "b14",
            name = "High Protein French Toast",
            mealType = MealType.BREAKFAST,
            prepTime = "15 min",
            servings = 1,
            description = "French toast topped with yogurt and protein powder",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("2 Eggs", 0),
                Ingredient("2 slices whole grain toast", 0),
                Ingredient("Almond milk", 100),
                Ingredient("Topping: low fat greek yogurt", 200),
                Ingredient("Topping: protein powder", 0),
                Ingredient("Topping: almond butter", 20),
                Ingredient("Topping: 1 medium banana", 0)
            ),
            instructions = listOf(
                "Whisk eggs, milk, protein powder, vanilla and cinnamon",
                "Dip bread slices, turning to coat evenly",
                "Cook on non-stick pan until browned",
                "Add topping"
            )
        ),
        Recipe(
            id = "b15",
            name = "Tofu Scramble",
            mealType = MealType.BREAKFAST,
            prepTime = "15 min",
            servings = 2,
            description = "Savory tofu scramble with turmeric and veggies",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Firm Tofu", 400),
                Ingredient("Olive oil", 0),
                Ingredient("Soy sauce", 0),
                Ingredient("Onion, Garlic, Pepper", 0),
                Ingredient("Spices: Turmeric, Cumin, Salt, Pepper", 0)
            ),
            instructions = listOf(
                "Chop and fry onion",
                "Add garlic, spices, and pepper",
                "Crumble tofu and stir in with soy sauce",
                "Fry until cooked"
            )
        ),
        Recipe(
            id = "b16",
            name = "Breakfast Protein Cookie",
            mealType = MealType.BREAKFAST,
            prepTime = "15 min",
            servings = 2,
            description = "Baked protein cookie for a quick breakfast",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Oat flour", 80),
                Ingredient("Vegan protein powder", 0),
                Ingredient("Peanut butter", 0),
                Ingredient("Maple syrup", 0),
                Ingredient("Almond milk", 0)
            ),
            instructions = listOf(
                "Mix all ingredients and make 2 cookies",
                "Cook in air fryer/oven for 10 minutes at 180°C",
                "Eat one for breakfast, one for snack"
            )
        )
    )
}
