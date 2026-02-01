package com.example.mahsin_019_rest01.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mahsin_019_rest01.databinding.ActivityAdminBinding
import com.example.mahsin_019_rest01.ui.adapter.ProductAdapter
import com.example.mahsin_019_rest01.viewmodel.AdminViewModel

class AdminActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminBinding
    private lateinit var viewModel: AdminViewModel
    private val adapter = ProductAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAdminBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[AdminViewModel::class.java]

        setupRecycler()
        setupClicks()
        observeData()
    }

    private fun setupRecycler() {
        binding.recyclerAdmin.layoutManager = LinearLayoutManager(this)
        binding.recyclerAdmin.adapter = adapter
    }

    private fun setupClicks() {
        binding.btnAdd.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val priceText = binding.etPrice.text.toString().trim()
            val desc = binding.etDesc.text.toString().trim()
            val img = binding.etImage.text.toString().trim()

            if (title.isEmpty()) {
                Toast.makeText(this, "Title is required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val price = priceText.toDoubleOrNull()
            if (price == null) {
                Toast.makeText(this, "Enter valid price", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            viewModel.addLocalProduct(title, price, desc, img)

            binding.etTitle.setText("")
            binding.etPrice.setText("")
            binding.etDesc.setText("")
            binding.etImage.setText("")

            Toast.makeText(this, "Local product added", Toast.LENGTH_SHORT).show()
        }

        binding.btnClear.setOnClickListener {
            viewModel.clearAll()
            Toast.makeText(this, "Cleared all", Toast.LENGTH_SHORT).show()
        }
    }

    private fun observeData() {
        viewModel.adminProducts.observe(this) { list ->
            adapter.submitList(list)
            binding.tvCount.text = "Admin Products: ${list.size}"
        }
    }
}
