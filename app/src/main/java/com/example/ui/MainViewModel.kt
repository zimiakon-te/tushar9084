package com.example.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.DueEntity
import com.example.data.TransactionEntity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).financeDao()
    private val prefs = application.getSharedPreferences("tushar_wallet_prefs", Context.MODE_PRIVATE)

    private val _bkashPersonal = MutableStateFlow(prefs.getFloat("bkash_personal", 0f).toDouble())
    val bkashPersonal: StateFlow<Double> = _bkashPersonal.asStateFlow()

    private val _bkashMerchant = MutableStateFlow(prefs.getFloat("bkash_merchant", 0f).toDouble())
    val bkashMerchant: StateFlow<Double> = _bkashMerchant.asStateFlow()

    private val _nagad = MutableStateFlow(prefs.getFloat("nagad", 0f).toDouble())
    val nagad: StateFlow<Double> = _nagad.asStateFlow()

    private val _cash = MutableStateFlow(prefs.getFloat("cash", 0f).toDouble())
    val cash: StateFlow<Double> = _cash.asStateFlow()

    fun updateWallet(type: String, amount: Double) {
        viewModelScope.launch {
            prefs.edit().putFloat(type, amount.toFloat()).apply()
            when (type) {
                "bkash_personal" -> _bkashPersonal.value = amount
                "bkash_merchant" -> _bkashMerchant.value = amount
                "nagad" -> _nagad.value = amount
                "cash" -> _cash.value = amount
            }
        }
    }

    val transactions: StateFlow<List<TransactionEntity>> = dao.getAllTransactions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val dues: StateFlow<List<DueEntity>> = dao.getAllDues()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val totalIncome: StateFlow<Double> = transactions.map { list ->
        list.filter { it.type == "INCOME" }.sumOf { it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalMarket: StateFlow<Double> = transactions.map { list ->
        list.filter { it.type == "MARKET" }.sumOf { it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalExpense: StateFlow<Double> = transactions.map { list ->
        list.filter { it.type == "EXPENSE" }.sumOf { it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalReceivable: StateFlow<Double> = dues.map { list ->
        list.filter { it.type == "RECEIVABLE" && !it.isSettled }.sumOf { it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalPayable: StateFlow<Double> = dues.map { list ->
        list.filter { it.type == "PAYABLE" && !it.isSettled }.sumOf { it.amount }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    fun addTransaction(type: String, title: String, amount: Double, category: String, note: String) {
        viewModelScope.launch {
            dao.insertTransaction(
                TransactionEntity(
                    type = type,
                    title = title,
                    amount = amount,
                    category = category,
                    note = note
                )
            )
        }
    }

    fun deleteTransaction(transaction: TransactionEntity) {
        viewModelScope.launch {
            dao.deleteTransaction(transaction)
        }
    }

    fun addDue(personName: String, phoneNumber: String, amount: Double, type: String, note: String) {
        viewModelScope.launch {
            dao.insertDue(
                DueEntity(
                    personName = personName,
                    phoneNumber = phoneNumber,
                    amount = amount,
                    type = type,
                    note = note
                )
            )
        }
    }

    fun toggleDueSettled(due: DueEntity) {
        viewModelScope.launch {
            dao.updateDue(due.copy(isSettled = !due.isSettled))
        }
    }

    fun deleteDue(due: DueEntity) {
        viewModelScope.launch {
            dao.deleteDue(due)
        }
    }
}
