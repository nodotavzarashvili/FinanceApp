package com.example.financeapp


import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment

class InputFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_input, container, false)

        val editSalary = view.findViewById<EditText>(R.id.nt_edit_salary)
        val editRent = view.findViewById<EditText>(R.id.nt_edit_rent)
        val editFood = view.findViewById<EditText>(R.id.nt_edit_food)
        val btnCalculate = view.findViewById<Button>(R.id.nt_btn_calculate)

        btnCalculate.setOnClickListener {
            val salaryText = editSalary.text.toString()
            val rentText = editRent.text.toString()
            val foodText = editFood.text.toString()

            if (salaryText.isNotEmpty() && rentText.isNotEmpty() && foodText.isNotEmpty()) {
                val model = FinanceModel(
                    salary = salaryText.toDouble(),
                    rent = rentText.toDouble(),
                    food = foodText.toDouble()
                )

                // Pass data using Arguments (Bundle)
                val resultFragment = ResultFragment().apply {
                    arguments = Bundle().apply {
                        putSerializable("FINANCE_DATA", model)
                    }
                }

                parentFragmentManager.beginTransaction()
                    .replace(R.id.nt_fragment_container, resultFragment)
                    .addToBackStack(null) // Allows pressing 'Back' to return to input
                    .commit()
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
        return view
    }
}