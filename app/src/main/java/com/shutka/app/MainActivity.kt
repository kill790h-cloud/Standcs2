package com.shutka.app

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val text = TextView(this)
        text.text = "Привет! Собралось и работает 🎉"
        text.textSize = 24f
        text.setTextColor(Color.WHITE)
        text.gravity = Gravity.CENTER
        text.setBackgroundColor(Color.rgb(30, 30, 30))

        setContentView(text)
    }
}
