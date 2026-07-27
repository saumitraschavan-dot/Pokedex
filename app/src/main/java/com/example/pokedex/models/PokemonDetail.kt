package com.example.pokedex.models

data class PokemonDetail(

    val name: String,
    val height: Int,
    val weight: Int,

    val sprites: Sprites,

    val types: List<TypeSlot>,

    val stats: List<StatSlot>

)

data class Sprites(
    val front_default: String
)