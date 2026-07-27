package com.example.pokedex.activities

import android.animation.ObjectAnimator
import android.graphics.Color
import android.os.Bundle
import android.util.Log

import androidx.appcompat.app.AppCompatActivity

import com.bumptech.glide.Glide
import com.example.pokedex.api.ApiClient
import com.example.pokedex.databinding.ActivityDetailBinding
import com.example.pokedex.models.PokemonDetail

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DetailActivity : AppCompatActivity() {

    private lateinit var binding:
            ActivityDetailBinding

    override fun onCreate(
        savedInstanceState: Bundle?
    ) {

        super.onCreate(savedInstanceState)

        binding =
            ActivityDetailBinding.inflate(
                layoutInflater
            )

        setContentView(binding.root)

        val pokemonName =
            intent.getStringExtra(
                "pokemon_name"
            ) ?: ""

        loadPokemon(pokemonName)
    }

    private fun loadPokemon(name: String) {

        ApiClient.api
            .getPokemonDetail(name)
            .enqueue(
                object :
                    Callback<PokemonDetail> {

                    override fun onResponse(
                        call: Call<PokemonDetail>,
                        response: Response<PokemonDetail>
                    ) {

                        val pokemon = response.body() ?: return

                        Log.d("POKEDEX", "HP = ${pokemon.stats[0].base_stat}")
                        Log.d("POKEDEX", "Attack = ${pokemon.stats[1].base_stat}")

                        binding.txtName.text = pokemon.name
                            pokemon.name.replaceFirstChar {
                                it.uppercase()
                            }

                        binding.txtHeight.text =
                            "Height: ${pokemon.height / 10.0} m"

                        binding.txtWeight.text =
                            "Weight: ${pokemon.weight / 10.0} kg"

                        Glide.with(this@DetailActivity)
                            .load(pokemon.sprites.front_default)
                            .into(binding.imagePokemon)

                        val hp = pokemon.stats[0].base_stat
                        val attack = pokemon.stats[1].base_stat

                        // Update text values
                        binding.txtHPValue.text = hp.toString()
                        binding.txtAttackValue.text = attack.toString()

                        // HP animation
                        ObjectAnimator.ofInt(
                            binding.progressHP,
                            "progress",
                            0,
                            hp
                        ).apply {
                            duration = 1000
                            start()
                        }

                        // Attack animation
                        ObjectAnimator.ofInt(
                            binding.progressAttack,
                            "progress",
                            0,
                            attack
                        ).apply {
                            duration = 1000
                            start()
                        }

                        applyTypeColor(
                            pokemon.types[0].type.name
                        )
                    }

                    override fun onFailure(
                        call: Call<PokemonDetail>,
                        t: Throwable
                    ) {

                        Log.e(
                            "POKEDEX",
                            "API Error: ${t.message}"
                        )
                    }
                }
            )
    }

    private fun applyTypeColor(
        type: String
    ) {

        val color =
            when(type){

                "fire" ->
                    Color.parseColor("#EE8130")

                "water" ->
                    Color.parseColor("#6390F0")

                "grass" ->
                    Color.parseColor("#7AC74C")

                "electric" ->
                    Color.parseColor("#F7D02C")

                else ->
                    Color.parseColor("#A8A878")
            }

        binding.rootLayout
            .setBackgroundColor(color)
    }
}