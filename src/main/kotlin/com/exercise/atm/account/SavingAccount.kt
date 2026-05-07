package org.example.com.exercise.atm.account

import org.example.com.exercise.atm.AccountTransactable
import org.example.com.exercise.atm.AccountViewable
import org.example.com.exercise.atm.entity.Balances
import org.example.com.exercise.atm.entity.Transaction
import java.math.BigDecimal

class SavingAccount : AccountViewable, AccountTransactable {
    override fun getBalances(): Balances {
        TODO("Not yet implemented")
    }

    override fun getTransactionHistories(): List<Transaction> {
        TODO("Not yet implemented")
    }

    override fun deposit(amount: BigDecimal) {
        TODO("Not yet implemented")
    }

    override fun withdraw(amount: BigDecimal) {
        TODO("Not yet implemented")
    }
}
