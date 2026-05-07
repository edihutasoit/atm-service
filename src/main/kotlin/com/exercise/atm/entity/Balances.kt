package org.example.com.exercise.atm.entity

import java.math.BigDecimal

data class Balances(
    val totalBalance: BigDecimal,
    val availableBalance: BigDecimal,
)
