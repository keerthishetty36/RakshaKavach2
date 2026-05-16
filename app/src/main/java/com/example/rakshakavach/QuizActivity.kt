package com.example.rakshakavach

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val questionText =
            findViewById<TextView>(R.id.questionText)

        val radioGroup =
            findViewById<RadioGroup>(R.id.radioGroup)

        val option1 =
            findViewById<RadioButton>(R.id.option1)

        val option2 =
            findViewById<RadioButton>(R.id.option2)

        val option3 =
            findViewById<RadioButton>(R.id.option3)

        val btnQuiz =
            findViewById<Button>(R.id.btnQuiz)

        val quizResult =
            findViewById<TextView>(R.id.quizResult)

        // 10 QUESTIONS
        val questions = arrayOf(

            "What protects your head?",

            "What protects your eyes?",

            "Which PPE protects feet?",

            "Which PPE is used during welding?",

            "What protects hands from chemicals?",

            "What should workers wear during height work?",

            "What protects workers from sparks?",

            "Which PPE prevents electric shock?",

            "What should construction workers wear?",

            "What protects workers from dust?"
        )

        // CORRECT ANSWERS
        val answers = arrayOf(

            "Helmet",

            "Goggles",

            "Boots",

            "Welding Helmet",

            "Rubber Gloves",

            "Safety Belt",

            "Spark Goggles",

            "Insulated Boots",

            "Hard Helmet",

            "Dust Mask"
        )

        // OPTIONS
        val options = arrayOf(

            arrayOf("Helmet", "Shoes", "Gloves"),

            arrayOf("Cap", "Goggles", "Boots"),

            arrayOf("Helmet", "Boots", "Mask"),

            arrayOf("Welding Helmet", "Cap", "Shirt"),

            arrayOf("Rubber Gloves", "Hat", "Goggles"),

            arrayOf("Safety Belt", "Slippers", "Mask"),

            arrayOf("Spark Goggles", "Watch", "Helmet"),

            arrayOf("Insulated Boots", "Cap", "Gloves"),

            arrayOf("Hard Helmet", "Towel", "Shoes"),

            arrayOf("Dust Mask", "Watch", "Belt")
        )

        var currentQuestion = 0

        // LOAD QUESTION
        fun loadQuestion(index: Int) {

            questionText.text =
                questions[index]

            option1.text =
                options[index][0]

            option2.text =
                options[index][1]

            option3.text =
                options[index][2]

            radioGroup.clearCheck()
        }

        // FIRST QUESTION
        loadQuestion(currentQuestion)

        // QUIZ BUTTON
        btnQuiz.setOnClickListener {

            val selectedId =
                radioGroup.checkedRadioButtonId

            if (selectedId == -1) {

                quizResult.text =
                    "Please select answer"

            } else {

                val selectedOption =
                    findViewById<RadioButton>(selectedId)

                val answer =
                    selectedOption.text.toString()

                if (answer == answers[currentQuestion]) {

                    quizResult.text =
                        "Correct Answer!"

                } else {

                    quizResult.text =
                        "Wrong Answer!"
                }

                currentQuestion++

                if (currentQuestion < questions.size) {

                    loadQuestion(currentQuestion)

                } else {

                    quizResult.text =
                        "Quiz Completed!"

                    btnQuiz.isEnabled = false
                }
            }
        }
    }
}