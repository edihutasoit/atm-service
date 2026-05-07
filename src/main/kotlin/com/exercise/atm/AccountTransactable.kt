package org.example.com.exercise.atm

import java.math.BigDecimal

interface AccountTransactable {
    fun deposit(amount: BigDecimal)
    fun withdraw(amount: BigDecimal)
}
