package com.example.mahsin_019_rest01.data.remote

import com.example.mahsin_019_rest01.data.model.ProductDto
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    // Escuelajs
    @GET("api/v1/products")
    suspend fun getProducts(): Response<List<ProductDto>>

    // If you want Platzi fake API instead, change baseUrl and endpoint accordingly.
}
