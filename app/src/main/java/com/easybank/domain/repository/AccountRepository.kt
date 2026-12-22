package com.easybank.domain.repository

import com.easybank.domain.model.BankAccount

interface AccountRepository {
    fun getAccounts(): List<BankAccount>
}
