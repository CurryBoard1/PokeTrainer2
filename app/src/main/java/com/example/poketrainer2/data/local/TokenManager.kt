package com.example.poketrainer2.data.local
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

//aquí creamos el archivo "session" donde se guarda todo (uno solo para toda la app )
private val Context.dataStore: DataStore <Preferences> by preferencesDataStore(name = "session")

class TokenManager (private val context: Context) {

    //las "llaves" con las que se guardas cada dato

    private val tokenKey = stringPreferencesKey("access_token")
    private val trainerIdKey = intPreferencesKey("trainer_id")


    // se leen como flow, avisan cada vez que cambian
    val token: Flow<String?> = context.dataStore.data.map { it[tokenKey] }
    val trainerId: Flow<Int?> = context.dataStore.data.map { it[trainerIdKey] }


 // se llama al hacer login o registro
    suspend fun  save( token: String, trainerId: Int ){
        context.dataStore.edit {
            it[tokenKey] = token
            it[trainerIdKey] = trainerId

        }
    }
 // al cerrar sesion o cuando el token ya no sirve (401)
    suspend fun clear(){
        context.dataStore.edit { it.clear() }
    }
}