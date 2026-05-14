package com.example.karunadakala

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ArtExplorerActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_art_explorer)

        recycler = findViewById(R.id.recyclerArt)
        recycler.layoutManager = LinearLayoutManager(this)

        val list = listOf(
            ArtModel(
                "Yakshagana",
                "Traditional theatre of Karnataka",
                R.drawable.yakshagana,
                "https://www.youtube.com/results?search_query=Yakshagana+performance"
            ),

            ArtModel(
                "Bharatanatyam",
                "Classical Indian dance form",
                R.drawable.bharatanatyam,
                "https://www.youtube.com/results?search_query=Bharatanatyam+dance"
            ),

            ArtModel(
                "Dollu Kunitha",
                "Drum-based folk dance",
                R.drawable.dollu_kunitha,
                "https://www.youtube.com/results?search_query=Dollu+Kunitha"
            ),

            ArtModel(
                "Kamsale",
                "Devotional folk dance of Karnataka",
                R.drawable.kamsale,
                "https://www.youtube.com/results?search_query=Kamsale+dance"
            ),

            ArtModel(
                "Bidri Art",
                "Traditional metal handicraft from Karnataka",
                R.drawable.bidri_art,
                "https://www.youtube.com/results?search_query=Bidri+Art"
            )
        )

        recycler.adapter = ArtAdapter(list)
    }
}