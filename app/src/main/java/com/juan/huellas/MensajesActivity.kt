package com.juan.huellas

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

data class Mensaje(
    val titulo: String,
    val contenido: String,
    val fechaDesbloqueo: Calendar,
    var desbloqueado: Boolean = false
)

class MensajesActivity : AppCompatActivity() {

    private val mensajes = arrayListOf(
        Mensaje(
            titulo = "Primer Mensaje: El Inicio de Nuestra Cuenta Regresiva",
            contenido = """Mi amor,
                
Hoy comienza esta cuenta regresiva que nos acerca cada vez más a ese momento tan esperado en el que finalmente estaré entre tus brazos otra vez. Sé que la distancia ha sido difícil, que hay noches en las que la ausencia pesa más de lo que las palabras pueden expresar, pero quiero que sepas algo fundamental: cada día que pasa sin verte es un día más que se suma a la intensidad con la que te extraño, y también es un día menos para estar juntos.

Recuerdo perfectamente la última vez que nos despedimos. Recuerdo tu mirada, esa que me dice todo sin necesidad de palabras. Recuerdo el calor de tu abrazo, ese que me hace sentir que todo va a estar bien sin importar qué. Y recuerdo haberme prometido a mí mismo que cada día valdría la pena porque al final del camino estás tú, esperándome, amándome como solo tú sabes hacerlo.

Esta distancia no nos separa, mi amor. Al contrario, nos está enseñando el verdadero valor de lo que tenemos. Nos está mostrando que nuestro amor no depende de la cercanía física, sino de algo mucho más profundo y real. Cada mensaje tuyo ilumina mi día, cada foto que me envías me recuerda por qué cada sacrificio vale la pena, y cada "te amo" tuyo resuena en mi corazón como la melodía más hermosa.

Quiero que estos mensajes sean como abrazos a la distancia, como besos que viajan a través del tiempo hasta llegar a ti cada viernes. Quiero que cuando los leas, sientas todo el amor que tengo para ti, toda la ternura que guardo en mi corazón esperando el momento de expresártela en persona.

Recuerda siempre esto: no importa cuántos kilómetros nos separen, mi corazón late por ti en cada momento. No importa cuánto tiempo pase, mi amor por ti solo crece. Y no importa lo difícil que se ponga el camino, siempre voy a elegirte a ti, una y otra vez, sin dudarlo ni un segundo.

Te amo con cada fibra de mi ser, con cada pensamiento que cruza mi mente, con cada latido de mi corazón. Eres mi razón de sonreír incluso en los días más grises, mi motivación para ser mejor cada día, mi sueño más bonito hecho realidad.

Que este sea el primero de muchos recordatorios de cuánto te amo y cuánto significas para mí.

Con todo mi amor,
Tu persona favorita 💕""",
            fechaDesbloqueo = Calendar.getInstance().apply {
                set(2025, Calendar.DECEMBER, 12, 0, 0, 0)
            }
        ),

        Mensaje(
            titulo = "Segundo Mensaje: Nuestros Recuerdos Más Bonitos",
            contenido = """Mi amor hermoso,
                
Han pasado días desde mi primer mensaje y aquí estoy, nuevamente escribiéndote con el corazón lleno de sentimientos que necesitan salir. Esta semana he estado recordando tantos momentos que hemos vivido juntos, esos que quedan grabados en el alma para siempre.

¿Recuerdas nuestra primera cita? Yo estaba bien nervioso que mis lentes no dejaban de empañarse jsjsjs, pero tú con tu sonrisa lograste que todo fluyera naturalmente. Ese día supe que había algo especial en ti, algo que hacía que mi corazón latiera diferente. No sabía entonces que te convertirías en la persona más importante de mi vida, pero mi corazón de alguna manera ya lo presentía.

Pienso en todas esas conversaciones que hemos tenido, hablando de todo y de nada al mismo tiempo. En cómo puedes hacerme reír incluso en mis peores días. En la forma en que entiendes mis silencios mejor que nadie. En cómo me conoces tan bien que a veces siento que puedes leer mis pensamientos.

Esta distancia me ha hecho valorar aún más cada pequeño detalle de nuestra relación. Las videollamadas que antes parecían rutinarias ahora son el mejor momento de mi vida. Tus mensajes de buenos días son como rayos de sol que iluminan mi mañana. Y las fotos que compartimos son tesoros que guardo con tanto cariño porque me recuerdan lo afortunado que soy de tenerte.

Hay algo mágico en la forma en que nuestro amor ha resistido todo. Las peleas que hemos superado nos han hecho más fuertes. Los momentos difíciles nos han enseñado a valorar los buenos. Y esta distancia, aunque dolorosa, está demostrando que lo nuestro es real, profundo, inquebrantable.

Quiero que sepas que cada día pienso en el futuro que vamos a construir juntos. Sueño con todas las aventuras que nos esperan, con los lugares que vamos a conocer, con las experiencias que vamos a compartir. Pero sobre todo, sueño con lo simple: con despertarme a tu lado, con preparar el desayuno juntos, con ver películas acurrucados, con construir una vida donde cada día sea una nueva oportunidad de amarnos más.

Eres mi cómplice, mi confidente, mi mejor amiga, mi amor verdadero. Eres esa persona con la que quiero compartir mis logros y mis fracasos, mis alegrías y mis tristezas, mis sueños y mis miedos. Eres mi persona, y no hay nada en este mundo que pueda cambiar eso.

Faltan cada vez menos viernes para estar juntos, mi amor. Y cada uno de ellos nos acerca más a ese abrazo que va a durar lo que todos estos días de espera. Ese beso que va a saber a todos los "te extraño" que no pudimos decirnos en persona. Ese momento en que finalmente vamos a estar donde debemos estar: juntos.

Te amo más de lo que las palabras pueden expresar, más de lo que el tiempo puede medir, más de lo que la distancia puede separar.

Eternamente tuyo,
Tu amor juanjito💖""",
            fechaDesbloqueo = Calendar.getInstance().apply {
                set(2025, Calendar.DECEMBER, 19, 0, 0, 0)
            }
        ),

        Mensaje(
            titulo = "Tercer Mensaje: Lo Que Significas Para Mí",
            contenido = """Mi princesa hermosa,
                
Estamos en la recta final, mi amor. Ya queda tan poco para vernos que puedo casi sentir la emoción recorriendo cada parte de mi ser. Pero hoy quiero tomarme un momento para decirte algo que llevo pensando mucho últimamente: quiero que sepas exactamente lo que significas para mí.

Tú no eres simplemente mi novia o mi pareja. Eres mucho más que eso. Eres mi hogar, ese lugar donde siempre quiero volver sin importar dónde esté. Eres mi paz en medio del caos, esa voz que calma mi ansiedad y mis miedos. Eres mi felicidad, la razón por la que sonrío sin darme cuenta cuando pienso en ti.

Antes de conocerte, yo era una persona diferente. Vivía mi vida sin realmente entender lo que significaba amar de verdad. Y entonces llegaste tú, como una tormenta hermosa que revolucionó todo lo que conocía, que cambió mis prioridades, que me hizo ver el mundo con otros ojos. Me enseñaste que el amor verdadero no es solo una emoción pasajera, sino una decisión diaria de elegir a esa persona una y otra vez.

Has visto mis mejores versiones y también las peores. Has estado ahí cuando he alcanzado mis metas y cuando he fallado miserablemente. Me has visto vulnerable, roto, imperfecto, y aun así has elegido quedarte. Has visto mis inseguridades, mis defectos, mis errores, y en lugar de juzgarme, me has amado más fuerte. Eso es algo que no tiene precio, mi amor. Eso es algo que trasciende cualquier gesto romántico o palabra bonita.

Quiero que sepas que admiro tanto de ti. Admiro tu fortaleza, esa capacidad que tienes de enfrentar la vida con valentía incluso cuando las cosas se ponen difíciles. Admiro tu bondad, la forma en que tratas a las personas con tanto cariño y empatía. Admiro tu inteligencia, cómo puedes mantener conversaciones profundas sobre cualquier tema. Admiro tu belleza, tanto la exterior que me quita el aliento, como la interior que me enamora cada día más.

Esta experiencia de estar separados me ha enseñado algo muy valioso: que el amor verdadero no se trata de la cantidad de tiempo que pasamos juntos, sino de la calidad de la conexión que compartimos. Podemos estar a kilómetros de distancia y aun así sentirme más cerca de ti que de cualquier otra persona en el mundo. Puedo no verte físicamente y aun así sentir tu presencia en cada aspecto de mi vida.

Eres mi inspiración, mi amor. Cuando me siento cansado o desanimado, pienso en ti y encuentro fuerzas para seguir adelante. Cuando logro algo importante, lo primero que quiero hacer es compartirlo contigo. Cuando estoy triste o preocupado, tu voz es el único consuelo que necesito. Has transformado mi vida de maneras que ni siquiera puedo explicar completamente.

Quiero construir un futuro contigo, mi amor. Quiero estar ahí en todos tus momentos importantes. Quiero ser tu apoyo cuando las cosas se pongan difíciles. Quiero celebrar contigo cada logro, cada alegría, cada pequeña victoria. Quiero envejecer a tu lado, creando memorias nuevas cada día, amándote más con cada año que pase.

Ya casi llegamos al final de esta espera, mi cielo. Ya casi puedo abrazarte, besarte, mirarte a los ojos y decirte todo esto en persona. Pero hasta entonces, quiero que estas palabras te acompañen y te recuerden que eres todo para mí. Absolutamente todo.

Te amo con una intensidad que a veces me asusta y me emociona al mismo tiempo. Te amo con un amor que no conoce límites ni condiciones. Te amo hoy, te amaré mañana, y te seguiré amando por el resto de mi vida.

Por siempre tuyo,
El hombre más afortunado del mundo (juanjito jsjs) 💝""",
            fechaDesbloqueo = Calendar.getInstance().apply {
                set(2025, Calendar.DECEMBER, 26, 0, 0, 0)
            }
        ),

        Mensaje(
            titulo = "Cuarto Mensaje: El Último Viernes Antes de Verte",
            contenido = """Mi amor, mi vida, mi todo,
                
¡VAMOOOOS! Este es el último mensaje antes de vernos. Ya solo faltan días, horas contadas para ese momento que hemos estado esperando con tanta ansiedad. Mi corazón late acelerado solo de pensarlo. Ya puedo imaginar ese instante en que nuestras miradas se encuentren, cuando finalmente pueda volver a tocarte, a sentir que todo está en su lugar.

Quiero que sepas que estos meses han sido los más desafiantes de mi vida, pero también los más reveladores. Me han enseñado cosas sobre nosotros, sobre mí mismo, sobre lo que realmente significa amar a alguien con todo tu ser. Me han mostrado que nuestro amor es más fuerte que cualquier obstáculo, más resistente que cualquier distancia, más profundo que cualquier dificultad.

Cada día que pasaba era un día menos para estar juntos, pero también era un día más de aprendizaje. Aprendí a apreciar las pequeñas cosas: un mensaje tuyo en medio del día, una foto compartida, una llamada sorpresa. Aprendí que el amor verdadero no necesita la presencia física constante para mantenerse vivo; se alimenta de la confianza, el respeto, la comunicación y el compromiso mutuo.

Esta experiencia me ha hecho amarte de formas que no sabía que eran posibles. Te he amado en la distancia, te he amado en la ausencia, te he amado cuando era difícil, te he amado cuando todo lo que quería era tenerte cerca. Y cada una de esas formas de amor me ha preparado para amarte mejor cuando estemos juntos de nuevo.

Ahora que finalmente se acerca el momento del reencuentro, siento tantas emociones que apenas puedo procesarlas. Emoción, alegría, nervios, felicidad... todo mezclado en una intensidad que hace que cada segundo se sienta eterno. Tengo tantas cosas planeadas para decirti, tantos abrazos guardados, tantos besos esperando, tanto amor acumulado que necesita ser expresado.

Pero más allá de todas las palabras bonitas y los gestos románticos, lo que más quiero es simplemente estar contigo. Estar a tu lado sin tener que preocuparme por conexiones de internet o diferencias horarias. Poder mirarte a los ojos sin una pantalla de por medio. Poder abrazarte sin tener que soltarte en unos minutos. Poder besarte sin que sea un adiós virtual.

Estos mensajes han sido mi forma de mantenerme cerca de ti durante estos viernes. Han sido como puentes que cruzan la distancia, como hilos invisibles que mantienen nuestros corazones conectados. Espero que cuando los hayas leído, hayas sentido aunque sea una fracción de todo el amor que siento por ti, porque es inmenso, infinito, incondicional.

Gracias por esperar, mi amor. Gracias por confiar en nosotros incluso cuando era difícil. Gracias por mantener viva la llama de nuestro amor a pesar de la distancia. Gracias por ser tú, con todo lo que eso implica. Gracias por elegirme día tras día, incluso cuando estábamos separados.

El próximo viernes ya no habrá mensaje, porque ya no hará falta. Estaremos juntos, creando nuevos recuerdos, escribiendo nuevas historias, viviendo el amor que hemos estado guardando todo este tiempo. Y te prometo que cada día que pase contigo, voy a demostrarte cuánto valió la pena esta espera.

Te veo muy, muy pronto, mi amor. Prepárate para el abrazo más largo de tu vida, para los besos más intensos, para el "te amo" más sincero que jamás hayas escuchado. Prepárate para ser amada como mereces, con todo mi corazón, con toda mi alma, con todo mi ser.

Estos han sido nuestros viernes de espera, pero vienen muchísimos más viernes de estar juntos. Y esos, mi amor, serán aún más especiales porque finalmente estaremos donde siempre debimos estar: uno al lado del otro.

Ya casi, mi cielo. Ya casi nos tenemos de nuevo.

Con todo el amor del universo,
Tu persona para siempre 💕✨

PD: El dia que comencemos clases, ahí estaré tempranito , contando cada segundo hasta verte. No olvides avisarme si tu mami esta ahi porque literalmente no puedo esperar ni un minuto más. Te amo infinitamente.""",
            fechaDesbloqueo = Calendar.getInstance().apply {
                set(2026, Calendar.JANUARY, 2, 0, 0, 0)
            }
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mensajes)

        supportActionBar?.hide()

        verificarMensajesDesbloqueados()

        val listView: ListView = findViewById(R.id.listViewMensajes)
        val adapter = MensajesAdapter(this, mensajes)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            if (mensajes[position].desbloqueado) {
                mostrarMensaje(mensajes[position])
            } else {
                mostrarMensajeBloqueado(mensajes[position])
            }
        }
    }

    private fun verificarMensajesDesbloqueados() {
        val ahora = Calendar.getInstance()
        mensajes.forEach { mensaje ->
            if (ahora.timeInMillis >= mensaje.fechaDesbloqueo.timeInMillis) {
                mensaje.desbloqueado = true
            }
        }
    }

    private fun mostrarMensaje(mensaje: Mensaje) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_mensaje, null)
        val tituloTextView = dialogView.findViewById<android.widget.TextView>(R.id.tituloMensaje)
        val contenidoTextView = dialogView.findViewById<android.widget.TextView>(R.id.contenidoMensaje)

        tituloTextView.text = mensaje.titulo
        contenidoTextView.text = mensaje.contenido

        AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton("Cerrar") { dialog, _ -> dialog.dismiss() }
            .create()
            .show()
    }

    private fun mostrarMensajeBloqueado(mensaje: Mensaje) {
        val formato = SimpleDateFormat("dd 'de' MMMM 'de' yyyy", Locale("es", "ES"))
        val fecha = formato.format(mensaje.fechaDesbloqueo.time)

        AlertDialog.Builder(this)
            .setTitle("🔒 Mensaje Bloqueado")
            .setMessage("Este mensaje se desbloqueará el:\n$fecha")
            .setPositiveButton("Entendido") { dialog, _ -> dialog.dismiss() }
            .create()
            .show()
    }
}