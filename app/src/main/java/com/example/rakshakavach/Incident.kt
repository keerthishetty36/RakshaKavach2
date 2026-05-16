package com.example.rakshakavach

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Incident(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val report: String
)