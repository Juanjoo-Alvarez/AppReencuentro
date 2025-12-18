package com.juan.huellas

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.*

class MensajesAdapter(
    private val context: Context,
    private val mensajes: ArrayList<Mensaje>
) : BaseAdapter() {

    override fun getCount(): Int = mensajes.size

    override fun getItem(position: Int): Any = mensajes[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_mensaje, parent, false)

        val mensaje = mensajes[position]
        val tituloTextView = view.findViewById<TextView>(R.id.tituloMensajeItem)
        val estadoTextView = view.findViewById<TextView>(R.id.estadoMensajeItem)
        val fechaTextView = view.findViewById<TextView>(R.id.fechaMensajeItem)

        tituloTextView.text = mensaje.titulo

        val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        fechaTextView.text = formato.format(mensaje.fechaDesbloqueo.time)

        if (mensaje.desbloqueado) {
            estadoTextView.text = "💌 Disponible"
            estadoTextView.setTextColor(context.getColor(android.R.color.holo_green_dark))
        } else {
            estadoTextView.text = "🔒 Bloqueado"
            estadoTextView.setTextColor(context.getColor(android.R.color.holo_red_dark))
        }

        return view
    }
}