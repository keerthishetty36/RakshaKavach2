package com.example.rakshakavach

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface IncidentDao {

    @Insert
    suspend fun insertIncident(incident: Incident)

    @Query("SELECT * FROM Incident")
    suspend fun getAllIncidents(): List<Incident>
}