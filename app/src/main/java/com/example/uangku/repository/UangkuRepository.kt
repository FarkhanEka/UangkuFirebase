package com.example.uangku.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.uangku.data.model.UangKu
import com.example.uangku.data.model.UangKuItem
import com.example.uangku.data.network.ApiService
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import retrofit2.Response
import javax.inject.Inject

class UangkuRepository @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun postTransaction(transaction: UangKu): Result<String> {
        return try {
            val response = apiService.postTransaction(transaction)
            Result.success(response["name"] ?: "no_key")
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTransaction(): List<UangKuItem> {
        return try {
            val result = apiService.getTransaction()  // Ini Map<String, UangKu>
            result.map { (key, value) ->
                UangKuItem(
                    id = key,
                    desc = value.desc,
                    nominal = value.nominal
                )
            }
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun deleteTransaction(id: String): Result<UangKu> {
        return try {
            val response: Response<UangKu> = apiService.deleteTransaction(id)
            if (response.isSuccessful) {
                response.body()?.let {
                    Result.success(it)
                } ?: Result.failure(Exception("Response body is null"))
            } else {
                Result.failure(Exception("Delete failed: ${response.code()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getTransactionById(id: String): UangKu? {
        return try {
            val snapshot = FirebaseFirestore.getInstance()
                .collection("uangku")
                .document(id)
                .get()
                .await()

            snapshot.toObject(UangKu::class.java)
        } catch (e: Exception) {
            null
        }
    }

    suspend fun updateTransaction(id: String, transaction: UangKu): Boolean {
        return try {
            val response = apiService.updateTransaction(id, transaction)
            response.isSuccessful
        } catch (e: Exception) {
            false
        }
    }





}
