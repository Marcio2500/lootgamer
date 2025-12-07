package com.example.lootgamer.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class PurchasableItem(    val id: String,
                               val name: String,
                               val description: String,
                               val price: Double,
                               val imageUrl: String? = null
) : Parcelable
