package com.example.pokedex.adapters

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import android.widget.ImageView
import android.widget.TextView

import androidx.recyclerview.widget.RecyclerView

import com.bumptech.glide.Glide
import com.example.pokedex.R
import com.example.pokedex.activities.DetailActivity
import com.example.pokedex.models.Pokemon

class PokemonAdapter(

    private val context: Context,
    private val list: List<Pokemon>

) : RecyclerView.Adapter<PokemonAdapter.ViewHolder>() {

    class ViewHolder(
        itemView: View
    ) : RecyclerView.ViewHolder(itemView) {

        val image: ImageView =
            itemView.findViewById(R.id.imgPokemon)

        val name: TextView =
            itemView.findViewById(R.id.txtName)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view =
            LayoutInflater.from(context)
                .inflate(
                    R.layout.item_pokemon,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun getItemCount() =
        list.size

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val pokemon = list[position]

        holder.name.text =
            pokemon.name.replaceFirstChar {
                it.uppercase()
            }

        val id =
            pokemon.url
                .split("/")
                .filter {
                    it.isNotEmpty()
                }
                .last()

        val imageUrl =
            "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png"

        Glide.with(context)
            .load(imageUrl)
            .into(holder.image)

        holder.itemView.setOnClickListener {

            val intent =
                Intent(
                    context,
                    DetailActivity::class.java
                )

            intent.putExtra(
                "pokemon_name",
                pokemon.name
            )

            context.startActivity(intent)
        }
    }
}