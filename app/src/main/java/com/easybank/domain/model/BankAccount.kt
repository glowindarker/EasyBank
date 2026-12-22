package com.easybank.domain.model

data class BankAccount(
    val id: String,
    val type: AccountType,
    val maskedNumber: String,
    val balance: String
)

enum class AccountType {
    CURRENT,
    SAVINGS,
    CREDIT_CARD
}
