package com.example.app1.API

import com.google.gson.annotations.SerializedName
import okhttp3.MultipartBody
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query

data class SearchResult(
    val status: String,
    val id: Int?,
    val text: String?,
    val score: Float
)
interface ApiService {
    @Multipart
    @POST("tim-kiem")
    fun searchImage(
        @Part file: MultipartBody.Part
    ): Call<SearchResult>

    @GET("tim-kiem-ten")
    fun searchByName(
        @Query("query") name: String
    ): Call<NameSearchReponse>

    @GET("tim-kiem-dac-diem")
    fun searchByFeature(
        @Query("query") query: String
    ): Call<NameSearchReponse>
}

data class CharacterItem(
    val id: Int?,
    @SerializedName("text")
    val text: String?,
    val status: String?,
    val score: Float?,
    val image_base64: String?
)

data class NameSearchReponse(
    val data: List<CharacterItem>,
    val count: Int
)