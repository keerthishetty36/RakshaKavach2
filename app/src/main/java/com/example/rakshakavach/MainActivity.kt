package com.example.rakshakavach

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.speech.RecognizerIntent
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.room.Room
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val REQUEST_CODE_SPEECH = 100

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // MICROPHONE PERMISSION

        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO
            ) != PackageManager.PERMISSION_GRANTED
        ) {

            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.RECORD_AUDIO),
                1
            )
        }

        // SAFETY STREAK

        var streak = 0

        // DATABASE

        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "incident_db"
        ).build()

        // NOTIFICATION CHANNEL

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            val channel = NotificationChannel(
                "safety_channel",
                "Safety Reminder",
                NotificationManager.IMPORTANCE_HIGH
            )

            val manager =
                getSystemService(NotificationManager::class.java)

            manager.createNotificationChannel(channel)
        }

        // SHOW NOTIFICATION

        val builder = NotificationCompat.Builder(this, "safety_channel")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Raksha Kavach")
            .setContentText("Wear your PPE before starting work!")
            .setPriority(NotificationCompat.PRIORITY_HIGH)

        val notificationManager =
            getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        notificationManager.notify(1, builder.build())

        // RECYCLERVIEW

        val recyclerView =
            findViewById<RecyclerView>(R.id.recyclerView)

        recyclerView.layoutManager =
            LinearLayoutManager(this)

        // SPINNER

        val spinner =
            findViewById<Spinner>(R.id.taskSpinner)

        // CHECKBOXES

        val helmet =
            findViewById<CheckBox>(R.id.checkHelmet)

        val gloves =
            findViewById<CheckBox>(R.id.checkGloves)

        val boots =
            findViewById<CheckBox>(R.id.checkBoots)

        val goggles =
            findViewById<CheckBox>(R.id.checkGoggles)

        // TEXTVIEWS

        val riskText =
            findViewById<TextView>(R.id.riskText)

        val scoreText =
            findViewById<TextView>(R.id.scoreText)

        val streakText =
            findViewById<TextView>(R.id.streakText)

        val ppeText =
            findViewById<TextView>(R.id.ppeText)

        val txtAIAnswer =
            findViewById<TextView>(R.id.txtAIAnswer)

        // EDITTEXTS

        val incidentInput =
            findViewById<EditText>(R.id.incidentInput)

        val questionInput =
            findViewById<EditText>(R.id.questionInput)

        // BUTTONS

        val btnCheck =
            findViewById<Button>(R.id.btnCheckRisk)

        val btnSave =
            findViewById<Button>(R.id.btnSave)

        val btnHistory =
            findViewById<Button>(R.id.btnHistory)

        val btnOpenQuiz =
            findViewById<Button>(R.id.btnOpenQuiz)

        val btnIncidentPage =
            findViewById<Button>(R.id.btnIncidentPage)

        val btnVoice =
            findViewById<Button>(R.id.btnVoice)

        val btnAskAI =
            findViewById<Button>(R.id.btnAskAI)

        // VOICE BUTTON

        btnVoice.setOnClickListener {

            val intent =
                Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH)

            intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
            )

            intent.putExtra(
                RecognizerIntent.EXTRA_LANGUAGE,
                Locale.getDefault()
            )

            intent.putExtra(
                RecognizerIntent.EXTRA_PROMPT,
                "Speak Incident Report"
            )

            try {

                startActivityForResult(
                    intent,
                    REQUEST_CODE_SPEECH
                )

            } catch (e: Exception) {

                Toast.makeText(
                    this,
                    "Speech not supported",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // AI BUTTON

        btnAskAI.setOnClickListener {

            val question =
                questionInput.text.toString()

            if (question.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter question",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            txtAIAnswer.text = "Loading..."

            val request = OpenRouterRequest(

                model = "openai/gpt-3.5-turbo",

                messages = listOf(

                  ChatMessage(
                        "user",
                        "You are a worker safety expert. Answer clearly: $question"
                    )
                )
            )

            RetrofitClient.api.getAnswer(

                "YOUR_API_KEY",

                request

            ).enqueue(object : Callback<OpenRouterResponse> {

                override fun onResponse(
                    call: Call<OpenRouterResponse>,
                    response: Response<OpenRouterResponse>
                ) {

                    if (response.isSuccessful) {

                        val answer =
                            response.body()
                                ?.choices
                                ?.get(0)
                                ?.message
                                ?.content

                        txtAIAnswer.text =
                            answer ?: "No answer found"

                    } else {

                        txtAIAnswer.text =
                            "Error Code: ${response.code()}"
                    }
                }

                override fun onFailure(
                    call: Call<OpenRouterResponse>,
                    t: Throwable
                ) {

                    txtAIAnswer.text =
                        "Error: ${t.message}"
                }
            })
        }

        // TASKS

        val tasks = arrayOf(
            "Welding",
            "Construction",
            "Electrical Repair",
            "Factory Machine Work",
            "Height Work"
        )

        // SPINNER ADAPTER

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            tasks
        )

        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )

        spinner.adapter = adapter

        // DYNAMIC PPE

        spinner.onItemSelectedListener =
            object : AdapterView.OnItemSelectedListener {

                override fun onItemSelected(
                    parent: AdapterView<*>?,
                    view: View?,
                    position: Int,
                    id: Long
                ) {

                    val selectedTask =
                        tasks[position]

                    when (selectedTask) {

                        "Welding" -> {

                            ppeText.text =
                                "Required PPE:\nWelding Helmet, Heat Gloves, Safety Boots, Spark Goggles"

                            helmet.text = "Welding Helmet"
                            gloves.text = "Heat Gloves"
                            boots.text = "Safety Boots"
                            goggles.text = "Spark Goggles"
                        }

                        "Construction" -> {

                            ppeText.text =
                                "Required PPE:\nHard Helmet, Construction Gloves, Steel Boots, Dust Goggles"

                            helmet.text = "Hard Helmet"
                            gloves.text = "Construction Gloves"
                            boots.text = "Steel Boots"
                            goggles.text = "Dust Goggles"
                        }

                        "Electrical Repair" -> {

                            ppeText.text =
                                "Required PPE:\nElectrical Helmet, Rubber Gloves, Insulated Boots, Arc Goggles"

                            helmet.text = "Electrical Helmet"
                            gloves.text = "Rubber Gloves"
                            boots.text = "Insulated Boots"
                            goggles.text = "Arc Goggles"
                        }

                        "Factory Machine Work" -> {

                            ppeText.text =
                                "Required PPE:\nMachine Helmet, Grip Gloves, Industrial Boots, Machine Goggles"

                            helmet.text = "Machine Helmet"
                            gloves.text = "Grip Gloves"
                            boots.text = "Industrial Boots"
                            goggles.text = "Machine Goggles"
                        }

                        "Height Work" -> {

                            ppeText.text =
                                "Required PPE:\nHelmet, Safety Belt, Anti-slip Boots, Protective Goggles"

                            helmet.text = "Helmet"
                            gloves.text = "Safety Belt"
                            boots.text = "Anti-slip Boots"
                            goggles.text = "Protective Goggles"
                        }
                    }

                    helmet.isChecked = false
                    gloves.isChecked = false
                    boots.isChecked = false
                    goggles.isChecked = false

                    riskText.text = "Risk Level"
                    scoreText.text = "Safety Score: 0"
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {

                }
            }

        // CHECK RISK

        btnCheck.setOnClickListener {

            var score = 0

            if (helmet.isChecked) score += 25
            if (gloves.isChecked) score += 25
            if (boots.isChecked) score += 25
            if (goggles.isChecked) score += 25

            scoreText.text =
                "Safety Score: $score"

            if (score == 100) {

                riskText.text =
                    "LOW RISK - SAFE"

                streak++

                streakText.text =
                    "Safety Streak: $streak Days"

            } else if (score >= 50) {

                riskText.text =
                    "MEDIUM RISK"

                streak = 0

                streakText.text =
                    "Safety Streak: 0 Days"

            } else {

                riskText.text =
                    "HIGH RISK - DANGER"

                streak = 0

                streakText.text =
                    "Safety Streak: 0 Days"
            }
        }

        // SAVE INCIDENT

        btnSave.setOnClickListener {

            val report =
                incidentInput.text.toString()

            if (report.isNotEmpty()) {

                CoroutineScope(Dispatchers.IO).launch {

                    db.incidentDao().insertIncident(
                        Incident(report = report)
                    )

                    val incidents =
                        db.incidentDao().getAllIncidents()

                    runOnUiThread {

                        recyclerView.adapter =
                            IncidentAdapter(incidents)

                        incidentInput.text.clear()

                        Toast.makeText(
                            this@MainActivity,
                            "Incident Saved",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

            } else {

                Toast.makeText(
                    this,
                    "Please enter incident",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        // OPEN INCIDENT PAGE

        btnIncidentPage.setOnClickListener {

            startActivity(
                Intent(this, IncidentActivity::class.java)
            )
        }

        // OPEN HISTORY PAGE

        btnHistory.setOnClickListener {

            startActivity(
                Intent(this, HistoryActivity::class.java)
            )
        }

        // OPEN QUIZ PAGE

        btnOpenQuiz.setOnClickListener {

            startActivity(
                Intent(this, QuizActivity::class.java)
            )
        }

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

    // VOICE RESULT

    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {

        super.onActivityResult(
            requestCode,
            resultCode,
            data
        )

        if (requestCode == REQUEST_CODE_SPEECH &&
            resultCode == RESULT_OK &&
            data != null
        ) {

            val result =
                data.getStringArrayListExtra(
                    RecognizerIntent.EXTRA_RESULTS
                )

            val speechText =
                result?.get(0) ?: ""

            val incidentInput =
                findViewById<EditText>(R.id.incidentInput)

            incidentInput.setText(speechText)
        }
    }
}