package com.example.mahsin_019_rest01.data.model

import com.google.gson.annotations.SerializedName

data class ProductDto(

    @SerializedName("id")
    val id: Int,

    @SerializedName("title")
    val title: String,

    @SerializedName("price")
    val price: Double,

    @SerializedName("description")
    val description: String? = "No Description",

    @SerializedName("images")
    val images: List<String> = emptyList()

) {

    fun firstImageUrl(): String? {
        if (images.isEmpty()) return null

        return images.first()
            .trim()
            .removeSurrounding("\"")
    }
}
