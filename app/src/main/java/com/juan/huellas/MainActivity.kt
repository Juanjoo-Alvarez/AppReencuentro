package com.juan.huellas

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    // Referencias a los TextViews de la cuenta regresiva
    private lateinit var diasTextView: TextView
    private lateinit var horasTextView: TextView
    private lateinit var minutosTextView: TextView
    private lateinit var segundosTextView: TextView

    // Handler para actualizar cada segundo
    private val handler = Handler(Looper.getMainLooper())
    private lateinit var runnable: Runnable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ocultar la barra superior
        supportActionBar?.hide()

        // Conectar las vistas con el código
        inicializarVistas()

        // Configurar los botones
        configurarBotones()

        // Iniciar la cuenta regresiva
        iniciarCuentaRegresiva()
    }

    private fun inicializarVistas() {
        diasTextView = findViewById(R.id.diasTextView)
        horasTextView = findViewById(R.id.horasTextView)
        minutosTextView = findViewById(R.id.minutosTextView)
        segundosTextView = findViewById(R.id.segundosTextView)
    }

    private fun configurarBotones() {
        val btnGaleria: Button = findViewById(R.id.btnGaleria)
        val btnMensajes: Button = findViewById(R.id.btnMensajes)
        val btnRazones: Button = findViewById(R.id.btnRazones)


        btnGaleria.setOnClickListener {
            val intent = Intent(this, GaleriaActivity::class.java)
            startActivity(intent)
        }

        btnMensajes.setOnClickListener {
            val intent = Intent(this, MensajesActivity::class.java)
            startActivity(intent)
        }

        btnRazones.setOnClickListener {
            val intent = Intent(this, RazonesActivity::class.java)
            startActivity(intent)
        }
    }

    private fun iniciarCuentaRegresiva() {
        runnable = object : Runnable {
            override fun run() {
                actualizarCuentaRegresiva()
                // Ejecutar cada 1 segundo (1000 milisegundos)
                handler.postDelayed(this, 1000)
            }
        }
        // Iniciar inmediatamente
        handler.post(runnable)
    }

    private fun actualizarCuentaRegresiva() {
        // Fecha objetivo: 5 de enero 2026, 7:00 AM
        val fechaObjetivo = Calendar.getInstance().apply {
            set(Calendar.YEAR, 2026)
            set(Calendar.MONTH, Calendar.JANUARY)  // Enero = 0
            set(Calendar.DAY_OF_MONTH, 5)
            set(Calendar.HOUR_OF_DAY, 7)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }

        // Fecha actual
        val ahora = Calendar.getInstance()

        // Calcular la diferencia en milisegundos
        val diferencia = fechaObjetivo.timeInMillis - ahora.timeInMillis

        if (diferencia > 0) {
            // Convertir milisegundos a días, horas, minutos, segundos
            val dias = TimeUnit.MILLISECONDS.toDays(diferencia)
            val horas = TimeUnit.MILLISECONDS.toHours(diferencia) % 24
            val minutos = TimeUnit.MILLISECONDS.toMinutes(diferencia) % 60
            val segundos = TimeUnit.MILLISECONDS.toSeconds(diferencia) % 60

            // Actualizar los TextViews
            diasTextView.text = String.format("%03d", dias)
            horasTextView.text = String.format("%02d", horas)
            minutosTextView.text = String.format("%02d", minutos)
            segundosTextView.text = String.format("%02d", segundos)
        } else {
            // Ya llegó la fecha
            diasTextView.text = "000"
            horasTextView.text = "00"
            minutosTextView.text = "00"
            segundosTextView.text = "00"

            // Detener la cuenta regresiva
            handler.removeCallbacks(runnable)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // Detener la cuenta regresiva cuando se cierre la app
        handler.removeCallbacks(runnable)
    }
}