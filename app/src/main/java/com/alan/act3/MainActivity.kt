package com.alan.act3

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnExercici11 = findViewById<Button>(R.id.btnAct11);
        val btnExercici12 = findViewById<Button>(R.id.btnAct12);
        val btnExercici13 = findViewById<Button>(R.id.btnAct13);
        val btnExercici14 = findViewById<Button>(R.id.btnAct14);

        btnExercici11.setOnClickListener {
            val changeActivityIntent = Intent(this, Act11Activity::class.java);
            startActivity(changeActivityIntent);
        }

        btnExercici12.setOnClickListener {
            val changeActivityIntent = Intent(this, Act12Activity::class.java);
            startActivity(changeActivityIntent);
        }

        btnExercici13.setOnClickListener {
            val changeActivityIntent = Intent(this, Act13Activity::class.java);
            startActivity(changeActivityIntent);
        }

        btnExercici14.setOnClickListener{
            val changeActivityIntent = Intent(this, Act14Activity::class.java);
            startActivity(changeActivityIntent);
        }


    }
}