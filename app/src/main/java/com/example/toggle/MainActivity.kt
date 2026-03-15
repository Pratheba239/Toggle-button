package com.example.toggleexample

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var toggleButton: ToggleButton
    lateinit var messageText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        toggleButton = findViewById(R.id.toggleButton)
        messageText = findViewById(R.id.textMessage)

        toggleButton.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                messageText.visibility = View.VISIBLE
            } else {
                messageText.visibility = View.GONE
            }

        }
    }
}