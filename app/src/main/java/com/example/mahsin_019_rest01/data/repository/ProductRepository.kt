package com.example.mahsin_019_rest01.data.repository

import com.example.mahsin_019_rest01.data.model.ProductDto
import com.example.mahsin_019_rest01.data.remote.RetrofitClient

class ProductRepository {

    suspend fun fetchProducts(): Result<List<ProductDto>> {
        return try {
            val response = RetrofitClient.api.getProducts()
            if (response.isSuccessful) {
                Result.success(response.body().orEmpty())
            } else {
                Result.failure(Exception("API Error: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
