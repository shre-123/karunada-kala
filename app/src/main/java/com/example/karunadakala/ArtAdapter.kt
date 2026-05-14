package com.example.karunadakala

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ArtAdapter(
    private val list: List<ArtModel>
) : RecyclerView.Adapter<ArtAdapter.ArtViewHolder>() {

    class ArtViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        val img: ImageView = view.findViewById(R.id.imgArt)

        val title: TextView = view.findViewById(R.id.txtTitle)

        val desc: TextView = view.findViewById(R.id.txtDesc)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ArtViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_art, parent, false)

        return ArtViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ArtViewHolder,
        position: Int
    ) {

        val item = list[position]

        holder.title.text = item.title

        holder.desc.text = item.description

        holder.img.setImageResource(item.image)

        holder.itemView.setOnClickListener {

            val intent = Intent(
                holder.itemView.context,
                ArtisanProfileActivity::class.java
            )

            intent.putExtra("title", item.title)

            intent.putExtra(
                "description",
                item.description
            )

            intent.putExtra(
                "videoUrl",
                item.videoUrl
            )

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size
}