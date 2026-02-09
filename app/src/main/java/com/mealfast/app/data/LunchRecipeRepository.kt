package com.mealfast.app.data

object LunchRecipeRepository {

    fun getRecipes(): List<Recipe> = listOf(
        Recipe(
            id = "l1",
            name = "Mediterranean Quinoa Bowl",
            mealType = MealType.LUNCH,
            prepTime = "25 min",
            servings = 2,
            description = "Protein-packed quinoa with cucumber, tomatoes, olives, and feta",
            nutrition = Nutrition(calories = 450, protein = 18, fat = 22, carbs = 45),
            ingredients = listOf(
                Ingredient("Quinoa", 180),
                Ingredient("Cucumber, diced", 150),
                Ingredient("Cherry tomatoes, halved", 150),
                Ingredient("Kalamata olives", 60),
                Ingredient("Feta cheese, crumbled", 80),
                Ingredient("Red onion, sliced", 40),
                Ingredient("Olive oil", 45),
                Ingredient("Lemon juice", 30),
                Ingredient("Fresh parsley, chopped", 15),
                Ingredient("Salt", 3),
                Ingredient("Black pepper", 1)
            ),
            instructions = listOf(
                "Cook quinoa according to package directions and let cool",
                "Combine cucumber, tomatoes, olives, onion, and feta",
                "Whisk olive oil and lemon juice for dressing",
                "Toss quinoa with vegetables and dressing",
                "Garnish with parsley and serve"
            )
        ),
        Recipe(
            id = "l2",
            name = "Asian Chicken Lettuce Wraps",
            mealType = MealType.LUNCH,
            prepTime = "20 min",
            servings = 4,
            description = "Savory ground chicken with Asian flavors in crisp lettuce cups",
            nutrition = Nutrition(calories = 286, protein = 28, fat = 14, carbs = 12),
            ingredients = listOf(
                Ingredient("Ground chicken", 450),
                Ingredient("Butter lettuce head", 200),
                Ingredient("Soy sauce", 45),
                Ingredient("Sesame oil", 15),
                Ingredient("Garlic, minced", 10),
                Ingredient("Fresh ginger, grated", 10),
                Ingredient("Water chestnuts, diced", 80),
                Ingredient("Green onions, sliced", 30),
                Ingredient("Sriracha", 10)
            ),
            instructions = listOf(
                "Cook ground chicken in sesame oil until browned",
                "Add garlic and ginger, cook 1 minute",
                "Stir in soy sauce and water chestnuts",
                "Separate lettuce leaves and fill with chicken mixture",
                "Top with green onions and sriracha"
            )
        ),
        Recipe(
            id = "l3",
            name = "Caprese Sandwich",
            mealType = MealType.LUNCH,
            prepTime = "10 min",
            servings = 2,
            description = "Fresh mozzarella, tomatoes, and basil on crusty ciabatta",
            nutrition = Nutrition(calories = 480, protein = 22, fat = 28, carbs = 35),
            ingredients = listOf(
                Ingredient("Ciabatta rolls", 160),
                Ingredient("Fresh mozzarella, sliced", 225),
                Ingredient("Large tomatoes, sliced", 200),
                Ingredient("Fresh basil leaves", 15),
                Ingredient("Balsamic glaze", 30),
                Ingredient("Olive oil", 30),
                Ingredient("Salt", 2),
                Ingredient("Black pepper", 1)
            ),
            instructions = listOf(
                "Slice ciabatta rolls in half",
                "Drizzle cut sides with olive oil",
                "Layer mozzarella, tomatoes, and basil",
                "Drizzle with balsamic glaze",
                "Season with salt and pepper"
            )
        ),
        Recipe(
            id = "l4",
            name = "Black Bean Soup",
            mealType = MealType.LUNCH,
            prepTime = "30 min",
            servings = 4,
            description = "Hearty and spiced black bean soup with lime and cilantro",
            nutrition = Nutrition(calories = 296, protein = 14, fat = 8, carbs = 42),
            ingredients = listOf(
                Ingredient("Black beans, drained", 500),
                Ingredient("Onion, diced", 120),
                Ingredient("Garlic, minced", 15),
                Ingredient("Cumin", 5),
                Ingredient("Chili powder", 3),
                Ingredient("Vegetable broth", 960),
                Ingredient("Lime juice", 30),
                Ingredient("Fresh cilantro", 15),
                Ingredient("Sour cream", 60),
                Ingredient("Olive oil", 30)
            ),
            instructions = listOf(
                "Sauté onion in olive oil until soft",
                "Add garlic, cumin, and chili powder, cook 1 minute",
                "Add beans and broth, simmer 20 minutes",
                "Blend half the soup for creamier texture",
                "Stir in lime juice, top with cilantro and sour cream"
            )
        ),
        Recipe(
            id = "l5",
            name = "Tuna Nicoise Salad",
            mealType = MealType.LUNCH,
            prepTime = "25 min",
            servings = 2,
            description = "Classic French salad with tuna, eggs, olives, and green beans",
            nutrition = Nutrition(calories = 428, protein = 35, fat = 24, carbs = 18),
            ingredients = listOf(
                Ingredient("Tuna, drained", 280),
                Ingredient("Mixed greens", 150),
                Ingredient("Hard-boiled eggs, quartered", 100),
                Ingredient("Green beans, blanched", 120),
                Ingredient("Niçoise olives", 60),
                Ingredient("Cherry tomatoes", 120),
                Ingredient("Dijon mustard", 30),
                Ingredient("Red wine vinegar", 45),
                Ingredient("Olive oil", 60)
            ),
            instructions = listOf(
                "Arrange greens on plates",
                "Top with tuna, eggs, green beans, olives, and tomatoes",
                "Whisk mustard, vinegar, and olive oil for dressing",
                "Drizzle dressing over salad"
            )
        ),
        Recipe(
            id = "l6",
            name = "Creamy Chicken Pesto Pasta",
            mealType = MealType.LUNCH,
            prepTime = "20 min",
            servings = 2,
            description = "Quick creamy pesto pasta with chicken",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Chicken/turkey breast", 200),
                Ingredient("Pesto sauce", 30),
                Ingredient("Sour cream", 0),
                Ingredient("Pasta (uncooked)", 70)
            ),
            instructions = listOf(
                "Cook chicken until golden and cooked through",
                "Add pesto sauce and sour cream and cook until well combined",
                "Add cooked pasta and serve with fresh salad"
            )
        ),
        Recipe(
            id = "l7",
            name = "Chicken Fajita Pasta",
            mealType = MealType.LUNCH,
            prepTime = "20 min",
            servings = 2,
            description = "Spicy chicken fajita pasta with peppers and onions",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Chicken", 200),
                Ingredient("Pasta", 70),
                Ingredient("Fajita seasoning", 10),
                Ingredient("Philadelphia cream cheese", 50),
                Ingredient("Red & Green pepper, onion", 0),
                Ingredient("2 tbsp olive oil", 0)
            ),
            instructions = listOf(
                "Cook pasta",
                "Sauté chicken with seasoning",
                "Add onion/pepper",
                "Add cream cheese and pasta water",
                "Mix in cooked pasta"
            )
        ),
        Recipe(
            id = "l8",
            name = "Chicken Meatballs & Potatoes",
            mealType = MealType.LUNCH,
            prepTime = "30 min",
            servings = 2,
            description = "Baked chicken meatballs served with roasted potatoes",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Ground chicken", 300),
                Ingredient("Breadcrumbs", 30),
                Ingredient("Parmesan cheese", 20),
                Ingredient("Potato", 400),
                Ingredient("2 tbsp olive oil", 0),
                Ingredient("1 egg", 0)
            ),
            instructions = listOf(
                "Mix chicken, oil, garlic, oregano, onion powder, salt, pepper",
                "Add breadcrumbs, parmesan, egg. Form meatballs",
                "Bake at 200°C for 15-20 mins"
            )
        ),
        Recipe(
            id = "l9",
            name = "Sea Bass & Fries",
            mealType = MealType.LUNCH,
            prepTime = "25 min",
            servings = 2,
            description = "Baked sea bass with homemade fries and lemon garlic sauce",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Sea bass", 300),
                Ingredient("French fries (baked)", 300),
                Ingredient("Lemon garlic herb sauce ingredients", 30)
            ),
            instructions = listOf(
                "Season and bake fries",
                "Sauté sauce ingredients for 30-60 seconds and pour over fish"
            )
        ),
        Recipe(
            id = "l10",
            name = "Steak & Green Beans",
            mealType = MealType.LUNCH,
            prepTime = "20 min",
            servings = 1,
            description = "Simple steak dinner with pasta and roasted green beans",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Steak", 200),
                Ingredient("Pasta", 140),
                Ingredient("Green beans", 100),
                Ingredient("2 tbsp olive oil (steak)", 0),
                Ingredient("1 tbsp tamari soy sauce", 0)
            ),
            instructions = listOf(
                "Season steak and cook",
                "Roast green beans with oil and tamari until crisp"
            )
        ),
        Recipe(
            id = "l11",
            name = "Beef Burrito Bowl/Wrap",
            mealType = MealType.LUNCH,
            prepTime = "20 min",
            servings = 1,
            description = "Versatile beef burrito filling for wraps or bowls",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Lean beef mince", 150),
                Ingredient("1 tsp olive oil", 0),
                Ingredient("2 tbsp black beans", 0),
                Ingredient("2 tbsp corn", 0),
                Ingredient("1 tortilla", 60),
                Ingredient("Mozzarella", 20),
                Ingredient("Canned tomatoes", 150)
            ),
            instructions = listOf(
                "Sauté onion and garlic on a preheated pan until soft",
                "Add beef and cook for about 10 minutes (until color is changed)",
                "Add corn, beans, pepper and canned tomato",
                "Mix everything well and cook a bit more until well combined. At the end, add spices",
                "Fill the tortilla, add mozzarella and heat in a pan on both sides"
            )
        ),
        Recipe(
            id = "l12",
            name = "Standard Chicken & Rice Bowl",
            mealType = MealType.LUNCH,
            prepTime = "20 min",
            servings = 1,
            description = "Classic healthy chicken and rice meal prep",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Chicken breast", 200),
                Ingredient("Rice", 60),
                Ingredient("Zucchini", 150),
                Ingredient("Olive oil", 0),
                Ingredient("Seasonings", 0)
            ),
            instructions = listOf(
                "Cook chicken and rice separately",
                "Roast zucchini with olive oil",
                "Plate together with seasonings"
            )
        ),
        Recipe(
            id = "l13",
            name = "Creamy Mushroom & Spinach Pasta",
            mealType = MealType.LUNCH,
            prepTime = "20 min",
            servings = 2,
            description = "Vegetarian creamy pasta with mushrooms and spinach",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Pasta", 110),
                Ingredient("Mushrooms", 200),
                Ingredient("Cream cheese", 50),
                Ingredient("Parmesan", 20),
                Ingredient("Garlic", 0),
                Ingredient("1 tbsp olive oil", 0)
            ),
            instructions = listOf(
                "Cook pasta",
                "Saute mushrooms and garlic in oil",
                "Stir in cream cheese and cooked pasta. Top with parmesan"
            )
        ),
        Recipe(
            id = "l14",
            name = "Red Lentil Bolognese",
            mealType = MealType.LUNCH,
            prepTime = "30 min",
            servings = 2,
            description = "Hearty plant-based bolognese sauce with lentils",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Red lentils", 150),
                Ingredient("Tomato paste", 150),
                Ingredient("Walnuts", 30),
                Ingredient("Chickpea pasta", 60),
                Ingredient("Onion, Garlic, Thyme, Oregano", 0),
                Ingredient("Vegetable broth", 400)
            ),
            instructions = listOf(
                "Cook pasta. Soak lentils",
                "Cook chopped onions until softened. Add garlic and spices",
                "Stir in tomato paste and cook 2-3 mins",
                "Pour in broth. Add lentils and walnuts. Simmer 20 mins"
            )
        ),
        Recipe(
            id = "l15",
            name = "Halloumi & Quinoa Bowl",
            mealType = MealType.LUNCH,
            prepTime = "20 min",
            servings = 1,
            description = "Fresh quinoa bowl with grilled halloumi and roasted zucchini",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Halloumi grilled", 150),
                Ingredient("Quinoa", 100),
                Ingredient("1 roasted zucchini", 0),
                Ingredient("1 tbsp olive oil", 0),
                Ingredient("Lemon", 0),
                Ingredient("Low fat greek yogurt", 50),
                Ingredient("Fresh salad", 0)
            ),
            instructions = listOf(
                "Cook quinoa",
                "Grill halloumi and roast zucchini",
                "Combine all ingredients and serve with yogurt dressing"
            )
        ),
        Recipe(
            id = "l16",
            name = "Cashew & Tofu Creamy Pasta",
            mealType = MealType.LUNCH,
            prepTime = "25 min",
            servings = 2,
            description = "Creamy vegan pasta sauce made from cashews and tofu",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Cashews", 50),
                Ingredient("Mushrooms", 200),
                Ingredient("Tofu", 200),
                Ingredient("Almond milk", 200),
                Ingredient("Chickpea pasta", 80),
                Ingredient("2 tsp nutritional yeast", 0),
                Ingredient("Garlic, Spinach", 0)
            ),
            instructions = listOf(
                "Soak cashews. Blend cashews, tofu, milk and nutritional yeast until smooth",
                "Saute garlic and mushrooms for 10 mins",
                "Add sauce and cook 5 mins. Add spinach",
                "Mix with pasta"
            )
        ),
        Recipe(
            id = "l17",
            name = "Vegan Mince Lasagna Skillet",
            mealType = MealType.LUNCH,
            prepTime = "25 min",
            servings = 2,
            description = "One-pan deconstructed lasagna with vegan mince",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Vegan mince", 150),
                Ingredient("Lasagne sheets", 85),
                Ingredient("2 tbsp tomato puree", 0),
                Ingredient("2 tbsp pumpkin puree", 0),
                Ingredient("1 tbsp vegan cream cheese", 0),
                Ingredient("Vegetable broth", 250),
                Ingredient("Onion, garlic, olive oil", 0)
            ),
            instructions = listOf(
                "Saute garlic and onion. Add mince, broth, purees, cream cheese and spices",
                "Mix and cook. Break lasagne sheets and add on top",
                "Cover and cook until sheets are done"
            )
        ),
        Recipe(
            id = "l18",
            name = "Tofu & Bean Skillet",
            mealType = MealType.LUNCH,
            prepTime = "20 min",
            servings = 2,
            description = "Protein-packed skillet with tofu, beans, and quinoa",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Tofu", 200),
                Ingredient("Canned beans", 300),
                Ingredient("Quinoa", 70),
                Ingredient("Onion, Garlic", 0),
                Ingredient("Spices: Paprika, Thyme", 0)
            ),
            instructions = listOf(
                "Fry tofu 5 mins. Add onion and garlic, cook 8 mins",
                "Add spices and splash of water",
                "Add beans and cook 5 mins"
            )
        ),
        Recipe(
            id = "l19",
            name = "Vegan Mince & Potato Fries",
            mealType = MealType.LUNCH,
            prepTime = "30 min",
            servings = 2,
            description = "Comfort food bowl with fries and savory mince",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Vegan mince", 150),
                Ingredient("Potatoes", 150),
                Ingredient("Tomato paste", 0),
                Ingredient("Vegetable stock", 100),
                Ingredient("Vegan cheese", 0),
                Ingredient("Pepper, Onion, Garlic", 0)
            ),
            instructions = listOf(
                "Bake potatoes as french fries",
                "Pan fry garlic, onion, pepper. Add mince",
                "Add tomato paste and stock, cook until done. Top with cheese"
            )
        ),
        Recipe(
            id = "l20",
            name = "Cheesy Chicken Bacon & Potato Bowl",
            mealType = MealType.LUNCH,
            prepTime = "40 min",
            servings = 4,
            description = "Cheesy chicken and potato bowl with bacon and honey",
            nutrition = Nutrition(calories = 570, protein = 44, fat = 21, carbs = 34),
            ingredients = listOf(
                Ingredient("Chicken thighs", 900),
                Ingredient("Baby potatoes", 680),
                Ingredient("Honey", 85),
                Ingredient("Nonfat milk", 120),
                Ingredient("Bacon bits", 28),
                Ingredient("Light cream cheese", 60),
                Ingredient("Parmesan cheese", 42),
                Ingredient("Low-fat mozzarella cheese", 57),
                Ingredient("Spices: salt, pepper, paprika, onion powder, garlic powder", 0)
            ),
            instructions = listOf(
                "Marinate chicken thighs with honey and seasonings. Refrigerate for at least 30 minutes",
                "Cook marinated chicken thighs on a pan until fully cooked, then dice",
                "Dice baby potatoes and season with salt, pepper, paprika, and garlic powder",
                "Air fry potatoes at 400°F (205°C) for 20 minutes until crispy and golden",
                "In a mixing bowl, combine diced chicken, cooked potatoes, and bacon bits",
                "Divide into 4 containers",
                "In a pan, mix milk, light cream cheese, parmesan cheese, and mozzarella over low heat until melted and smooth. Store the sauce separately"
            )
        ),
        Recipe(
            id = "l21",
            name = "Chili Lime Chicken & Corn Rice Bowls",
            mealType = MealType.LUNCH,
            prepTime = "35 min",
            servings = 4,
            description = "High protein chicken and rice bowls with corn and lime",
            nutrition = Nutrition(calories = 570, protein = 66, fat = 12, carbs = 47),
            ingredients = listOf(
                Ingredient("Chicken breasts (boneless, skinless)", 680),
                Ingredient("Olive oil", 14),
                Ingredient("Chili powder", 3),
                Ingredient("Garlic powder", 3),
                Ingredient("Lime juice", 30),
                Ingredient("Rice (uncooked)", 130),
                Ingredient("Canned sweet corn", 165),
                Ingredient("Cilantro leaves", 4),
                Ingredient("Salt, Pepper", 0)
            ),
            instructions = listOf(
                "Season the chicken breasts with chili powder, garlic powder, salt, and pepper in a resealable bag. Let the bag sit for 15 minutes to marinade",
                "Cook the rice according to package instructions",
                "Heat olive oil in a pan over medium heat",
                "Cook the chicken in the pan for about 6-7 minutes per side until fully cooked",
                "Remove the chicken from the pan and let it rest for a few minutes before slicing",
                "In 4 containers, combine the cooked rice, corn, and chicken. Sprinkle with lime juice and stir"
            )
        ),
        Recipe(
            id = "l22",
            name = "Chicken Burrito & Rice",
            mealType = MealType.LUNCH,
            prepTime = "20 min",
            servings = 1,
            description = "Chicken burrito with rice, beans, and fresh salad",
            nutrition = Nutrition(),
            ingredients = listOf(
                Ingredient("Chicken", 200),
                Ingredient("Rice", 40),
                Ingredient("Corn", 20),
                Ingredient("Black beans", 30),
                Ingredient("Light cream cheese/sour cream", 80),
                Ingredient("Mozzarella", 30),
                Ingredient("2 tortilla", 120),
                Ingredient("Fresh Salad (Tomato, Cucumber, Lettuce, Wild Rocket...)", 0)
            ),
            instructions = listOf(
                "Cook chicken and rice",
                "Mix chicken, corn, beans, and cream cheese/sour cream",
                "Fill tortillas with the mixture and mozzarella",
                "Serve with fresh salad on the side or inside"
            )
        )
    )
}
