package com.lxjonathanxl.android.sextou

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date
import java.util.UUID

@Entity
data class Party(
    @PrimaryKey val id: UUID,
    val title: String,
    val date: Date,
    val willAttend: Boolean,
    val requiresTicket: Boolean = false
)
