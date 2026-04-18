package com.example.financeapp

class FinanceManager {
    // Unique Formula: Tavzarashvili (13 letters) + January (1st month) = 14%
    private val savingsPercent: Double = 14.0

    fun calculateTotalExpenses(model: FinanceModel): Double {
        return model.rent + model.food
    }

    fun calculateSavings(model: FinanceModel): Double {
        val expenses = calculateTotalExpenses(model)
        val remaining = model.salary - expenses
        return remaining * (savingsPercent / 100.0)
    }

    fun isDeficit(model: FinanceModel): Boolean {
        return calculateTotalExpenses(model) > model.salary
    }
}