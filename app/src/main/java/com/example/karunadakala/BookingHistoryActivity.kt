package com.example.karunadakala

import android.os.Bundle
import android.widget.ListView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class BookingHistoryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_history)

        val listView = findViewById<ListView>(R.id.listBookings)
        val db = FirebaseFirestore.getInstance()

        db.collection("registrations")
            .get()
            .addOnSuccessListener { result ->

                val items = mutableListOf<String>()

                for (doc in result) {
                    val name = doc.getString("name") ?: ""
                    val workshop = doc.getString("workshop") ?: ""
                    val date = doc.getString("date") ?: ""
                    val time = doc.getString("time") ?: ""
                    val people = doc.getLong("people") ?: 0

                    items.add(
                        "Name: $name\n" +
                                "Workshop: $workshop\n" +
                                "Date: $date\n" +
                                "Time: $time\n" +
                                "People: $people"
                    )
                }

                if (items.isEmpty()) {
                    items.add("No bookings found.")
                }

                val adapter = ArrayAdapter(
                    this,
                    android.R.layout.simple_list_item_1,
                    items
                )

                listView.adapter = adapter
            }
            .addOnFailureListener { e ->
                Toast.makeText(
                    this,
                    "Error: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
    }
}