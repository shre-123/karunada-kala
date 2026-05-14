package com.example.karunadakala

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore

class WorkshopActivity : AppCompatActivity() {

    private lateinit var txtWorkshops: TextView
    private lateinit var spinnerWorkshop: Spinner
    private lateinit var etName: EditText
    private lateinit var etPhone: EditText
    private lateinit var etPeople: EditText
    private lateinit var btnRegister: Button

    private val workshopTitles = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_workshop)

        txtWorkshops = findViewById(R.id.txtWorkshops)
        spinnerWorkshop = findViewById(R.id.spinnerWorkshop)
        etName = findViewById(R.id.etName)
        etPhone = findViewById(R.id.etPhone)
        etPeople = findViewById(R.id.etPeople)
        btnRegister = findViewById(R.id.btnRegister)

        loadWorkshops()

        btnRegister.setOnClickListener {

            // Validation
            if (etName.text.isEmpty() ||
                etPhone.text.isEmpty() ||
                etPeople.text.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Please fill all details",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val selectedWorkshop =
                spinnerWorkshop.selectedItem.toString()

            val seatsToBook =
                etPeople.text.toString().toIntOrNull() ?: 0

            val db = FirebaseFirestore.getInstance()

            db.collection("workshops")
                .whereEqualTo("title", selectedWorkshop)
                .get()
                .addOnSuccessListener { documents ->

                    for (document in documents) {

                        val date =
                            document.getString("date")

                        val time =
                            document.getString("time")

                        val bookedSeats =
                            document.getLong("bookedSeats") ?: 0

                        val totalSeats =
                            document.getLong("totalSeats") ?: 0

                        val newBookedSeats =
                            bookedSeats + seatsToBook

                        if (newBookedSeats <= totalSeats) {

                            // Update booked seats
                            db.collection("workshops")
                                .document(document.id)
                                .update(
                                    "bookedSeats",
                                    newBookedSeats
                                )

                            // Save registration
                            val registration = hashMapOf(

                                "name" to etName.text.toString(),

                                "phone" to etPhone.text.toString(),

                                "workshop" to selectedWorkshop,

                                "seatsBooked" to seatsToBook,

                                "date" to date,

                                "time" to time
                            )

                            db.collection("registrations")
                                .add(registration)

                            Toast.makeText(
                                this,
                                "Workshop booked successfully 🎉",
                                Toast.LENGTH_SHORT
                            ).show()

                            etName.text.clear()
                            etPhone.text.clear()
                            etPeople.text.clear()

                            loadWorkshops()

                        } else {

                            Toast.makeText(
                                this,
                                "Not enough seats available",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }
        }
    }

    private fun loadWorkshops() {

        workshopTitles.clear()

        val db = FirebaseFirestore.getInstance()

        db.collection("workshops")
            .get()
            .addOnSuccessListener { result ->

                txtWorkshops.text = ""

                var workshopText = ""

                for (document in result) {

                    val title =
                        document.getString("title")

                    val date =
                        document.getString("date")

                    val time =
                        document.getString("time")

                    val bookedSeats =
                        document.getLong("bookedSeats")

                    val totalSeats =
                        document.getLong("totalSeats")

                    workshopTitles.add(title.toString())

                    workshopText +=
                        "🎭 $title\n" +
                                "📅 $date\n" +
                                "⏰ $time\n" +
                                "🎟 Booked Seats: $bookedSeats\n" +
                                "🪑 Total Seats: $totalSeats\n\n"
                }

                txtWorkshops.text = workshopText

                val adapter = ArrayAdapter(
                    this,
                    android.R.layout.simple_spinner_dropdown_item,
                    workshopTitles
                )

                spinnerWorkshop.adapter = adapter
            }
    }
}