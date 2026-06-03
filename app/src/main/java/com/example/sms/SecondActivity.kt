package com.example.sms

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val message = intent.getStringExtra("EXTRA_MESSAGE")
        val textViewReceivedMessage = findViewById<TextView>(R.id.textViewReceivedMessage)

        textViewReceivedMessage.text = message
    }
}
