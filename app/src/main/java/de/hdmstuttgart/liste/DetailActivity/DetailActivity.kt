package de.hdmstuttgart.liste.DetailActivity

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import de.hdmstuttgart.liste.CartActivity.CartActivity
import de.hdmstuttgart.liste.Database.CartDatabase
import de.hdmstuttgart.liste.Database.CartItem
import de.hdmstuttgart.liste.Main.MainActivity
import de.hdmstuttgart.liste.data.DataClass
import de.hdmstuttgart.liste.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DetailActivity : AppCompatActivity() {
    private lateinit var cartDatabase: CartDatabase
    private var getData: DataClass? = null
    private var quantity = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        cartDatabase = CartDatabase.getDatabase(this)

        val cartButton: Button = findViewById(R.id.cartButton)
        val decrementButton: ImageButton = findViewById(R.id.decrementButton)
        val incrementButton: ImageButton = findViewById(R.id.incrementButton)
        val quantityText: TextView = findViewById(R.id.quantityText)

        decrementButton.setOnClickListener {
            if (quantity > 1) {
                quantity--
                quantityText.text = quantity.toString()
            }
        }

        incrementButton.setOnClickListener {
            quantity++
            quantityText.text = quantity.toString()
        }

        cartButton.setOnClickListener {
            lifecycleScope.launch {
                addToCart()
            }
        }

        val cartToolbarButton: ImageButton = findViewById(R.id.cartToolbarButton)
        cartToolbarButton.setOnClickListener {
            val intent = Intent(this@DetailActivity, CartActivity::class.java)
            startActivity(intent)
        }

        // Back Button Click Listener hinzufügen
        val backButton: ImageButton = findViewById(R.id.backButton)
        backButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        getData = intent.getParcelableExtra("android")
        if (getData != null) {
            val detailTitle: TextView = findViewById(R.id.detailTitle)
            val detailDesc: TextView = findViewById(R.id.detailDesc)
            val detailImage: ImageView = findViewById(R.id.detailImage)
            val detailDescription: TextView = findViewById(R.id.detailDescription)
            val pieChartView: PieChartView = findViewById(R.id.pieChartView)
            detailTitle.text = getData?.dataTitle
            detailDesc.text = getData?.dataDesc
            detailDescription.text = getData?.dataDescription
            detailImage.setImageResource(getData?.dataDetailImage ?: 0)
            pieChartView.setSegments(getData?.pieChartData ?: listOf())
        }
    }

    private suspend fun addToCart() {
        getData?.let {
            withContext(Dispatchers.IO) {
                val existingItem = cartDatabase.cartDao().getCartItemByTitle(it.dataTitle)
                if (existingItem != null) {
                    val newQuantity = existingItem.quantity + quantity
                    cartDatabase.cartDao().updateQuantity(it.dataTitle, newQuantity)
                } else {
                    val cartItem = CartItem(title = it.dataTitle, image = it.dataImage, quantity = quantity)
                    cartDatabase.cartDao().insert(cartItem)
                }
            }
        }
    }
}
