package de.hdmstuttgart.liste.CartActivity

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import de.hdmstuttgart.liste.Adapter.CartAdapter
import de.hdmstuttgart.liste.Database.CartItem
import de.hdmstuttgart.liste.Database.CartDatabase
import de.hdmstuttgart.liste.Main.MainActivity
import de.hdmstuttgart.liste.R
import kotlinx.coroutines.launch

class CartActivity : AppCompatActivity() {
    private lateinit var cartDatabase: CartDatabase
    private lateinit var cartRecyclerView: RecyclerView
    private lateinit var cartAdapter: CartAdapter
    private var cartItems: MutableList<CartItem> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        cartDatabase = CartDatabase.getDatabase(this)

        cartRecyclerView = findViewById(R.id.cartRecyclerView)
        cartRecyclerView.layoutManager = LinearLayoutManager(this)
        cartAdapter = CartAdapter(cartItems, cartDatabase)
        cartRecyclerView.adapter = cartAdapter

        lifecycleScope.launch {
            loadCartItems()
        }

        val backButton: ImageButton = findViewById(R.id.backButton)
        backButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private suspend fun loadCartItems() {
        val items = cartDatabase.cartDao().getAllCartItems()
        cartItems.addAll(items)
        cartAdapter.notifyDataSetChanged()
    }
}
