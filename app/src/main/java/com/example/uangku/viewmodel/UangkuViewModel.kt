package com.example.uangku.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.uangku.data.model.UangKu
import com.example.uangku.data.model.UangKuItem
import com.example.uangku.repository.UangkuRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UangkuViewModel @Inject constructor(
    private val repository: UangkuRepository
) : ViewModel() {

    private val _transactions = MutableLiveData<List<UangKuItem>>()
    val transactions: LiveData<List<UangKuItem>> = _transactions

    private val _selectedItem = MutableLiveData<UangKuItem>()
    val selectedItem: LiveData<UangKuItem> = _selectedItem

    private val _deleteResult = MutableLiveData<Result<UangKu>>()
    val deleteResult: LiveData<Result<UangKu>> get() = _deleteResult

    private val _updateResult = MutableLiveData<Result<Boolean>>()
    val updateResult: LiveData<Result<Boolean>> = _updateResult

    fun loadTransactions() {
        viewModelScope.launch {
            val result = repository.getTransaction()
            _transactions.value = result
        }
    }

    fun addTransaction(desc: String, nominal: Int) {
        viewModelScope.launch {
            val transaction = UangKu(desc = desc, nominal = nominal)
            repository.postTransaction(transaction)
            loadTransactions() // refresh
        }
    }

    fun deleteTransaction(id: String) {
        viewModelScope.launch {
            val result = repository.deleteTransaction(id)
            _deleteResult.value = result
            loadTransactions()
        }
    }

    suspend fun updateTransaction(id: String, transaction: UangKu): Boolean {
        return try {
            val result = repository.updateTransaction(id, transaction)
            _updateResult.postValue(Result.success(result))
            loadTransactions()
            true
        } catch (e: Exception) {
            _updateResult.postValue(Result.failure(e))
            false
        }
    }

}
