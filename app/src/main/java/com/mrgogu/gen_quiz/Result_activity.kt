package com.mrgogu.gen_quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Result_activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tvName: TextView = findViewById(R.id.nameofplayer)
        val tvScore : TextView = findViewById(R.id.tvScore)
        val btnExit : Button = findViewById(R.id.btnExit)

        tvName.text = intent.getStringExtra(Constants.USER_NAME)
        val correctAnswers = intent.getIntExtra(Constants.CORRECT_ANSWERS , 0)
        val totalQuestions = intent.getIntExtra(Constants.TOTAL_QUESTIONS , 0)

        tvScore.text = "Your Score is $correctAnswers out of $totalQuestions"

        btnExit.setOnClickListener {
            startActivity(Intent(this , MainActivity::class.java))
        }
    }
}