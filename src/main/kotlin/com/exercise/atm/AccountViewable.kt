package org.example.com.exercise.atm

import org.example.com.exercise.atm.entity.Balances
import org.example.com.exercise.atm.entity.Transaction

interface AccountViewable {
    fun getBalances(): Balances
    fun getTransactionHistories(): List<Transaction>
}
