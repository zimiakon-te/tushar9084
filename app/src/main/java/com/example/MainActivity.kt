package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.MainViewModel
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        val viewModel: MainViewModel = viewModel()
        var currentScreen by remember { mutableStateOf("home") }

        val bkashPersonal by viewModel.bkashPersonal.collectAsState()
        val bkashMerchant by viewModel.bkashMerchant.collectAsState()
        val nagad by viewModel.nagad.collectAsState()
        val cash by viewModel.cash.collectAsState()

        val transactions by viewModel.transactions.collectAsState()
        val dues by viewModel.dues.collectAsState()
        val totalIncome by viewModel.totalIncome.collectAsState()
        val totalMarket by viewModel.totalMarket.collectAsState()
        val totalExpense by viewModel.totalExpense.collectAsState()
        val totalReceivable by viewModel.totalReceivable.collectAsState()
        val totalPayable by viewModel.totalPayable.collectAsState()

        if (currentScreen != "home") {
          BackHandler {
            currentScreen = "home"
          }
        }

        when (currentScreen) {
          "home" -> HomeScreen(
            bkashPersonal = bkashPersonal,
            bkashMerchant = bkashMerchant,
            nagad = nagad,
            cash = cash,
            totalIncome = totalIncome,
            totalMarket = totalMarket,
            totalExpense = totalExpense,
            totalReceivable = totalReceivable,
            totalPayable = totalPayable,
            transactions = transactions,
            onNavigate = { screen -> currentScreen = screen },
            onUpdateWallet = { type, amount -> viewModel.updateWallet(type, amount) },
            onDeleteTransaction = { tx -> viewModel.deleteTransaction(tx) }
          )
          "income" -> IncomeScreen(
            transactions = transactions,
            onBack = { currentScreen = "home" },
            onAddIncome = { title, amount, category, note ->
              viewModel.addTransaction("INCOME", title, amount, category, note)
            },
            onDelete = { tx -> viewModel.deleteTransaction(tx) }
          )
          "market" -> MarketScreen(
            transactions = transactions,
            onBack = { currentScreen = "home" },
            onAddMarket = { title, amount, category, note ->
              viewModel.addTransaction("MARKET", title, amount, category, note)
            },
            onDelete = { tx -> viewModel.deleteTransaction(tx) }
          )
          "expense" -> ExpenseScreen(
            transactions = transactions,
            onBack = { currentScreen = "home" },
            onAddExpense = { title, amount, category, note ->
              viewModel.addTransaction("EXPENSE", title, amount, category, note)
            },
            onDelete = { tx -> viewModel.deleteTransaction(tx) }
          )
          "dues" -> DuesScreen(
            dues = dues,
            totalReceivable = totalReceivable,
            totalPayable = totalPayable,
            onBack = { currentScreen = "home" },
            onAddDue = { name, phone, amount, type, note ->
              viewModel.addDue(name, phone, amount, type, note)
            },
            onToggleSettled = { due -> viewModel.toggleDueSettled(due) },
            onDeleteDue = { due -> viewModel.deleteDue(due) }
          )
        }
      }
    }
  }
}
