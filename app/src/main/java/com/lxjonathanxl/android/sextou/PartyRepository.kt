package com.lxjonathanxl.android.sextou

import android.content.Context
import androidx.room.Room
import com.lxjonathanxl.android.sextou.database.PartyDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import java.util.UUID

private const val DATABASE_NAME = "party-database.db"

class PartyRepository private constructor(context: Context,
    private val coroutineScope: CoroutineScope = GlobalScope
) {

    private val database: PartyDatabase = Room
        .databaseBuilder(
            context.applicationContext,
            PartyDatabase::class.java,
            DATABASE_NAME
        )
        .createFromAsset(DATABASE_NAME)
        .build()

    fun getParties(): Flow<List<Party>> = database.partyDao().getParties()

    suspend fun getParty(id: UUID): Party = database.partyDao().getParty(id)

    fun updateParty(party: Party) {
        coroutineScope.launch {
            database.partyDao().updateParty(party)
        }
    }

    companion object {
        private var INSTANCE: PartyRepository? = null

        fun initialize(context: Context) {
            if (INSTANCE == null) {
                INSTANCE = PartyRepository(context)
            }
        }

        fun get(): PartyRepository {
            return INSTANCE ?:
            throw IllegalStateException("PartyRepository must be initialized")
        }
    }
}