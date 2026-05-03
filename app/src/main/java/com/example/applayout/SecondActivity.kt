package com.example.applayout

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val textView = findViewById<TextView>(R.id.textView)
        val receivedText = intent.getStringExtra("EXTRA_TEXT") ?: "No text received"
        textView.text = getString(R.string.received_text) + " " + receivedText
    }
}