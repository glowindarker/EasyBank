package com.easybank.data.repository

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.easybank.domain.repository.SessionRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

private val Context.sessionDataStore by preferencesDataStore(name = "easybank_session")

class SessionRepositoryImpl @Inject constructor(
    @param:ApplicationContext private val context: Context
) : SessionRepository {

    override val isLoggedIn: Flow<Boolean> = context.sessionDataStore.data
        .map { preferences -> preferences[IS_LOGGED_IN] ?: false }

    override suspend fun setLoggedIn(isLoggedIn: Boolean) {
        context.sessionDataStore.edit { preferences ->
            preferences[IS_LOGGED_IN] = isLoggedIn
        }
    }

    private companion object {
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
    }
}
