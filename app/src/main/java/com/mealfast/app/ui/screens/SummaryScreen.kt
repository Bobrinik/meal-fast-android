package com.mealfast.app.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.mealfast.app.data.*
import com.mealfast.app.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SummaryScreen(
    state: MealPlanState,
    onNavigateBack: () -> Unit,
    onStartOver: () -> Unit,
    onNavigateToSavedPlans: () -> Unit
) {
    val context = LocalContext.current
    val selectedRecipes = state.getAllSelectedRecipes()
    val ingredients = state.getAggregatedIngredients()

    var showSaveDialog by remember { mutableStateOf(false) }
    var planName by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Your Meal Plan") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Background)
            )
        },
        bottomBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 8.dp
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { showSaveDialog = true },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(containerColor = Coral),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Icon(Icons.Default.Save, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Save Meal Plan")
                    }

                    OutlinedButton(
                        onClick = onStartOver,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(16.dp)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Start Over")
                    }
                }
            }
        },
        containerColor = Background
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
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
                        StatItem("${selectedRecipes.size}", "Recipes")
                        StatItem("${ingredients.size}", "Ingredients")
                        StatItem("${state.selectedMealTypes.size}", "Meal Types")
                    }
                }
            }

            // Selected Recipes by Meal Type
            item {
                Text(
                    text = "Selected Recipes",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            MealType.entries.forEach { mealType ->
                val recipesForType = state.selectedRecipes[mealType] ?: emptyList()
                if (recipesForType.isNotEmpty()) {
                    item {
                        val info = mealTypeInfoMap[mealType]
                        Text(
                            text = "${info?.icon ?: ""} ${info?.label ?: mealType.name}",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextSecondary
                        )
                    }
                    items(recipesForType) { recipe ->
                        RecipeSummaryCard(recipe) {
                            state.removeRecipe(recipe.id, recipe.mealType)
                        }
                    }
                }
            }

            // Shopping List
            item {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Shopping List",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            items(ingredients.entries.toList()) { (name, grams) ->
                ShoppingListItem(name, grams)
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }

    // Save Dialog
    if (showSaveDialog) {
        AlertDialog(
            onDismissRequest = { showSaveDialog = false },
            title = { Text("Save Meal Plan") },
            text = {
                Column {
                    Text(
                        text = "Enter a name for this meal plan:",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(
                        value = planName,
                        onValueChange = { planName = it },
                        placeholder = { Text("e.g., Monday Meals") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (planName.isNotBlank()) {
                            val plan = SavedMealPlan(
                                name = planName.trim(),
                                selectedMealTypes = state.selectedMealTypes,
                                recipes = state.selectedRecipes
                            )
                            MealPlanStorage.saveMealPlan(context, plan)
                            showSaveDialog = false
                            planName = ""
                            state.resetSelection()
                            onNavigateToSavedPlans()
                        }
                    },
                    enabled = planName.isNotBlank()
                ) {
                    Text("Save", color = if (planName.isNotBlank()) Coral else TextMuted)
                }
            },
            dismissButton = {
                TextButton(onClick = { showSaveDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun StatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineLarge,
            color = Coral
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = TextSecondary
        )
    }
}

@Composable
private fun RecipeSummaryCard(recipe: Recipe, onRemove: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
                Text(
                    text = recipe.name,
                    style = MaterialTheme.typography.titleSmall
                )
                Text(
                    text = "${recipe.prepTime} • ${recipe.servings} servings",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
            IconButton(onClick = onRemove) {
                Icon(
                    Icons.Default.Close,
                    contentDescription = "Remove",
                    tint = TextMuted,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun ShoppingListItem(name: String, grams: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(Surface)
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Default.CheckBoxOutlineBlank,
                contentDescription = null,
                tint = TextMuted,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = name.replaceFirstChar { it.titlecase() },
                style = MaterialTheme.typography.bodyMedium
            )
        }
        if (grams > 0) {
            Text(
                text = "${grams}g",
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary
            )
        }
    }
}
