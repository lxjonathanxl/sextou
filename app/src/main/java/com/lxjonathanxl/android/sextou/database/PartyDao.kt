package com.lxjonathanxl.android.sextou.database

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Update
import com.lxjonathanxl.android.sextou.Party
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface PartyDao {
    @Query("SELECT * FROM party")
    fun getParties(): Flow<List<Party>>

    @Query("SELECT * FROM party WHERE id=(:id)")
    suspend fun getParty(id: UUID): Party

    @Update
    suspend fun updateParty(party: Party)
}