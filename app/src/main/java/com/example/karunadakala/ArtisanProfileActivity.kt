package com.example.karunadakala

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ArtisanProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_artisan_profile)

        val txtName = findViewById<TextView>(R.id.txtName)
        val txtCraft = findViewById<TextView>(R.id.txtCraft)
        val txtBio = findViewById<TextView>(R.id.txtBio)

        val btnCall = findViewById<Button>(R.id.btnCall)
        val btnBuy = findViewById<Button>(R.id.btnBuy)
        val btnVideo = findViewById<Button>(R.id.btnVideo)

        val title = intent.getStringExtra("title")
        val description = intent.getStringExtra("description")
        val videoUrl = intent.getStringExtra("videoUrl")

        txtName.text = title

        txtCraft.text = "Traditional Karnataka Art"

        txtBio.text = description

        // Different phone numbers
        val phoneNumber = when (title) {

            "Yakshagana" -> "9876543210"

            "Bharatanatyam" -> "9123456780"

            "Dollu Kunitha" -> "9988776655"

            "Kamsale" -> "9090909090"

            "Bidri Art" -> "8888888888"

            else -> "9876543210"
        }

        // Different product links
        val buyLink = when (title) {

            "Yakshagana" ->
                "https://www.amazon.in"

            "Bharatanatyam" ->
                "https://www.flipkart.com"

            "Dollu Kunitha" ->
                "https://www.meesho.com"

            "Kamsale" ->
                "https://www.amazon.in"

            "Bidri Art" ->
                "https://www.flipkart.com"

            else ->
                "https://www.amazon.in"
        }

        // Tap to Call
        btnCall.setOnClickListener {

            val intent = Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:$phoneNumber")
            )

            startActivity(intent)
        }

        // Buy Product
        btnBuy.setOnClickListener {

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(buyLink)
            )

            startActivity(intent)
        }

        // Watch Video
        btnVideo.setOnClickListener {

            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse(videoUrl)
            )

            startActivity(intent)
        }
    }
}