package com.example.milistaauto

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this)
        tv.text = "Mi Lista Auto\n\nEsta app se usa desde la pantalla de Android Auto."
        tv.textSize = 20f
        tv.setPadding(48, 96, 48, 48)
        setContentView(tv)
    }
}
