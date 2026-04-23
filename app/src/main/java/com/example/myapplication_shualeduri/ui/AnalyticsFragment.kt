package com.example.myapplication_shualeduri.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.myapplication_shualeduri.R
import com.example.myapplication_shualeduri.WealthManager
import java.util.Locale

class AnalyticsFragment : Fragment() {
    private val wealthManager = WealthManager()
    private lateinit var nnRiTvIncomeValue: TextView
    private lateinit var nnRiTvExpensesValue: TextView
    private lateinit var nnRiTvKValue: TextView
    private lateinit var nnRiTvSavingsValue: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        parentFragmentManager.setFragmentResultListener(
            InputFragment.REQUEST_KEY_FINANCIAL_DATA,
            this
        ) { _, bundle ->
            update(
                bundle.getDouble(InputFragment.KEY_INCOME, 0.0),
                bundle.getDouble(InputFragment.KEY_EXPENSES, 0.0)
            )
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_analytics, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        nnRiTvIncomeValue = view.findViewById(R.id.nt_li_tv_income_value)
        nnRiTvExpensesValue = view.findViewById(R.id.nt_li_tv_expenses_value)
        nnRiTvKValue = view.findViewById(R.id.nt_li_tv_k_value)
        nnRiTvSavingsValue = view.findViewById(R.id.nt_li_tv_savings_value)
    }

    private fun update(income: Double, expenses: Double) {
        if (!this::nnRiTvIncomeValue.isInitialized) return
        val k = wealthManager.calculateK()
        val finalSavings = wealthManager.calculateFinalSavings(income, expenses)
        nnRiTvIncomeValue.text = format(income)
        nnRiTvExpensesValue.text = format(expenses)
        nnRiTvKValue.text = format(k)
        nnRiTvSavingsValue.text = format(finalSavings)
    }

    private fun format(value: Double): String = String.format(Locale.US, "%.2f", value)
}
