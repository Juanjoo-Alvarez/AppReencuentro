package com.juan.huellas

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView


class RazonesAdapter(
    private val context: Context,
    private val razones: ArrayList<Razon>
) : BaseAdapter() {

    override fun getCount(): Int = razones.size

    override fun getItem(position: Int): Any = razones[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_razon, parent, false)

        val razon = razones[position]
        val numeroTextView = view.findViewById<TextView>(R.id.numeroRazon)
        val emojiTextView = view.findViewById<TextView>(R.id.emojiRazon)
        val textoTextView = view.findViewById<TextView>(R.id.textoRazon)

        numeroTextView.text = "#${razon.numero}"
        emojiTextView.text = razon.emoji
        textoTextView.text = razon.texto

        return view
    }
}