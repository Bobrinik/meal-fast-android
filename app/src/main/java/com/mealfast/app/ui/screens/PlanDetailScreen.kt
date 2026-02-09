package com.mealfast.app.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.mealfast.app.data.*
import com.mealfast.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlanDetailScreen(
    plan: SavedMealPlan,
    onNavigateBack: () -> Unit,
    onRecipeClick: (Recipe) -> Unit
) {
    val context = LocalContext.current
    val allRecipes = plan.recipes.values.flatten()
    val ingredients = aggregateIngredients(allRecipes)
    var checkedItems by remember { mutableStateOf(MealPlanStorage.getCheckedIngredients(context)) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(plan.name) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Background)
            )
        },
        containerColor = Background
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            // Summary Stats
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceAround
                    ) {
                        StatItem("${allRecipes.size}", "Recipes")
                        StatItem("${ingredients.size}", "Ingredients")
                        StatItem("${plan.selectedMealTypes.size}", "Meals")
                    }
                }
            }

            // Nutrition Totals
            item {
                val totalCalories = allRecipes.sumOf { it.nutrition.calories }
                val totalProtein = allRecipes.sumOf { it.nutrition.protein }
                val totalFat = allRecipes.sumOf { it.nutrition.fat }
                val totalCarbs = allRecipes.sumOf { it.nutrition.carbs }

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "Total Nutrition",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceAround
                        ) {
                            NutritionItem("$totalCalories", "Calories")
                            NutritionItem("${totalProtein}g", "Protein")
                            NutritionItem("${totalFat}g", "Fat")
                            NutritionItem("${totalCarbs}g", "Carbs")
                        }
                    }
                }
            }

            // Recipes by Meal Type
            item {
                Text(
                    text = "Recipes",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                Text(
                    text = "Tap a recipe to see details",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
            }

            plan.selectedMealTypes.forEach { mealType ->
                val recipesForType = plan.recipes[mealType] ?: emptyList()
                if (recipesForType.isNotEmpty()) {
                    item {
                        val info = mealTypeInfoMap[mealType]
                        Text(
                            text = "${info?.icon ?: ""} ${info?.label ?: mealType.name}",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextSecondary,
                            modifier = Modifier.padding(top = 8.dp)
                        )
                    }
                    items(recipesForType) { recipe ->
                        RecipeCard(
                            recipe = recipe,
                            onClick = { onRecipeClick(recipe) }
                        )
                    }
                }
            }

            // Shopping List
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Shopping List",
                        style = MaterialTheme.typography.headlineMedium
                    )
                    TextButton(
                        onClick = {
                            MealPlanStorage.resetAllCheckedIngredients(context)
                            checkedItems = emptySet()
                        }
                    ) {
                        Icon(
                            Icons.Default.Refresh,
                            contentDescription = "Reset",
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Reset", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }

            items(ingredients.entries.toList()) { (name, grams) ->
                ShoppingItem(
                    name = name,
                    grams = grams,
                    isChecked = checkedItems.contains(name),
                    onToggle = {
                        val newChecked = !checkedItems.contains(name)
                        MealPlanStorage.setIngredientChecked(context, name, newChecked)
                        checkedItems = if (newChecked) {
                            checkedItems + name
                        } else {
                            checkedItems - name
                        }
                    }
                )
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun StatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.headlineLarge, color = Coral)
        Text(label, style = MaterialTheme.typography.labelMedium, color = TextSecondary)
    }
}

@Composable
private fun NutritionItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleMedium, color = Coral)
        Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
    }
}

@Composable
private fun RecipeCard(recipe: Recipe, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(recipe.name, style = MaterialTheme.typography.titleSmall)
                Text(
                    "${recipe.prepTime} • ${recipe.servings} servings",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
            Icon(
                Icons.Default.ChevronRight,
                contentDescription = "View details",
                tint = TextMuted
            )
        }
    }
}

@Composable
private fun ShoppingItem(
    name: String,
    grams: Int,
    isChecked: Boolean,
    onToggle: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggle),
        colors = CardDefaults.cardColors(containerColor = Surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    if (isChecked) Icons.Default.CheckBox else Icons.Default.CheckBoxOutlineBlank,
                    contentDescription = null,
                    tint = if (isChecked) Coral else TextMuted,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    name.replaceFirstChar { it.titlecase() },
                    style = MaterialTheme.typography.bodyMedium.copy(
                        textDecoration = if (isChecked) androidx.compose.ui.text.style.TextDecoration.LineThrough else null
                    ),
                    color = if (isChecked) TextMuted else TextPrimary
                )
            }
            if (grams > 0) {
                Text(
                    "${grams}g",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (isChecked) TextMuted else TextSecondary
                )
            }
        }
    }
}

private fun aggregateIngredients(recipes: List<Recipe>): Map<String, Int> {
    val ingredients = mutableMapOf<String, Int>()
    recipes.forEach { recipe ->
        recipe.ingredients.forEach { ingredient ->
            val key = ingredient.name.lowercase().trim()
            ingredients[key] = (ingredients[key] ?: 0) + ingredient.grams
        }
    }
    return ingredients.toSortedMap()
}
