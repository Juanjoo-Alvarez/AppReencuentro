package com.juan.huellas

import android.os.Bundle
import android.widget.GridView
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class GaleriaActivity : AppCompatActivity() {

    private val fotos = arrayOf(
        R.drawable.amor1, R.drawable.amor2, R.drawable.amor3, R.drawable.amor4,
        R.drawable.amor5, R.drawable.amor6, R.drawable.amor7, R.drawable.amor8,
        R.drawable.amor9, R.drawable.amor10, R.drawable.amor11, R.drawable.amor12,
        R.drawable.amor13, R.drawable.amor14, R.drawable.amor15, R.drawable.amor16
    )

    // AQUÍ AGREGAS TUS DESCRIPCIONES
    private val descripciones = arrayOf(
        "El mejor regalo que me pudiste dar en mi cumpleaños fue poder pasarlo junto a la mujer que tanto amo ❤️",
        "Cuando pintamos este cuadro que cada que lo veo me acuerdo de ti y pienso que tengo a la mejor novia del mundo",
        "Cuando celebramos tu cumpleaños y kathy te llevo a dar vueltas para que yo pueda llegar a ordenar las cosas jejeje",
        "Haciendo lo que mas nos gusta: Chismear jsjs, estabams espiando al novio de vania pq estaba comiendo con otra chava 👀",
        "Mi favorita, cuando fue nuestra primera salida y primera aniversario, esta foto la guardo con mucho cariño ya que fue solamente el comienzo de nuestra historia ❤️",
        "Cuando en el festival de la u nos casamos, ya no puedo esperar a que estemos casados por medio de la iglesia y el civil para que podamos comenzar otra etapa de nuestra relacion 💕",
        "Aqui puedes ver que ya tuvimos a nuestros hijos y se llaman: Tralalero, Pelota, Esportacus, Teddy, Nuppy. A todos los amooo con todo mi corazon",
        "Esa salida que hicimos al cine fue hermosa y casualmente ambos ibamos vestidos iguales asi que podrias decir que el destino no esta apoyando en nuestro amor ❤️👀",
        "Amo esta foto porque representa perfectamente nuestro amor, nos acababamos de levantar de una siesta y apenas despertamos ya estabamos de amorosos y me imagino que asi seran nuestras mañanas cuando nos casemos ❤️",
        "El dia que fuimos a mcdonalds y regresaste con tu pinguino verde jejej, adoro ver tu sonrisa mi amor me encanta como no tienes idea 😍",
        "Cuando hicimos horas beca juntos y estabamos elegantes jeje, ese dia nos veiamos super hermosos 😍",
        "Esta foto fue de una de las primeras veces que nos dormimos en tu casa y recuerdo que ese dia me senti tan comodo de poder dormir al lado de la mujer que tanto amo y adoro (me quitaste la colcha jsjs)",
        "Cuando tuvimos nuestro picnic y comimos carne juntos y platicamos e hicimos boberias juntos, fue un momento hermoso que guardo en mi corazon ❤️",
        "Cuando salimos a comer con nuestro hijo planta jeje y ese dia tambien conociste a mi tio daniel jsjsjs ",
        "Uppps como llego esta foto aqui 😏😶😬 (que hombre mas sexy)",
        "Grrrr somos leones jejeje, me encanto ir al zoologico contigo bb cumplimos ese pendiente que teniamos de ir juntos al zoo y que mejor manera que llendo en un momento tan especial para compartirlo juntos, lastimosamente esa noche no termino bien, pero me gusta solo pensar que esa noche fue perfecta para nosotros 2 ❤️"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_galeria)

        supportActionBar?.hide()
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Galería de Fotos"

        val gridView: GridView = findViewById(R.id.gridView)
        val adapter = GaleriaAdapter(this, fotos)
        gridView.adapter = adapter

        gridView.setOnItemClickListener { _, _, position, _ ->
            mostrarFotoCompleta(position)
        }
    }

    private fun mostrarFotoCompleta(position: Int) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_foto_completa, null)
        val imagenCompleta = dialogView.findViewById<ImageView>(R.id.imagenCompleta)
        val textoDescripcion = dialogView.findViewById<TextView>(R.id.textoDescripcion)

        imagenCompleta.setImageResource(fotos[position])
        textoDescripcion.text = descripciones[position]

        AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton("Cerrar") { dialog, _ -> dialog.dismiss() }
            .create()
            .show()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}