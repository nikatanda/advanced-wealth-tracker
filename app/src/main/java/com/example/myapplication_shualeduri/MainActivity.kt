package com.example.myapplication_shualeduri

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    private lateinit var nnRiTabLayout: TabLayout
    private lateinit var nnRiViewPager: ViewPager2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        nnRiTabLayout = findViewById(R.id.nt_li_tab_layout)
        nnRiViewPager = findViewById(R.id.nt_li_view_pager)

        nnRiViewPager.orientation = if (WealthManager.isSurnameStartsWithVowel()) {
            ViewPager2.ORIENTATION_HORIZONTAL
        } else {
            ViewPager2.ORIENTATION_VERTICAL
        }
        nnRiViewPager.adapter = WealthPagerAdapter(this)

        TabLayoutMediator(nnRiTabLayout, nnRiViewPager) { tab, position ->
            tab.text = when (position) {
                0 -> getString(R.string.nn_ri_tab_input)
                1 -> getString(R.string.nn_ri_tab_analytics)
                else -> getString(R.string.nn_ri_tab_profile)
            }
        }.attach()
    }
}