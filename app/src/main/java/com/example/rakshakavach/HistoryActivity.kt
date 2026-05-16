package com.example.rakshakavach

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HistoryActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)

        // DATABASE
        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "incident_db"
        ).build()

        // RECYCLERVIEW
        val recyclerView =
            findViewById<RecyclerView>(R.id.historyRecycler)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        // LOAD INCIDENTS
        CoroutineScope(Dispatchers.IO).launch {

            val incidents =
                db.incidentDao().getAllIncidents()

            runOnUiThread {

                recyclerView.adapter =
                    IncidentAdapter(incidents)
            }
        }
    }
}