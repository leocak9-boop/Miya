package com.miya.kopru

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 24, 24, 24)
        }

        val title = TextView(this).apply {
            text = "MIYA KÖPRÜ"
            textSize = 28f
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "Uygulama bağlantı merkezi"
            textSize = 18f
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(description)

        val apps = listOf(
            "WhatsApp",
            "Telegram",
            "Facebook",
            "SMS",
            "Telefon"
        )

        for (app in apps) {
            val button = Button(this).apply {
                text = app
                isEnabled = false
            }
            layout.addView(button)
        }

        setContentView(layout)
    }
}
