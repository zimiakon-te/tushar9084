package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.TransactionEntity
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    bkashPersonal: Double,
    bkashMerchant: Double,
    nagad: Double,
    cash: Double,
    totalIncome: Double,
    totalMarket: Double,
    totalExpense: Double,
    totalReceivable: Double,
    totalPayable: Double,
    transactions: List<TransactionEntity>,
    onNavigate: (String) -> Unit,
    onUpdateWallet: (String, Double) -> Unit,
    onDeleteTransaction: (TransactionEntity) -> Unit
) {
    val context = LocalContext.current
    var showWalletDialog by remember { mutableStateOf(false) }
    var selectedWalletType by remember { mutableStateOf("") }
    var walletInputAmount by remember { mutableStateOf("") }
    var walletDialogTitle by remember { mutableStateOf("") }

    val totalDigitalAndCash = bkashPersonal + bkashMerchant + nagad + cash
    val netBalance = totalIncome - (totalMarket + totalExpense)
    val dateFormat = remember { SimpleDateFormat("dd MMM, yyyy - hh:mm a", Locale.getDefault()) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("তুষার হিসাব", fontWeight = FontWeight.Bold, fontSize = 22.sp)
                        Text("বিকাশ, নগদ ও ব্যক্তিগত হিসাব", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                ),
                actions = {
                    IconButton(onClick = {
                        val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:*247%23"))
                        try { context.startActivity(intent) } catch (_: Exception) {}
                    }) {
                        Icon(Icons.Default.Phone, contentDescription = "বিকাশ ডায়াল", tint = MaterialTheme.colorScheme.primary)
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Wallet Balances Section (bKash Personal, bKash Merchant, Nagad, Cash)
            item {
                Text("ওয়ালেট ব্যালেন্স (বিকাশ ও নগদ)", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    WalletCard(
                        modifier = Modifier.weight(1f),
                        title = "বিকাশ পার্সোনাল",
                        amount = bkashPersonal,
                        color = Color(0xFFE91E63),
                        onClick = {
                            selectedWalletType = "bkash_personal"
                            walletDialogTitle = "বিকাশ পার্সোনাল ব্যালেন্স আপডেট"
                            walletInputAmount = bkashPersonal.toString()
                            showWalletDialog = true
                        }
                    )
                    WalletCard(
                        modifier = Modifier.weight(1f),
                        title = "বিকাশ মার্চেন্ট",
                        amount = bkashMerchant,
                        color = Color(0xFFC2185B),
                        onClick = {
                            selectedWalletType = "bkash_merchant"
                            walletDialogTitle = "বিকাশ মার্চেন্ট ব্যালেন্স আপডেট"
                            walletInputAmount = bkashMerchant.toString()
                            showWalletDialog = true
                        }
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    WalletCard(
                        modifier = Modifier.weight(1f),
                        title = "নগদ",
                        amount = nagad,
                        color = Color(0xFFFF6F00),
                        onClick = {
                            selectedWalletType = "nagad"
                            walletDialogTitle = "নগদ ব্যালেন্স আপডেট"
                            walletInputAmount = nagad.toString()
                            showWalletDialog = true
                        }
                    )
                    WalletCard(
                        modifier = Modifier.weight(1f),
                        title = "হাতে ক্যাশ",
                        amount = cash,
                        color = Color(0xFF2E7D32),
                        onClick = {
                            selectedWalletType = "cash"
                            walletDialogTitle = "হাতে ক্যাশ ব্যালেন্স আপডেট"
                            walletInputAmount = cash.toString()
                            showWalletDialog = true
                        }
                    )
                }
            }

            // Quick Mobile Banking Action Buttons
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:*247%23"))
                            try { context.startActivity(intent) } catch (_: Exception) {}
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63))
                    ) {
                        Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("বিকাশ ডায়াল (*247#)", fontSize = 11.sp)
                    }
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:*167%23"))
                            try { context.startActivity(intent) } catch (_: Exception) {}
                        },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF6F00))
                    ) {
                        Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("নগদ ডায়াল (*167#)", fontSize = 11.sp)
                    }
                }
            }

            // Net Balance Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (netBalance >= 0) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "মোট নীট ব্যালেন্স",
                            fontSize = 14.sp,
                            color = if (netBalance >= 0) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onErrorContainer
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "৳ ${String.format(Locale.US, "%.2f", netBalance)}",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (netBalance >= 0) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }
            }

            // Summary Grid Cards
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SummaryCard(
                        modifier = Modifier.weight(1f),
                        title = "মোট আয়",
                        amount = totalIncome,
                        icon = Icons.Default.ArrowDownward,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                    SummaryCard(
                        modifier = Modifier.weight(1f),
                        title = "বাজার খরচ",
                        amount = totalMarket,
                        icon = Icons.Default.ShoppingCart,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SummaryCard(
                        modifier = Modifier.weight(1f),
                        title = "অন্যান্য খরচ",
                        amount = totalExpense,
                        icon = Icons.Default.ArrowUpward,
                        color = MaterialTheme.colorScheme.error
                    )
                    SummaryCard(
                        modifier = Modifier.weight(1f),
                        title = "পাওনা / দেনা",
                        amount = totalReceivable - totalPayable,
                        icon = Icons.Default.SwapVert,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // Quick Navigation Buttons
            item {
                Text("দ্রুত সেবা", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = { onNavigate("income") },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("আয়")
                    }
                    Button(
                        onClick = { onNavigate("market") },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.ShoppingCart, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("বাজার")
                    }
                    Button(
                        onClick = { onNavigate("expense") },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.Remove, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("খরচ")
                    }
                    Button(
                        onClick = { onNavigate("dues") },
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(Icons.Default.People, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("হিসাব")
                    }
                }
            }

            // Recent Transactions Section
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("সাম্প্রতিক লেনদেন", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                }
            }

            if (transactions.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "কোনো লেনদেন পাওয়া যায়নি। উপরের বোতামগুলো থেকে আয় বা খরচ যোগ করুন।",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                items(transactions.take(10)) { item ->
                    TransactionItemRow(item = item, dateFormat = dateFormat, onDelete = { onDeleteTransaction(item) })
                }
            }
        }
    }

    if (showWalletDialog) {
        AlertDialog(
            onDismissRequest = { showWalletDialog = false },
            title = { Text(walletDialogTitle) },
            text = {
                OutlinedTextField(
                    value = walletInputAmount,
                    onValueChange = { walletInputAmount = it },
                    label = { Text("নতুন ব্যালেন্স (৳)") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        val amt = walletInputAmount.toDoubleOrNull() ?: 0.0
                        onUpdateWallet(selectedWalletType, amt)
                        showWalletDialog = false
                    }
                ) {
                    Text("আপডেট করুন")
                }
            },
            dismissButton = {
                TextButton(onClick = { showWalletDialog = false }) {
                    Text("বাতিল")
                }
            }
        )
    }
}

