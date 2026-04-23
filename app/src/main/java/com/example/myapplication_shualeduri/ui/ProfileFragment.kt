package com.example.myapplication_shualeduri.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.example.myapplication_shualeduri.R
import com.example.myapplication_shualeduri.WealthManager

class ProfileFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.fragment_profile, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        view.findViewById<TextView>(R.id.nt_li_tv_name_value).text = WealthManager.USER_NAME
        view.findViewById<TextView>(R.id.nt_li_tv_surname_value).text = WealthManager.USER_SURNAME
        view.findViewById<TextView>(R.id.nt_li_tv_birth_day_value).text = WealthManager.BIRTH_DAY.toString()
        view.findViewById<TextView>(R.id.nt_li_tv_student_info_value).text =
            getString(R.string.nn_ri_student_info_value)
    }
}
