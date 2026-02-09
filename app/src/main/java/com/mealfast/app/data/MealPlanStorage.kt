package com.mealfast.app.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.util.UUID

data class SavedMealPlan(
    val id: String = UUID.randomUUID().toString(),
    val name: String,
    val createdAt: Long = System.currentTimeMillis(),
    val selectedMealTypes: List<MealType>,
    val recipes: Map<MealType, List<Recipe>>
)

object MealPlanStorage {
    private const val PREFS_NAME = "meal_plans"
    private const val KEY_SAVED_PLANS = "saved_plans"
    private const val KEY_CHECKED_INGREDIENTS = "checked_ingredients"
    private val gson = Gson()

    fun saveMealPlan(context: Context, plan: SavedMealPlan) {
        val plans = getSavedPlans(context).toMutableList()
        plans.add(0, plan) // Add to beginning (newest first)
        savePlans(context, plans)
    }

    fun getSavedPlans(context: Context): List<SavedMealPlan> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_SAVED_PLANS, null) ?: return emptyList()
        return try {
            val type = object : TypeToken<List<SavedMealPlan>>() {}.type
            gson.fromJson(json, type)
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun deleteMealPlan(context: Context, planId: String) {
        val plans = getSavedPlans(context).filter { it.id != planId }
        savePlans(context, plans)
    }

    private fun savePlans(context: Context, plans: List<SavedMealPlan>) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_SAVED_PLANS, gson.toJson(plans)).apply()
    }

    // Shopping list checked state - shared across all plans
    fun getCheckedIngredients(context: Context): Set<String> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return prefs.getStringSet(KEY_CHECKED_INGREDIENTS, emptySet()) ?: emptySet()
    }

    fun setIngredientChecked(context: Context, ingredient: String, checked: Boolean) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val current = getCheckedIngredients(context).toMutableSet()
        if (checked) {
            current.add(ingredient)
        } else {
            current.remove(ingredient)
        }
        prefs.edit().putStringSet(KEY_CHECKED_INGREDIENTS, current).apply()
    }

    fun resetAllCheckedIngredients(context: Context) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().remove(KEY_CHECKED_INGREDIENTS).apply()
    }
}
