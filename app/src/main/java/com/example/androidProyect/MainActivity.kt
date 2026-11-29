package com.example.androidProyect

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.text.InputType
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidProyect.Juegos.JuegoActivity
import com.example.androidProyect.datos.ListaConsolas

class MainActivity : AppCompatActivity() {

    // 5- LISTA ELEMENTOS (CONSOLAS)
    companion object { //Creamos un bloque y dentro definimos lo que queremos que sea static
        val listaConsolas = ListaConsolas()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        listaConsolas.poblar()
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val botonCalculadora = findViewById<ImageButton>(R.id.bCalculadora)
        botonCalculadora.setOnClickListener {
            val intent = Intent(this, CalculadoraActivity::class.java)
            startActivity(intent)
        }

        findViewById<ImageButton>(R.id.bConversor).setOnClickListener {
            val intent = Intent(this, ConversorActivity::class.java)
            startActivity(intent)
        }

        findViewById<ImageButton>(R.id.bJuegos).setOnClickListener {
            val intent = Intent(this, JuegoActivity::class.java)
            startActivity(intent)
        }

        findViewById<ImageButton>(R.id.bLista).setOnClickListener {
            val intent = Intent(this, ListaActivity::class.java)
            startActivity(intent)
        }

        findViewById<ImageButton>(R.id.bIrConsola).setOnClickListener {
            dialogoElegir()
        }

    }

    fun dialogoElegir() {
        val entrada = EditText(this)

        entrada.inputType = InputType.TYPE_CLASS_NUMBER
        entrada.hint = "Número de consola"

        val dialogo = AlertDialog.Builder(this) //AlertDialog tiene una subclase que te construye un dialogo de alerta
            .setTitle("Introduce un número para elegir la consola")
            .setView(entrada) //Todos los elementos se llaman "View"
            .setNegativeButton("Cancelar", null)
            .setPositiveButton("Buscar") { dialog, whichButton -> //diaglog (p0) y whichButton(p1) son parametros vacios
                val num = entrada.text.toString().toInt()

                val intent = Intent(this, ConsolaActivity::class.java)
                intent.putExtra("numero consola", num)
                startActivity(intent)
            }
            .show()

        dialogo.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(Color.parseColor("#D04141"))
        dialogo.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(Color.parseColor("#D04141"))

    }

}