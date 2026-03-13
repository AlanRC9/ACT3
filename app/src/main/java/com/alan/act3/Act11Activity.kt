package com.alan.act3;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.HorizontalScrollView
import android.widget.ToggleButton

class Act11Activity : AppCompatActivity(){
    override fun onCreate(savedInstanceState:Bundle?){
        super.onCreate(savedInstanceState)
        setContentView(R.layout.act11)


        val scroll = findViewById<HorizontalScrollView>(R.id.hScroll)
        val toggle = findViewById<ToggleButton>(R.id.toggleScroll)

        toggle.setOnCheckedChangeListener { _, isChecked ->
            scroll.isHorizontalScrollBarEnabled = !isChecked
        }
    }
}