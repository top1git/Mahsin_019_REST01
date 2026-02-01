package com.example.mahsin_019_rest01.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mahsin_019_rest01.data.model.ProductDto

class AdminViewModel : ViewModel() {

    private val _adminProducts = MutableLiveData<List<ProductDto>>(emptyList())
    val adminProducts: LiveData<List<ProductDto>> = _adminProducts

    private var nextId = 10000

    fun addLocalProduct(title: String, price: Double, description: String, imageUrl: String) {
        val current = _adminProducts.value.orEmpty().toMutableList()

        val newItem = ProductDto(
            id = nextId++,
            title = title,
            price = price,
            description = description,
            images = if (imageUrl.isBlank()) emptyList() else listOf(imageUrl)
        )

        current.add(0, newItem)
        _adminProducts.value = current
    }

    fun clearAll() {
        _adminProducts.value = emptyList()
        nextId = 10000
    }
}
