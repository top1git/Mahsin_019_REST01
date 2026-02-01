package com.example.mahsin_019_rest01.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mahsin_019_rest01.data.model.ProductDto
import com.example.mahsin_019_rest01.data.repository.ProductRepository
import com.example.mahsin_019_rest01.domain.UiState
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val repository = ProductRepository()

    private val _uiState = MutableLiveData<UiState<List<ProductDto>>>()
    val uiState: LiveData<UiState<List<ProductDto>>> = _uiState

    fun loadProducts() {
        _uiState.value = UiState.Loading

        viewModelScope.launch {
            val result = repository.fetchProducts()
            _uiState.value = result.fold(
                onSuccess = { UiState.Success(it) },
                onFailure = { UiState.Error(it.message ?: "Unknown error") }
            )
        }
    }
}
