package com.example.test1

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.content.Intent
import com.bytedance.firstapp.SecondActivity

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activuty_main)
        val tvMain = findViewById<TextView>(R.id.tv_main)
        tvMain.setOnClickListener {
            startActivity(Intent(this, SecondActivity::class.java))
        }
    }
}
