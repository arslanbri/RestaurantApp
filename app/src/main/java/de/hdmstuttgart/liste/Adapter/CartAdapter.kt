package de.hdmstuttgart.liste.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import de.hdmstuttgart.liste.Database.CartItem
import de.hdmstuttgart.liste.Database.CartDatabase
import de.hdmstuttgart.liste.R
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CartAdapter(private val cartItems: MutableList<CartItem>, private val cartDatabase: CartDatabase) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageView: ImageView = itemView.findViewById(R.id.image)
        val titleView: TextView = itemView.findViewById(R.id.title)
        val quantityText: TextView = itemView.findViewById(R.id.quantityText)
        val decrementButton: ImageButton = itemView.findViewById(R.id.decrementButton)
        val incrementButton: ImageButton = itemView.findViewById(R.id.incrementButton)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.cart_item_layout, parent, false)
        return CartViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val currentItem = cartItems[position]

        holder.imageView.setImageResource(currentItem.image)
        holder.titleView.text = currentItem.title
        holder.quantityText.text = currentItem.quantity.toString()

        holder.decrementButton.setOnClickListener {
            if (currentItem.quantity > 1) {
                currentItem.quantity--
                updateQuantity(currentItem)
                notifyItemChanged(position)
            } else {
                removeItem(position)
            }
        }

        holder.incrementButton.setOnClickListener {
            currentItem.quantity++
            updateQuantity(currentItem)
            notifyItemChanged(position)
        }
    }

    override fun getItemCount() = cartItems.size

    private fun updateQuantity(cartItem: CartItem) {
        CoroutineScope(Dispatchers.IO).launch {
            cartDatabase.cartDao().updateQuantity(cartItem.title, cartItem.quantity)
        }
    }

    private fun removeItem(position: Int) {
        val item = cartItems[position]
        cartItems.removeAt(position)
        notifyItemRemoved(position)

        CoroutineScope(Dispatchers.IO).launch {
            cartDatabase.cartDao().deleteItem(item)
        }
    }
}
