package com.test.focustester

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : Activity() {
    private lateinit var statusText: TextView
    private lateinit var logText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 60, 40, 40)
            setBackgroundColor(Color.parseColor("#121212"))
        }

        statusText = TextView(this).apply {
            text = "WINDOW FOCUS: TRUE"
            textSize = 22f
            setTextColor(Color.GREEN)
            setPadding(0, 0, 0, 30)
        }

        logText = TextView(this).apply {
            textSize = 14f
            setTextColor(Color.LTGRAY)
        }

        val scroll = ScrollView(this).apply { addView(logText) }
        root.addView(statusText)
        root.addView(scroll)
        setContentView(root)

        log("onCreate()")
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        statusText.text = if (hasFocus) "WINDOW FOCUS: TRUE" else "WINDOW FOCUS: FALSE (LOST)"
        statusText.setTextColor(if (hasFocus) Color.GREEN else Color.RED)
        log("onWindowFocusChanged($hasFocus)")
    }

    override fun onPause() {
        super.onPause()
        log("onPause() - App paused/backgrounded")
    }

    override fun onResume() {
        super.onResume()
        log("onResume() - App active")
    }

    private fun log(msg: String) {
        val time = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault()).format(Date())
        logText.text = "[$time] $msg\n" + logText.text
    }
}
