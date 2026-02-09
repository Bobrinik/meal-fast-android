package com.mealfast.app.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mealfast.app.data.MealPlanState
import com.mealfast.app.data.Recipe
import com.mealfast.app.data.SavedMealPlan
import com.mealfast.app.ui.screens.*

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Recipes : Screen("recipes")
    object Summary : Screen("summary")
    object SavedPlans : Screen("saved_plans")
    object PlanDetail : Screen("plan_detail")
    object RecipeDetail : Screen("recipe_detail")
}

@Composable
fun NavGraph(
    navController: NavHostController = rememberNavController(),
    startDestination: String = Screen.Home.route
) {
    val mealPlanState = remember { MealPlanState() }
    var currentPlan by remember { mutableStateOf<SavedMealPlan?>(null) }
    var currentRecipe by remember { mutableStateOf<Recipe?>(null) }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                state = mealPlanState,
                onNavigateToRecipes = {
                    navController.navigate(Screen.Recipes.route)
                },
                onNavigateToSavedPlans = {
                    navController.navigate(Screen.SavedPlans.route)
                }
            )
        }

        composable(Screen.Recipes.route) {
            RecipesScreen(
                state = mealPlanState,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToSummary = {
                    navController.navigate(Screen.Summary.route)
                }
            )
        }

        composable(Screen.Summary.route) {
            SummaryScreen(
                state = mealPlanState,
                onNavigateBack = {
                    navController.popBackStack()
                },
                onStartOver = {
                    mealPlanState.resetSelection()
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                },
                onNavigateToSavedPlans = {
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                    navController.navigate(Screen.SavedPlans.route)
                }
            )
        }

        composable(Screen.SavedPlans.route) {
            SavedPlansScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onLoadPlan = { plan: SavedMealPlan ->
                    currentPlan = plan
                    navController.navigate(Screen.PlanDetail.route)
                }
            )
        }

        composable(Screen.PlanDetail.route) {
            currentPlan?.let { plan ->
                PlanDetailScreen(
                    plan = plan,
                    onNavigateBack = {
                        navController.popBackStack()
                    },
                    onRecipeClick = { recipe ->
                        currentRecipe = recipe
                        navController.navigate(Screen.RecipeDetail.route)
                    }
                )
            }
        }

        composable(Screen.RecipeDetail.route) {
            currentRecipe?.let { recipe ->
                RecipeDetailScreen(
                    recipe = recipe,
                    onNavigateBack = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}
