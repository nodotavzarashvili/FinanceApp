package com.example.financeapp

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.google.android.material.card.MaterialCardView
import java.util.Locale

class ResultFragment : Fragment() {

    private val financeManager = FinanceManager()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_result, container, false)

        // Find new UI components
        val budgetBannerCard = view.findViewById<MaterialCardView>(R.id.nt_budget_banner_card)
        val tvBudgetStatus = view.findViewById<TextView>(R.id.nt_budget_status)

        val tvSalaryValue = view.findViewById<TextView>(R.id.nt_salary_value)
        val tvRentValue = view.findViewById<TextView>(R.id.nt_rent_value)
        val tvFoodValue = view.findViewById<TextView>(R.id.nt_food_value)
        val tvTotalOutflowValue = view.findViewById<TextView>(R.id.nt_total_outflow_value)

        val tvBalanceValue = view.findViewById<TextView>(R.id.nt_balance_value)
        val tvRateValue = view.findViewById<TextView>(R.id.nt_rate_value)
        val tvTotalSavingsValue = view.findViewById<TextView>(R.id.nt_total_savings_value)

        val tvYearOfBirth = view.findViewById<TextView>(R.id.nt_year_of_birth)
        val tvFullName = view.findViewById<TextView>(R.id.nt_full_name)

        // 1. Dynamic Identity (Programmatically set)
        tvYearOfBirth.text = "Year of Birth: 2005"
        tvFullName.text = "NODAR TAVZARASHVILI"

        // 2. Retrieve Data
        val financeModel = arguments?.getSerializable("FINANCE_DATA") as? FinanceModel

        financeModel?.let { model ->
            // 3. Logic Calculations
            val expenses = financeManager.calculateTotalExpenses(model)
            val balance = model.salary - expenses
            val savings = financeManager.calculateSavings(model)

            // Hardcoded from logic: 13 letters + 1st month = 14%
            tvRateValue.text = "14.0%"

            // 4. Set values with formatting (+/- signs)
            tvSalaryValue.text = String.format(Locale.US, "+$%.2f", model.salary)
            tvRentValue.text = String.format(Locale.US, "-$%.2f", model.rent)
            tvFoodValue.text = String.format(Locale.US, "-$%.2f", model.food)

            // formatting balance/savings (keeping positive value if positive)
            val outFlowSign = if (expenses > 0) "-" else "+"
            tvTotalOutflowValue.text = String.format(Locale.US, "%s$%.2f", outFlowSign, expenses)

            val balanceSign = if (balance >= 0) "+" else "-"
            tvBalanceValue.text = String.format(Locale.US, "%s$%.2f", balanceSign, if (balance >= 0) balance else -balance)

            val savingsSign = if (savings >= 0) "+" else "-"
            tvTotalSavingsValue.text = String.format(Locale.US, "%s$%.2f", savingsSign, if (savings >= 0) savings else -savings)

            // 5. Visual Validation (Colors and Text status based on budget health)
            if (financeManager.isDeficit(model)) {
                // Deficit condition (expenses > salary)
                tvBudgetStatus.text = "BUDGET HEALTH: OVER BUDGET"
                budgetBannerCard.setCardBackgroundColor(Color.parseColor("#D32F2F")) // nt_red

                // Set deficit values to Red
                tvTotalOutflowValue.setTextColor(Color.parseColor("#D32F2F"))
                tvBalanceValue.setTextColor(Color.parseColor("#D32F2F"))
                tvTotalSavingsValue.setTextColor(Color.parseColor("#D32F2F"))
            } else {
                // Within Budget condition
                tvBudgetStatus.text = "BUDGET HEALTH: ON TRACK"
                // Keep default Teal gradient set in XML, or programmatically set to Green if preferred

                // Set health values to Green
                tvTotalOutflowValue.setTextColor(Color.parseColor("#388E3C"))
                tvBalanceValue.setTextColor(Color.parseColor("#388E3C"))
                // Total Savings keeps accent teal
            }
        }

        return view
    }
}