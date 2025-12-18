package com.juan.huellas

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

data class Razon(
    val numero: Int,
    val texto: String,
    val emoji: String
)

class RazonesActivity : AppCompatActivity() {

    private val razones = arrayListOf(
        Razon(1, "Tu sonrisa ilumina hasta mis días más oscuros", "😊"),
        Razon(2, "La forma en que me miras me hace sentir el hombre más afortunado del mundo", "👀"),
        Razon(3, "Tu risa es mi sonido favorito en todo el universo", "😂"),
        Razon(4, "Me entiendes sin necesidad de palabras", "💭"),
        Razon(5, "Eres mi paz en medio del caos", "☮️"),
        Razon(6, "Tu inteligencia me fascina y me inspira cada día", "🧠"),
        Razon(7, "La forma en que cuidas de las personas que amas es hermosa y a los perritos tambien jeje", "🤗"),
        Razon(8, "Tus abrazos son mi lugar seguro", "🫂"),
        Razon(9, "Me haces querer ser una mejor persona cada día", "⭐"),
        Razon(10, "Tu fortaleza ante los problemas me inspira profundamente", "💪"),
        Razon(11, "Eres hermosa por dentro y por fuera", "✨"),
        Razon(12, "La pasión con la que haces las cosas que amas es admirable", "🔥"),
        Razon(13, "Tu forma de ver el mundo me enseña nuevas perspectivas", "🌍"),
        Razon(14, "Me apoyas en mis sueños sin dudarlo ni un segundo", "🚀"),
        Razon(15, "Tu ternura derrite mi corazón una y otra vez", "🥺"),
        Razon(16, "Puedo ser completamente yo mismo cuando estoy contigo", "😌"),
        Razon(17, "Tu voz es lo más dulce que existe", "🎵"),
        Razon(18, "La forma en que te preocupas por mi bienestar me hace sentir amado", "❤️"),
        Razon(19, "Tus besos son adictivos y perfectos", "💋"),
        Razon(20, "Me haces reír incluso cuando pienso que es imposible", "🤣"),
        Razon(21, "Tu bondad y empatía hacia los demás son increíbles", "💝"),
        Razon(22, "Eres mi mejor amiga además de mi amor", "👫"),
        Razon(23, "La forma en que luchas por lo que quieres me motiva", "⚡"),
        Razon(24, "Tus ojos cuentan historias que podría leer por siempre", "👁️"),
        Razon(25, "Me haces sentir en casa sin importar dónde estemos", "🏠"),
        Razon(26, "Tu paciencia conmigo incluso en mis peores momentos ejjeje", "🙏"),
        Razon(27, "La forma en que celebras mis logros como si fueran tuyos", "🎉"),
        Razon(28, "Eres la persona con la que quiero compartir cada momento", "⏰"),
        Razon(29, "Tu amor me ha transformado de maneras que nunca imaginé", "🦋"),
        Razon(30, "Simplemente porque eres tú, y eso es más que suficiente", "💖")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_razones)

        supportActionBar?.hide()

        val listView: ListView = findViewById(R.id.listViewRazones)
        val adapter = RazonesAdapter(this, razones)
        listView.adapter = adapter
    }
}