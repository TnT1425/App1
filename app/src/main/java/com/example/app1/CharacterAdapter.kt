package com.example.app1

import android.graphics.BitmapFactory
import android.util.Base64
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.app1.API.CharacterItem

class CharacterAdapter(private val listData: List<CharacterItem>) :
    RecyclerView.Adapter<CharacterAdapter.CharViewHolder>() {

    class CharViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgChar: ImageView = itemView.findViewById(R.id.imgChar)
        val txtName: TextView = itemView.findViewById(R.id.txtCharName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CharViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_layout, parent, false)
        return CharViewHolder(view)
    }

    override fun onBindViewHolder(holder: CharViewHolder, position: Int) {
        val item = listData[position]
        holder.txtName.text = "ID: ${item.id} - ${item.text} "
        try {
            if (!item.image_base64.isNullOrEmpty()) {
                val cleanBase64 = item.image_base64.substringAfter(",").replace("\n", "").replace(" ", "")

                val decodedString = Base64.decode(cleanBase64, Base64.DEFAULT)
                val decodedByte = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.size)

                if (decodedByte != null) {
                    holder.imgChar.setImageBitmap(decodedByte)
                } else {

                    holder.imgChar.setImageResource(R.mipmap.ic_launcher)
                }
            } else {
                holder.imgChar.setImageResource(R.mipmap.ic_launcher)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            holder.imgChar.setImageResource(R.mipmap.ic_launcher)
        }
    }

    override fun getItemCount(): Int {
        return listData.size
    }
}