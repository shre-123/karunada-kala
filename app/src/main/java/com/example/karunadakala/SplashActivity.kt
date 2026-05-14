package com.example.karunadakala

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.AnimationUtils
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // 🔥 Find logo
        val logo = findViewById<ImageView>(R.id.imgLogo)

        // ✨ Load fade animation
        val fadeAnim = AnimationUtils.loadAnimation(this, R.anim.fade_in)

        // 🎬 Start animation
        logo.startAnimation(fadeAnim)

        // ⏳ Move to Login after 3 seconds
        Handler(Looper.getMainLooper()).postDelayed({

            startActivity(Intent(this, LoginActivity::class.java))
            finish()

        }, 3000)
    }
}