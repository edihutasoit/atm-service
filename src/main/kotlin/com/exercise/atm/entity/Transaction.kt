package org.example.com.exercise.atm.entity

import java.math.BigDecimal

data class Transaction(
    val id: String,
    val sourceAccount: String,
    val targetAccount: String?,
    val amount: BigDecimal,
    val type: TransactionType
)

enum class TransactionType {
    DEPOSIT,
    WITHDRAWAL,
    TRANSFER,
}
