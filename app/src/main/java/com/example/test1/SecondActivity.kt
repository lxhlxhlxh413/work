package com.bytedance.firstapp  // 确保包名正确

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import com.example.test1.R

class SecondActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)
        val tvSecond = findViewById<TextView>(R.id.tv_second)
        tvSecond.setOnClickListener {
            finish()
        }
    }
}