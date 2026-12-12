package de.hdmstuttgart.liste

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.SmallTest
import de.hdmstuttgart.liste.Database.CartDao
import de.hdmstuttgart.liste.Database.CartDatabase
import de.hdmstuttgart.liste.Database.CartItem
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Assert.*

@RunWith(AndroidJUnit4::class)
@SmallTest
class CartDaoTest {

    private lateinit var database: CartDatabase
    private lateinit var dao: CartDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            CartDatabase::class.java
        ).allowMainThreadQueries().build()
        dao = database.cartDao()
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertCartItem() = runBlocking {
        // Testet das Einfügen eines CartItem in die Datenbank
        val cartItem = CartItem(title = "Test Item", image = 0, quantity = 1)
        dao.insert(cartItem)

        val allItems = dao.getAllCartItems()
        assertEquals(1, allItems.size)
        val retrievedItem = allItems[0]
        assertEquals(cartItem.title, retrievedItem.title)
        assertEquals(cartItem.image, retrievedItem.image)
        assertEquals(cartItem.quantity, retrievedItem.quantity)
    }

    @Test
    fun deleteCartItem() = runBlocking {
        // Testet das Löschen eines CartItem aus der Datenbank
        val cartItem = CartItem(title = "Test Item", image = 0, quantity = 1)
        dao.insert(cartItem)

        val allItemsBeforeDelete = dao.getAllCartItems()
        val itemToDelete = allItemsBeforeDelete[0] // Holt das Item mit der korrekten ID
        dao.deleteItem(itemToDelete)

        val allItemsAfterDelete = dao.getAllCartItems()
        assertTrue("Expected items to be empty, but was: $allItemsAfterDelete", allItemsAfterDelete.isEmpty())
    }

    @Test
    fun updateCartItemQuantity() = runBlocking {
        // Testet das Aktualisieren der Menge eines CartItem in der Datenbank
        val cartItem = CartItem(title = "Test Item", image = 0, quantity = 1)
        dao.insert(cartItem)
        dao.updateQuantity(cartItem.title, 3)

        val updatedItem = dao.getCartItemByTitle(cartItem.title)
        assertNotNull(updatedItem)
        assertEquals(3, updatedItem?.quantity)
    }
}
