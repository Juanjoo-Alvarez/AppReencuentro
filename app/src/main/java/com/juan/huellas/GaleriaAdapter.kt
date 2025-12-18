package com.juan.huellas

import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView

class GaleriaAdapter(private val context: Context, private val fotos: Array<Int>) : BaseAdapter() {

    override fun getCount(): Int = fotos.size

    override fun getItem(position: Int): Any = fotos[position]

    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val imageView: ImageView = if (convertView == null) {
            ImageView(context).apply {
                layoutParams = ViewGroup.LayoutParams(300, 300)
                scaleType = ImageView.ScaleType.CENTER_CROP
                setPadding(8, 8, 8, 8)
            }
        } else {
            convertView as ImageView
        }

        imageView.setImageResource(fotos[position])
        return imageView
    }
}