package com.example.uangku.data.network

import com.example.uangku.data.model.UangKu
import com.example.uangku.data.model.UangKuItem
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ApiService {
    @POST("transaction.json")
    suspend fun postTransaction(
        @Body transaction: UangKu
    ): Map<String, String>

    @GET("transaction.json")
    suspend fun getTransaction(): Map<String, UangKu>

    @DELETE("transaction/{id}.json")
    suspend fun deleteTransaction(
        @Path("id") id: String
    ): Response<UangKu>

    @PUT("transaction/{id}.json")
    suspend fun updateTransaction(
        @Path("id") id: String,
        @Body transaction: UangKu
    ): Response<UangKu>

}