package com.example.pokedex.api

import com.example.pokedex.models.*

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonApi {

    @GET("pokemon")
    fun getPokemonList(
        @Query("limit") limit: Int
    ): Call<PokemonListResponse>

    @GET("pokemon/{name}")
    fun getPokemonDetail(
        @Path("name") name: String
    ): Call<PokemonDetail>
}