@Composable
fun WalletCard(
    modifier: Modifier = Modifier,
    title: String,
    amount: Double,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        modifier = modifier,
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.15f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Text(text = title, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = color)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "৳ ${String.format(Locale.US, "%.2f", amount)}",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = "আপডেট করতে ট্যাপ করুন", fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun SummaryCard(
    modifier: Modifier = Modifier,
    title: String,
    amount: Double,
    icon: ImageVector,
    color: Color
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.15f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = title, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = color)
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "৳ ${String.format(Locale.US, "%.2f", amount)}",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TransactionItemRow(
    item: TransactionEntity,
    dateFormat: SimpleDateFormat,
    onDelete: () -> Unit
) {
    val isIncome = item.type == "INCOME"
    val isMarket = item.type == "MARKET"

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = when {
                        isIncome -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.2f)
                        isMarket -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f)
                        else -> MaterialTheme.colorScheme.error.copy(alpha = 0.2f)
                    },
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = when {
                                isIncome -> Icons.Default.ArrowDownward
                                isMarket -> Icons.Default.ShoppingCart
                                else -> Icons.Default.ArrowUpward
                            },
                            contentDescription = null,
                            tint = when {
                                isIncome -> MaterialTheme.colorScheme.tertiary
                                isMarket -> MaterialTheme.colorScheme.secondary
                                else -> MaterialTheme.colorScheme.error
                            }
                        )
                    }
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(text = item.title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(text = "${item.category} • ${dateFormat.format(Date(item.date))}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    if (item.note.isNotBlank()) {
                        Text(text = item.note, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${if (isIncome) "+" else "-"} ৳ ${String.format(Locale.US, "%.2f", item.amount)}",
                    fontWeight = FontWeight.Bold,
                    color = if (isIncome) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error
                )
                IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.Delete, contentDescription = "ডিলিট", tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}
