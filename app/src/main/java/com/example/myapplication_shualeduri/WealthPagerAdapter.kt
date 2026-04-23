package com.example.myapplication_shualeduri

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.myapplication_shualeduri.ui.AnalyticsFragment
import com.example.myapplication_shualeduri.ui.InputFragment
import com.example.myapplication_shualeduri.ui.ProfileFragment

class WealthPagerAdapter(activity: AppCompatActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> InputFragment()
            1 -> AnalyticsFragment()
            else -> ProfileFragment()
        }
    }
}
