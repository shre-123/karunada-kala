package com.example.karunadakala

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Cards
        val cardExplore = findViewById<CardView>(R.id.cardExplore)
        val cardMap = findViewById<CardView>(R.id.cardMap)
        val cardEvents = findViewById<CardView>(R.id.cardEvents)
        val cardWorkshop = findViewById<CardView>(R.id.cardWorkshop)

        // Bottom Navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)

        // Explore
        cardExplore.setOnClickListener {
            startActivity(Intent(this, ArtExplorerActivity::class.java))
        }

        // Map
        cardMap.setOnClickListener {
            startActivity(Intent(this, MapActivity::class.java))
        }

        // Events
        cardEvents.setOnClickListener {
            startActivity(Intent(this, EventsActivity::class.java))
        }

        // Workshop
        cardWorkshop.setOnClickListener {
            startActivity(Intent(this, WorkshopActivity::class.java))
        }

        // Bottom Navigation
        bottomNav.setOnItemSelectedListener {

            when (it.itemId) {

                R.id.nav_home -> {
                    true
                }

                R.id.nav_explore -> {
                    startActivity(Intent(this, ArtExplorerActivity::class.java))
                    true
                }

                R.id.nav_map -> {
                    startActivity(Intent(this, MapActivity::class.java))
                    true
                }

                R.id.nav_events -> {
                    startActivity(Intent(this, EventsActivity::class.java))
                    true
                }

                else -> false
            }
        }
    }
}