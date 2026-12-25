package com.example.recyclerviewk25

import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class ColorViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val tv = itemView.findViewById<TextView>(R.id.color)

    init {
        // код цвета по нажатию
        itemView.setOnClickListener {
            Toast.makeText(itemView.context, tv.text, Toast.LENGTH_SHORT).show()
        }
    }

    fun bindTo(color: Int) {
        tv.setBackgroundColor(color)
        // вывод кода
        tv.text = itemView.context.getString(R.string.template, color)
    }
}