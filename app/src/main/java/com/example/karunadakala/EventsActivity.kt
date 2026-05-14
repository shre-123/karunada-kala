package com.example.karunadakala

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class EventsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_events)

        // Yakshagana - Map
        findViewById<Button>(R.id.btnMap1).setOnClickListener {
            openMap("Bangalore")
        }

        // Yakshagana - Book Workshop
        findViewById<Button>(R.id.btnBook1).setOnClickListener {
            openWorkshop()
        }

        // Bharatanatyam - Map
        findViewById<Button>(R.id.btnMap2).setOnClickListener {
            openMap("Mysore")
        }

        // Bharatanatyam - Book Workshop
        findViewById<Button>(R.id.btnBook2).setOnClickListener {
            openWorkshop()
        }

        // Dollu Kunitha - Map
        findViewById<Button>(R.id.btnMap3).setOnClickListener {
            openMap("Udupi")
        }

        // Dollu Kunitha - Book Workshop
        findViewById<Button>(R.id.btnBook3).setOnClickListener {
            openWorkshop()
        }

        // Kamsale - Map
        findViewById<Button>(R.id.btnMap4).setOnClickListener {
            openMap("Mandya")
        }

        // Kamsale - Book Workshop
        findViewById<Button>(R.id.btnBook4).setOnClickListener {
            openWorkshop()
        }
    }

    private fun openMap(location: String) {
        val uri = Uri.parse("geo:0,0?q=$location")
        val intent = Intent(Intent.ACTION_VIEW, uri)
        startActivity(intent)
    }

    // ✅ NEW: Open Workshop Screen
    private fun openWorkshop() {
        val intent = Intent(this, WorkshopActivity::class.java)
        startActivity(intent)
    }
}