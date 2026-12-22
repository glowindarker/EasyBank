package com.easybank.di

import com.easybank.data.repository.AccountRepositoryImpl
import com.easybank.data.repository.LoginRepositoryImpl
import com.easybank.data.repository.SessionRepositoryImpl
import com.easybank.data.repository.UserRepositoryImpl
import com.easybank.domain.repository.AccountRepository
import com.easybank.domain.repository.LoginRepository
import com.easybank.domain.repository.SessionRepository
import com.easybank.domain.repository.UserRepository
import com.easybank.network.NetworkChecker
import com.easybank.network.NetworkCheckerImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindLoginRepository(impl: LoginRepositoryImpl): LoginRepository

    @Binds
    @Singleton
    abstract fun bindUserRepository(impl: UserRepositoryImpl): UserRepository

    @Binds
    @Singleton
    abstract fun bindAccountRepository(impl: AccountRepositoryImpl): AccountRepository

    @Binds
    @Singleton
    abstract fun bindSessionRepository(impl: SessionRepositoryImpl): SessionRepository

    @Binds
    @Singleton
    abstract fun bindNetworkChecker(impl: NetworkCheckerImpl): NetworkChecker
}
