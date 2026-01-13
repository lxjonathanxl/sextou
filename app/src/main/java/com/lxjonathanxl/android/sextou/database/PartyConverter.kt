package com.lxjonathanxl.android.sextou.database

import androidx.room.TypeConverter
import java.util.Date
import java.util.UUID

class PartyConverter {

    @TypeConverter
    fun fromDate(date: Date): Long {
        return date.time
    }

    @TypeConverter
    fun toDate(millisSinceEpoch: Long): Date {
        return Date(millisSinceEpoch)
    }
}