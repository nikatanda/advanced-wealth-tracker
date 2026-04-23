package com.example.myapplication_shualeduri.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import com.example.myapplication_shualeduri.R

class InputFragment : Fragment() {
    private lateinit var nnRiEtIncome: EditText
    private lateinit var nnRiEtExpenses: EditText

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_input, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        nnRiEtIncome = view.findViewById(R.id.nt_li_et_income)
        nnRiEtExpenses = view.findViewById(R.id.nt_li_et_expenses)
        val nnRiBtnCalculate = view.findViewById<Button>(R.id.nt_li_btn_calculate)

        nnRiBtnCalculate.setOnClickListener { validateAndSend() }
    }

    private fun validateAndSend() {
        val incomeText = nnRiEtIncome.text.toString().trim()
        val expensesText = nnRiEtExpenses.text.toString().trim()

        var valid = true
        if (incomeText.isEmpty()) {
            nnRiEtIncome.error = getString(R.string.nn_ri_error_income_required)
            valid = false
        }
        if (expensesText.isEmpty()) {
            nnRiEtExpenses.error = getString(R.string.nn_ri_error_expenses_required)
            valid = false
        }

        val income = incomeText.toDoubleOrNull()
        val expenses = expensesText.toDoubleOrNull()
        if (incomeText.isNotEmpty() && income == null) {
            nnRiEtIncome.error = getString(R.string.nn_ri_error_income_invalid)
            valid = false
        }
        if (expensesText.isNotEmpty() && expenses == null) {
            nnRiEtExpenses.error = getString(R.string.nn_ri_error_expenses_invalid)
            valid = false
        }

        if (!valid || income == null || expenses == null) return

        parentFragmentManager.setFragmentResult(
            REQUEST_KEY_FINANCIAL_DATA,
            Bundle().apply {
                putDouble(KEY_INCOME, income)
                putDouble(KEY_EXPENSES, expenses)
            }
        )
    }

    companion object {
        const val REQUEST_KEY_FINANCIAL_DATA = "request_key_financial_data"
        const val KEY_INCOME = "key_income"
        const val KEY_EXPENSES = "key_expenses"
    }
}
