package com.mrgogu.gen_quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val startBtn : Button = findViewById(R.id.start_btn)
        val editText: EditText = findViewById(R.id.edit_text)

        startBtn.setOnClickListener {
            if (editText.text.isEmpty()){
                Toast.makeText(this, "Please enter a name", Toast.LENGTH_LONG).show()
            }else {
                val intent = Intent(this, QuizQuestionsActivity:: class.java)
                intent.putExtra(Constants.USER_NAME, editText.text.toString())
                startActivity(intent)
                finish() // To close previously opened screen after navigate to the next screen
            }
        }
    }
}