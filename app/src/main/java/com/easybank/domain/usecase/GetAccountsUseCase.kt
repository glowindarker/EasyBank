package com.easybank.domain.usecase

import com.easybank.domain.model.BankAccount
import com.easybank.domain.repository.AccountRepository
import javax.inject.Inject

class GetAccountsUseCase @Inject constructor(
    private val accountRepository: AccountRepository
) {
    operator fun invoke(): List<BankAccount> = accountRepository.getAccounts()
}
