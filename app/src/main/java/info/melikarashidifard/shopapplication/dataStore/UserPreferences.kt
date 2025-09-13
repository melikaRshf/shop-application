package info.melikarashidifard.shopapplication.datastore

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "user_prefs")

object UserPreferences {
    private val USER_ID = stringPreferencesKey("user_id")
    private val USER_EMAIL = stringPreferencesKey("user_email")

    suspend fun saveUser(context: Context, userId: String, email: String) {
        context.dataStore.edit { prefs ->
            prefs[USER_ID] = userId
            prefs[USER_EMAIL] = email
        }
    }

    fun getUserId(context: Context): Flow<String?> =
        context.dataStore.data.map { prefs -> prefs[USER_ID] }

    fun getUserEmail(context: Context): Flow<String?> =
        context.dataStore.data.map { prefs -> prefs[USER_EMAIL] }

    suspend fun clear(context: Context) {
        context.dataStore.edit { it.clear() }
    }
}
