package com.easybank.data.repository

import com.easybank.domain.model.AccountType
import com.easybank.domain.model.BankAccount
import com.easybank.domain.repository.AccountRepository
import javax.inject.Inject

class AccountRepositoryImpl @Inject constructor() : AccountRepository {

    override fun getAccounts(): List<BankAccount> = listOf(
        BankAccount(
            id = "current",
            type = AccountType.CURRENT,
            maskedNumber = "**** 1234",
            balance = "£5,250.00"
        ),
        BankAccount(
            id = "savings",
            type = AccountType.SAVINGS,
            maskedNumber = "**** 5678",
            balance = "£12,750.00"
        ),
        BankAccount(
            id = "credit card",
            type = AccountType.CREDIT_CARD,
            maskedNumber = "**** 9012",
            balance = "£1,200.00"
        )
    )
}
