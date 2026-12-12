package de.hdmstuttgart.liste.Database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CartDao {
    @Insert
    suspend fun insert(cartItem: CartItem)

    @Query("SELECT * FROM cart_items")
    suspend fun getAllCartItems(): List<CartItem>

    @Query("SELECT * FROM cart_items WHERE title = :title LIMIT 1")
    suspend fun getCartItemByTitle(title: String): CartItem?

    @Query("UPDATE cart_items SET quantity = :quantity WHERE title = :title")
    suspend fun updateQuantity(title: String, quantity: Int)

    @Delete
    suspend fun deleteItem(cartItem: CartItem)
}
