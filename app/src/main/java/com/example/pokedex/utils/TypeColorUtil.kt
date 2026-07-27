package com.example.pokedex.utils

import android.graphics.Color

object TypeColorUtil {

    fun getTypeColor(type: String): Int {

        return when(type.lowercase()) {

            "fire" -> Color.parseColor("#EE8130")

            "water" -> Color.parseColor("#6390F0")

            "grass" -> Color.parseColor("#7AC74C")

            "electric" -> Color.parseColor("#F7D02C")

            "psychic" -> Color.parseColor("#F95587")

            "ice" -> Color.parseColor("#96D9D6")

            "dragon" -> Color.parseColor("#6F35FC")

            "dark" -> Color.parseColor("#705746")

            "fairy" -> Color.parseColor("#D685AD")

            "fighting" -> Color.parseColor("#C22E28")

            "flying" -> Color.parseColor("#A98FF3")

            "ghost" -> Color.parseColor("#735797")

            "ground" -> Color.parseColor("#E2BF65")

            "poison" -> Color.parseColor("#A33EA1")

            "rock" -> Color.parseColor("#B6A136")

            "steel" -> Color.parseColor("#B7B7CE")

            "bug" -> Color.parseColor("#A6B91A")

            else -> Color.parseColor("#A8A878")
        }
    }
}