package com.alan.act3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.HorizontalScrollView
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity

class Act12LinearActivity : AppCompatActivity(){
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.act12)


        val table = findViewById<Button>(R.id.btnTableLayout)
        val grid = findViewById<Button>(R.id.btnGridLayout)
        val linear = findViewById<Button>(R.id.btnLinearLayout)


        table.setOnClickListener {
            val changeActivityIntent = Intent(this, Act12TableActivity::class.java);
            startActivity(changeActivityIntent);
        }

        grid.setOnClickListener {
            val changeActivityIntent = Intent(this, Act12GridActivity::class.java);
            startActivity(changeActivityIntent);
        }

        linear.setOnClickListener {
            val changeActivityIntent = Intent(this, Act12LinearActivity::class.java);
            startActivity(changeActivityIntent);
        }

    }
}