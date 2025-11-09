package com.eam.retrofittaller.data.network

import com.eam.retrofittaller.data.model.Cat
import retrofit2.http.GET

interface CatApi {
    @GET("images/search")
    suspend fun getRandomCat(): List<Cat>
}