package com.lxjonathanxl.android.sextou.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.lxjonathanxl.android.sextou.Party

@Database(entities = [Party::class], version = 1)
@TypeConverters(PartyConverter::class)
abstract class PartyDatabase : RoomDatabase() {
    abstract fun partyDao(): PartyDao
}