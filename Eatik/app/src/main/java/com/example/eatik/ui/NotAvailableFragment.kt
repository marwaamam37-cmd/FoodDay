package com.example.eatik.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.eatik.adapter.MenuAdapter
import com.example.eatik.data.Result
import com.example.eatik.databinding.FragmentNotAvailableBinding
import com.example.eatik.di.Injection

class NotAvailableFragment : Fragment() {
    private var _binding: FragmentNotAvailableBinding? = null
    private val binding get() = _binding!!
    private val menuViewModel: MenuViewModel by viewModels {
        MenuViewModel.Factory(Injection.provideRepository(requireContext()))
    }
    private lateinit var menuAdapter: MenuAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNotAvailableBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeViewModel()
    }
    private fun setupRecyclerView() {
        menuAdapter = MenuAdapter { id, position ->
        }
        binding.rvNotAvailable.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = menuAdapter
        }
    }
    private fun observeViewModel() {
        menuViewModel.getAllMenus().observe(viewLifecycleOwner) { result ->
            if (result != null) {
                when (result) {
                    is Result.Loading -> {
                        binding.progressBar.visibility = View.VISIBLE
                    }
                    is Result.Success -> {
                        binding.progressBar.visibility = View.GONE
                        val filteredList = result.data.filter {
                            it.status.equals("HABIS", ignoreCase = true)
                        }
                        menuAdapter.submitList(filteredList)
                    }
                    is Result.Error -> {
                        binding.progressBar.visibility = View.GONE
                        Toast.makeText(requireContext(), "Error: ${result.error}", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
