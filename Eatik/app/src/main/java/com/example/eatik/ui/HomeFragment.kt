package com.example.eatik.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.eatik.R
import com.example.eatik.adapter.MenuAdapter
import com.example.eatik.adapter.PromosiAdapter
import com.example.eatik.data.Result
import com.example.eatik.database.NoteFood
import com.example.eatik.databinding.FragmentHomeBinding
import com.example.eatik.di.Injection
import com.example.eatik.model.Promosi
import okhttp3.MediaType.Companion.toMediaTypeOrNull

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val menuViewModel: MenuViewModel by viewModels {
        MenuViewModel.Factory(Injection.provideRepository(requireContext()))
    }
    private lateinit var menuAdapter: MenuAdapter
    private var getFile: java.io.File? = null
    private var ivPreview: ImageView? = null
    private val launcherIntentGallery = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == AppCompatActivity.RESULT_OK) {
            val selectedImg = result.data?.data as Uri
            selectedImg.let { uri ->
                val myFile = com.example.eatik.utils.uriToFile(uri, requireContext())
                getFile = myFile
                ivPreview?.setImageURI(uri)
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        menuViewModel.isDeleteSuccess.observe(viewLifecycleOwner) { event ->
            event.getContentIfNotHandled()?.let { message ->
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
            }
        }
        menuViewModel.toastText.observe(viewLifecycleOwner) { event ->
            event.getContentIfNotHandled()?.let { message ->
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
            }
        }
        menuViewModel.isLoading.observe(viewLifecycleOwner) {
            showLoading(it)
        }

        menuViewModel.getAllMenus().observe(viewLifecycleOwner) { result ->
            when (result) {
                is Result.Loading -> {
                    if (menuAdapter.itemCount == 0) showLoading(true)
                }
                is Result.Success -> {
                    showLoading(false)
                    menuAdapter.submitList(result.data)
                }
                is Result.Error -> {
                    showLoading(false)
                    Toast.makeText(requireContext(), "Offline Mode: Showing cached data", Toast.LENGTH_SHORT).show()
                }
            }
        }
        menuViewModel.isDeleteSuccess.observe(viewLifecycleOwner) { event ->
            event.getContentIfNotHandled()?.let { message ->
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
            }
        }
        binding.btnAddShop.setOnClickListener {
            showAddMenuDialog()
        }
        setupPromosi()
    }
    private fun setupRecyclerView() {
        menuAdapter = MenuAdapter { id, position ->
            showDeleteConfirmationDialog(id)
        }
        binding.rvMenu.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = menuAdapter
            setHasFixedSize(true)
        }
    }
    private fun showAddMenuDialog() {
        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.add_shopping, null)
        val dialog = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .create()

        val tvName = dialogView.findViewById<EditText>(R.id.tv_food_name)
        val tvPrice = dialogView.findViewById<EditText>(R.id.tv_price)
        val tvDesc = dialogView.findViewById<EditText>(R.id.tv_description)
        val tvCat = dialogView.findViewById<EditText>(R.id.tv_category)
        val tvStat = dialogView.findViewById<EditText>(R.id.tv_status)

        val btnSelectImage = dialogView.findViewById<Button>(R.id.btn_select_image)
        ivPreview = dialogView.findViewById<ImageView>(R.id.iv_food_preview)
        val btnAdd = dialogView.findViewById<Button>(R.id.btn_add)

        btnSelectImage.setOnClickListener {
            val intent = Intent()
            intent.action = Intent.ACTION_GET_CONTENT
            intent.type = "image/*"
            val chooser = Intent.createChooser(intent, "Choose a Picture")
            launcherIntentGallery.launch(chooser)
        }

        btnAdd.setOnClickListener {
            val nama = tvName.text.toString().trim()
            val harga = tvPrice.text.toString().trim()
            val deskripsi = tvDesc.text.toString().trim()
            val kategori = tvCat.text.toString().trim()
            val status = tvStat.text.toString().trim()

            if (nama.isEmpty() || harga.isEmpty() || getFile == null) {
                Toast.makeText(requireContext(), "Complete the Data and select the Image!", Toast.LENGTH_SHORT).show()
            } else {
                val rbNama = okhttp3.RequestBody.create("text/plain".toMediaTypeOrNull(), nama)
                val rbHarga = okhttp3.RequestBody.create("text/plain".toMediaTypeOrNull(), harga)
                val rbDesc = okhttp3.RequestBody.create("text/plain".toMediaTypeOrNull(), deskripsi)
                val rbCat = okhttp3.RequestBody.create("text/plain".toMediaTypeOrNull(), kategori)
                val rbStat = okhttp3.RequestBody.create("text/plain".toMediaTypeOrNull(), status)

                val requestImageFile = okhttp3.RequestBody.create("image/jpeg".toMediaTypeOrNull(), getFile!!)
                val imagePart = okhttp3.MultipartBody.Part.createFormData(
                    "foto",
                    getFile!!.name,
                    requestImageFile
                )
                menuViewModel.addDataMenu(rbNama, rbHarga, rbDesc, rbCat, rbStat, imagePart)
                getFile = null
                dialog.dismiss()
            }
        }
        dialog.show()
    }
    private fun showDeleteConfirmationDialog(id: Int) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Item")
            .setMessage("Are you sure you want to delete this item?")
            .setPositiveButton("Yes") { _, _ ->
                menuViewModel.deleteMenu(id)
            }
            .setNegativeButton("No", null)
            .show()
    }
    private fun setupPromosi() {
        val listPromosi = listOf(
            Promosi("https://i.pinimg.com/736x/51/02/41/51024180443234ffe62b0d9ab7dc0087.jpg"),
            Promosi("https://i.pinimg.com/736x/31/3b/0d/313b0dc5455e06e91cc76c3cc4e5b036.jpg"),
            Promosi("https://i.pinimg.com/736x/38/bb/96/38bb963a9c08bc4b4894b98b9d5ff32c.jpg"),
            Promosi("https://i.pinimg.com/736x/b6/95/c3/b695c35d2feeba11ec91c563c9d353c4.jpg"),
            Promosi("https://i.pinimg.com/736x/d4/80/66/d48066479d7d7fac569cf0c7869a9a30.jpg"),
            Promosi("https://i.pinimg.com/736x/bb/75/70/bb7570da6f43be495d4c7c0c23975700.jpg"),
            Promosi("https://i.pinimg.com/736x/7c/02/79/7c02792d0b235e9b685a73e4ed0ac161.jpg"),
            Promosi("https://i.pinimg.com/1200x/48/7f/2d/487f2d664ab0a17471c0229f39cee0b9.jpg"),
            Promosi("https://i.pinimg.com/736x/e1/a5/cb/e1a5cbf1e1f9c734d836b701e2538f75.jpg"),
            Promosi("https://i.pinimg.com/736x/b8/5b/7b/b85b7b7c9eac4e7894c1dfaef3af8368.jpg"),
            Promosi("https://i.pinimg.com/1200x/0b/21/c9/0b21c91d6038a7756567eb28f9a5a761.jpg"),
            Promosi("https://i.pinimg.com/736x/12/6a/39/126a393913130576b5059e8217ca88e6.jpg"),
            Promosi("https://i.pinimg.com/736x/d2/49/9d/d2499d98f27ec34411102f07aac09cb1.jpg"),
            Promosi("https://i.pinimg.com/736x/cc/20/bf/cc20bff2d5a1e66faf5007a60ee727ba.jpg"),
            Promosi("https://i.pinimg.com/736x/c7/e6/5b/c7e65b2666fa0d2d7782ad4988d3b4c5.jpg")
        )
        binding.rvPromosi.adapter = PromosiAdapter(listPromosi)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
    private fun showLoading(isLoading: Boolean) {
        binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
    }
}
