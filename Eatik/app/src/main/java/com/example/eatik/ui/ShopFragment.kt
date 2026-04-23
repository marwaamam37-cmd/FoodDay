package com.example.eatik.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.StringRes
import com.example.eatik.R
import com.example.eatik.adapter.tabAdapter
import com.example.eatik.databinding.FragmentShopBinding
import com.google.android.material.tabs.TabLayoutMediator
class ShopFragment : Fragment() {
    private lateinit var binding: FragmentShopBinding
    companion object{
        @StringRes
        private val TAB_TITLES = intArrayOf(
            R.string.available,
            R.string.not_available
        )
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentShopBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val tabAdapter =
            tabAdapter(requireActivity().supportFragmentManager, requireActivity().lifecycle)
        binding.viewPager.adapter = tabAdapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = resources.getString(TAB_TITLES[position])
        }.attach()
    }
}