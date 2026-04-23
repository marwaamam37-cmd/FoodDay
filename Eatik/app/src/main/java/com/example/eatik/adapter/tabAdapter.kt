package com.example.eatik.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.eatik.ui.AvailableFragment
import com.example.eatik.ui.NotAvailableFragment
class tabAdapter(fragmentManager: FragmentManager, lifecycle: Lifecycle) :
    FragmentStateAdapter(fragmentManager, lifecycle){
    override fun createFragment(position: Int): Fragment {
        return when (position){
            0 -> AvailableFragment()
            1 -> NotAvailableFragment()
            else -> throw IllegalArgumentException("Invalid position: $position")
        }
    }
    override fun getItemCount(): Int = 2
}