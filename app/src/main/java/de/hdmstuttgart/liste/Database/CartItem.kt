package de.hdmstuttgart.liste.Database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val image: Int,
    var quantity: Int = 1
)
