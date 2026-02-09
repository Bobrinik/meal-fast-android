package com.mealfast.app.data

object DinnerRecipeRepository {

    fun getRecipes(): List<Recipe> = listOf(
        Recipe(
            id = "d1",
            name = "Lemon Herb Roasted Chicken",
            mealType = MealType.DINNER,
            prepTime = "1 hr 15 min",
            servings = 4,
            description = "Juicy whole chicken roasted with lemon, garlic, and fresh herbs",
            nutrition = Nutrition(calories = 444, protein = 42, fat = 28, carbs = 6),
            ingredients = listOf(
                Ingredient("Whole chicken", 1800),
                Ingredient("Lemons", 120),
                Ingredient("Garlic cloves", 30),
                Ingredient("Fresh rosemary and thyme", 20),
                Ingredient("Butter, softened", 60),
                Ingredient("Onion, quartered", 150),
                Ingredient("Salt", 10),
                Ingredient("Black pepper", 3),
                Ingredient("Olive oil", 30)
            ),
            instructions = listOf(
                "Preheat oven to 425°F",
                "Mix butter with herbs, lemon zest, and garlic",
                "Rub butter under and over chicken skin",
                "Stuff cavity with lemon halves, onion, and herbs",
                "Roast for 1 hour until golden and cooked through",
                "Rest 10 minutes before carving"
            )
        ),
        Recipe(
            id = "d2",
            name = "Shrimp Scampi Pasta",
            mealType = MealType.DINNER,
            prepTime = "25 min",
            servings = 4,
            description = "Garlic butter shrimp over linguine with white wine and parsley",
            nutrition = Nutrition(calories = 522, protein = 32, fat = 18, carbs = 58),
            ingredients = listOf(
                Ingredient("Linguine", 450),
                Ingredient("Large shrimp, peeled", 450),
                Ingredient("Garlic, minced", 30),
                Ingredient("White wine", 120),
                Ingredient("Butter", 60),
                Ingredient("Olive oil", 45),
                Ingredient("Fresh parsley", 20),
                Ingredient("Red pepper flakes", 2),
                Ingredient("Lemon juice", 30),
                Ingredient("Parmesan cheese", 40)
            ),
            instructions = listOf(
                "Cook linguine according to package directions",
                "Sauté shrimp in olive oil until pink, set aside",
                "Cook garlic in butter, add wine and simmer",
                "Add lemon juice and red pepper flakes",
                "Toss pasta with sauce and shrimp",
                "Garnish with parsley and parmesan"
            )
        ),
        Recipe(
            id = "d3",
            name = "Vegetable Stir Fry with Tofu",
            mealType = MealType.DINNER,
            prepTime = "30 min",
            servings = 4,
            description = "Crispy tofu and colorful vegetables in a savory ginger sauce",
            nutrition = Nutrition(calories = 320, protein = 18, fat = 12, carbs = 35),
            ingredients = listOf(
                Ingredient("Extra-firm tofu, cubed", 400),
                Ingredient("Broccoli florets", 200),
                Ingredient("Bell pepper, sliced", 150),
                Ingredient("Snap peas", 120),
                Ingredient("Soy sauce", 45),
                Ingredient("Sesame oil", 30),
                Ingredient("Cornstarch", 15),
                Ingredient("Garlic cloves", 10),
                Ingredient("Fresh ginger", 15),
                Ingredient("Cooked rice", 400)
            ),
            instructions = listOf(
                "Press tofu and coat with cornstarch",
                "Fry tofu in sesame oil until crispy",
                "Stir fry vegetables until crisp-tender",
                "Add garlic, ginger, and soy sauce",
                "Combine tofu and vegetables",
                "Serve over steamed rice"
            )
        ),
        Recipe(
            id = "d4",
            name = "Beef Tacos",
            mealType = MealType.DINNER,
            prepTime = "25 min",
            servings = 4,
            description = "Seasoned ground beef in warm tortillas with all the fixings",
            nutrition = Nutrition(calories = 438, protein = 28, fat = 22, carbs = 32),
            ingredients = listOf(
                Ingredient("Ground beef", 450),
                Ingredient("Taco shells or tortillas", 160),
                Ingredient("Taco seasoning", 30),
                Ingredient("Shredded lettuce", 100),
                Ingredient("Diced tomatoes", 150),
                Ingredient("Shredded cheese", 120),
                Ingredient("Sour cream", 80),
                Ingredient("Avocado, sliced", 150),
                Ingredient("Fresh cilantro", 15),
                Ingredient("Hot sauce", 15)
            ),
            instructions = listOf(
                "Brown ground beef and drain fat",
                "Add taco seasoning with water, simmer",
                "Warm taco shells or tortillas",
                "Fill with seasoned beef",
                "Top with lettuce, tomatoes, cheese, and toppings"
            )
        ),
        Recipe(
            id = "d5",
            name = "Salmon with Mango Salsa",
            mealType = MealType.DINNER,
            prepTime = "25 min",
            servings = 2,
            description = "Pan-seared salmon topped with fresh tropical mango salsa",
            nutrition = Nutrition(calories = 422, protein = 38, fat = 22, carbs = 18),
            ingredients = listOf(
                Ingredient("Salmon fillets", 340),
                Ingredient("Ripe mango, diced", 200),
                Ingredient("Red onion, diced", 40),
                Ingredient("Jalapeño, minced", 15),
                Ingredient("Fresh cilantro", 15),
                Ingredient("Lime juice", 30),
                Ingredient("Olive oil", 30),
                Ingredient("Salt", 3),
                Ingredient("Black pepper", 1),
                Ingredient("Cumin", 2)
            ),
            instructions = listOf(
                "Mix mango, onion, jalapeño, cilantro, and lime juice",
                "Season salmon with salt, pepper, and cumin",
                "Sear salmon in olive oil, 4 minutes per side",
                "Top with fresh mango salsa",
                "Serve immediately"
            )
        ),
        Recipe(
            id = "d6",
            name = "Mushroom Risotto",
            mealType = MealType.DINNER,
            prepTime = "45 min",
            servings = 4,
            description = "Creamy arborio rice with sautéed mushrooms and parmesan",
            nutrition = Nutrition(calories = 426, protein = 14, fat = 18, carbs = 52),
            ingredients = listOf(
                Ingredient("Arborio rice", 300),
                Ingredient("Mixed mushrooms, sliced", 225),
                Ingredient("Chicken broth, warmed", 1400),
                Ingredient("White wine", 120),
                Ingredient("Shallot, minced", 40),
                Ingredient("Butter", 60),
                Ingredient("Parmesan, grated", 80),
                Ingredient("Olive oil", 30),
                Ingredient("Fresh thyme", 5),
                Ingredient("Salt", 5),
                Ingredient("Black pepper", 2)
            ),
            instructions = listOf(
                "Sauté mushrooms in olive oil, set aside",
                "Cook shallot in butter until soft",
                "Add rice, toast for 2 minutes",
                "Add wine, stir until absorbed",
                "Add broth one ladle at a time, stirring constantly",
                "Fold in mushrooms, parmesan, and thyme"
            )
        ),
        Recipe(
            id = "d7",
            name = "Savory Feta & Corn Muffins",
            mealType = MealType.DINNER,
            prepTime = "25 min",
            servings = 3,
            description = "Savory muffins with feta cheese and corn",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Corn flour", 50),
                Ingredient("Spelt flour", 30),
                Ingredient("Ground flaxseed", 10),
                Ingredient("Olive oil", 7),
                Ingredient("Yogurt", 100),
                Ingredient("Feta cheese", 50),
                Ingredient("1 tsp Baking powder", 0),
                Ingredient("Salt, sesame seeds", 0)
            ),
            instructions = listOf(
                "Beat the eggs. Add the flours and mix well",
                "Then add yogurt, oil, flaxseed, and baking powder",
                "Mix thoroughly and crumble in the feta cheese",
                "Pour into muffin molds, sprinkle with sesame seeds, bake for 15 mins at 200°C"
            )
        ),
        Recipe(
            id = "d8",
            name = "Tuna & Egg Salad Spread",
            mealType = MealType.DINNER,
            prepTime = "10 min",
            servings = 1,
            description = "Quick tuna and egg salad spread for bread",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("2 slices whole grain bread", 50),
                Ingredient("1 can tuna in water", 120),
                Ingredient("1 hard boiled egg", 0),
                Ingredient("Shredded cabbage", 0),
                Ingredient("Low fat Greek yogurt", 100),
                Ingredient("Light mayo", 10),
                Ingredient("Mustard", 10),
                Ingredient("Onion (optional)", 0)
            ),
            instructions = listOf(
                "Mix everything together and put the mixture on the bread slices"
            )
        ),
        Recipe(
            id = "d9",
            name = "Big Mac Tacos",
            mealType = MealType.DINNER,
            prepTime = "15 min",
            servings = 2,
            description = "Mini tortilla tacos with beef and cheese",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("4 mini tortillas", 0),
                Ingredient("Lean beef mince", 160),
                Ingredient("Cheddar cheese", 30),
                Ingredient("Onion, Salt, Pepper, Garlic powder, Paprika", 0),
                Ingredient("Sauce: light mayo, mustard, pickle juice, spices", 30)
            ),
            instructions = listOf(
                "Mix meat with chopped onion. Place on tortilla and fry medium temp for 5 mins",
                "Flip, add cheese, cover and fry",
                "Spread sauce and add veggies"
            )
        ),
        Recipe(
            id = "d10",
            name = "Chicken Liver Style Pâté",
            mealType = MealType.DINNER,
            prepTime = "15 min",
            servings = 1,
            description = "Healthy mock pâté made from chicken breast",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Chicken breast", 150),
                Ingredient("Full fat Greek yogurt", 100),
                Ingredient("4 pickles (~60g)", 60),
                Ingredient("1 tbsp pickle brine", 0),
                Ingredient("Mustard", 10),
                Ingredient("Spices: Salt, pepper, garlic powder, paprika", 0),
                Ingredient("3 slices whole grain bread", 0)
            ),
            instructions = listOf(
                "Cook chicken (boil/fry)",
                "Place in food processor with all ingredients and blend until smooth",
                "Spread on bread"
            )
        ),
        Recipe(
            id = "d11",
            name = "Standard Salmon & Quinoa",
            mealType = MealType.DINNER,
            prepTime = "20 min",
            servings = 1,
            description = "Simple salmon dinner with quinoa and salad",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Salmon", 200),
                Ingredient("Quinoa", 50),
                Ingredient("Olive oil", 0),
                Ingredient("Salad mix", 0)
            ),
            instructions = listOf(
                "Pan-sear salmon with oil",
                "Cook quinoa and toss with salad mix",
                "Serve salmon over quinoa"
            )
        ),
        Recipe(
            id = "d12",
            name = "Chickpea & Coconut Curry",
            mealType = MealType.DINNER,
            prepTime = "25 min",
            servings = 2,
            description = "Creamy chickpea curry with coconut milk and spinach",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Canned chickpeas", 200),
                Ingredient("Spinach", 120),
                Ingredient("Rice", 80),
                Ingredient("Coconut milk", 80),
                Ingredient("Curry paste", 20),
                Ingredient("Shredded cabbage", 0)
            ),
            instructions = listOf(
                "Cook rice",
                "Simmer chickpeas in coconut milk and curry paste",
                "At the end add spinach"
            )
        ),
        Recipe(
            id = "d13",
            name = "Sweet Potato & Lentil Curry",
            mealType = MealType.DINNER,
            prepTime = "30 min",
            servings = 2,
            description = "Warming curry with sweet potatoes and red lentils",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Red lentils", 150),
                Ingredient("Sweet potato", 200),
                Ingredient("Light coconut milk", 150),
                Ingredient("1 diced onion", 0),
                Ingredient("1 tbsp curry paste", 0),
                Ingredient("1 tsp turmeric", 0),
                Ingredient("Water", 150),
                Ingredient("Rice", 40)
            ),
            instructions = listOf(
                "Saute onion until softened",
                "Add spices, diced sweet potato, lentils and water and simmer for 20 minutes",
                "Stir in coconut milk and cook 5 more minutes",
                "Serve with rice"
            )
        ),
        Recipe(
            id = "d14",
            name = "Crispy Tempeh with Sriracha Sauce",
            mealType = MealType.DINNER,
            prepTime = "20 min",
            servings = 1,
            description = "Crispy air-fried tempeh with a spicy sriracha sauce",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Tempeh", 200),
                Ingredient("Quinoa", 60),
                Ingredient("Cheddar cheese", 30),
                Ingredient("Sauce: oil, maple syrup, soy sauce, sriracha", 0)
            ),
            instructions = listOf(
                "Air fry tempeh until crispy (10 mins at 180°C)",
                "Boil sauce ingredients in a pan",
                "Add tempeh and serve"
            )
        ),
        Recipe(
            id = "d15",
            name = "Sausage & Mushroom Pizza Bake",
            mealType = MealType.DINNER,
            prepTime = "25 min",
            servings = 2,
            description = "Pizza-style bake with mushrooms and sausages",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Flour", 90),
                Ingredient("Soy/Greek yogurt", 75),
                Ingredient("1 tsp Baking powder", 0),
                Ingredient("2 tbsp Tomato puree", 0),
                Ingredient("Gouda/Vegan cheese", 80),
                Ingredient("Mushrooms", 200),
                Ingredient("Vegan sausages", 0)
            ),
            instructions = listOf(
                "Mix flour, yogurt and baking powder to make a batter/dough. Form a circle",
                "Add tomato puree, cheese, mushrooms, sausages and veggies",
                "Bake 15 mins at 180°C"
            )
        ),
        Recipe(
            id = "d16",
            name = "Miso Soy Curls & Broccoli",
            mealType = MealType.DINNER,
            prepTime = "25 min",
            servings = 2,
            description = "Japanese-inspired soy curls with broccoli",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Soy Curls", 90),
                Ingredient("Broccoli", 100),
                Ingredient("Red Pepper, Onion, Garlic", 0),
                Ingredient("Sauce ingredients", 0)
            ),
            instructions = listOf(
                "Soak soy curls in boiling water 10 mins. Fry veggies",
                "Air fry soy curls at 200°C for 10 mins",
                "Add sauce to veggies, then add curls and mix"
            )
        )
    )
}
