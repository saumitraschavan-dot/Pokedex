package com.example.pokedex.activities

import android.os.Bundle
import android.view.View

import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager

import com.example.pokedex.adapters.PokemonAdapter
import com.example.pokedex.api.ApiClient
import com.example.pokedex.databinding.ActivityMainBinding
import com.example.pokedex.models.PokemonListResponse
import com.google.android.material.snackbar.Snackbar

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private lateinit var adapter: PokemonAdapter

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.recyclerView.layoutManager =
            LinearLayoutManager(this)

        loadPokemon()
    }

    private fun loadPokemon() {

        binding.progressBar.visibility =
            View.VISIBLE

        ApiClient.api
            .getPokemonList(151)
            .enqueue(
                object :
                    Callback<PokemonListResponse> {

                    override fun onResponse(
                        call: Call<PokemonListResponse>,
                        response: Response<PokemonListResponse>
                    ) {

                        binding.progressBar.visibility =
                            View.GONE

                        adapter =
                            PokemonAdapter(
                                this@MainActivity,
                                response.body()?.results
                                    ?: emptyList()
                            )

                        binding.recyclerView.adapter =
                            adapter
                    }

                    override fun onFailure(
                        call: Call<PokemonListResponse>,
                        t: Throwable
                    ) {

                        binding.progressBar.visibility =
                            View.GONE

                        Snackbar.make(
                            binding.root,
                            "Failed to load Pokémon",
                            Snackbar.LENGTH_LONG
                        ).show()
                    }
                }
            )
    }
}