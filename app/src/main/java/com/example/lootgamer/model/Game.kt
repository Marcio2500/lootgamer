package com.example.lootgamer.model

import kotlinx.parcelize.Parcelize

@Parcelize
data class Game(
    val id: Int,
    val name: String,
    val company: String,
    val imageUrl: String,
    val description: String,
    val price: Double,
    val purchasableItems: List<PurchasableItem> = emptyList()
) : android.os.Parcelable