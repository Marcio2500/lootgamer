package com.example.lootgamer.data

import com.example.lootgamer.model.Game

object SampleData {
    val games = listOf(
        Game(id = 1,
            name = "Dragon Ball S0",
            company = "Bandai Namco Entertainment",
            imageUrl = "sp0.png",
            description = "Anime RPG.",
            price = 79.99
        ),
        Game(
            id = 2,
            name = "Lego Marvel Super Heroes",
            company = "TT Games",
            imageUrl = "legoo.png",
            description = "Super Hero RPG.",
            price = 29.99
        )
    )
}
