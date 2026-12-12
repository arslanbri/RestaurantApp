package de.hdmstuttgart.liste.Adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import de.hdmstuttgart.liste.R
import de.hdmstuttgart.liste.data.DataClass

class AdapterClass(private val dataList: ArrayList<DataClass>): RecyclerView.Adapter<AdapterClass.ViewHolderClass>() {

    var onItemClick: ((DataClass) -> Unit)? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolderClass {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.items_layout, parent, false)
        return ViewHolderClass(itemView)
    }

    override fun onBindViewHolder(holder: ViewHolderClass, position: Int) {
        val currentItem = dataList[position]
        holder.bind(currentItem)
        holder.itemView.setOnClickListener{
            onItemClick?.invoke(currentItem)
        }
    }

    override fun getItemCount(): Int {
        return dataList.size
    }

    inner class ViewHolderClass(itemView: View): RecyclerView.ViewHolder(itemView) {
        fun bind(item: DataClass) {
            val rvImage: ImageView = itemView.findViewById(R.id.image)
            val rvTitle: TextView = itemView.findViewById(R.id.title)
            rvImage.setImageResource(item.dataImage)
            rvTitle.text = item.dataTitle
        }
    }
}