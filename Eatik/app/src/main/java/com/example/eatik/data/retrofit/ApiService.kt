package com.example.eatik.data.retrofit

import com.example.eatik.data.response.PostResponse
import com.example.eatik.data.response.ResponseFoodItem
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path
interface ApiService {
    @Headers("Cache-Control: no-cache")
    @GET("menu")
    fun getAllFood(): Call<List<ResponseFoodItem>>
    @Multipart
    @POST("menu")
    fun addFood(
        @Part("nama") nama: RequestBody,
        @Part("harga") harga: RequestBody,
        @Part("deskripsi") deskripsi: RequestBody,
        @Part("kategori") kategori: RequestBody,
        @Part("status") status: RequestBody,
        @Part foto: MultipartBody.Part
    ): Call<PostResponse>
    @DELETE("menu/{id}")
    fun deleteFood(@Path("id") id: Int): Call<Void>
}