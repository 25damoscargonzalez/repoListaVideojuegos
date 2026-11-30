package com.example.androidProyect

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RatingBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidProyect.datos.RepositorioSingleton
import com.example.androidProyect.modelo.Consola
import com.example.androidProyect.modelo.Empresa
import java.time.LocalDate

class AnadirActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_anadir)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nombre = findViewById<EditText>(R.id.txtNombre)
        val almacenamiento = findViewById<EditText>(R.id.txtAlmacenamiento)
        val fecha = findViewById<EditText>(R.id.txtFechaLanzamiento)
        val empresa = findViewById<EditText>(R.id.txtEmpresa)
        val opinion = findViewById<RatingBar>(R.id.txtOpinion)
        val descripcion = findViewById<EditText>(R.id.txtDescripcion)
        val lista = RepositorioSingleton.instance.listaConsolas

        findViewById<Button>(R.id.bGuardar).setOnClickListener {
            val consola = Consola(
                nombre = nombre.text.toString(),
                imagen = R.drawable.consola,
                almacenamiento = almacenamiento.text.toString().toFloat(),
                fechaLanzamiento = LocalDate.now(),   // provisional
                empresa = Empresa.Sony,               // provisional
                descripcion = descripcion.text.toString(),
                opinion = opinion.rating.toInt()
            )
            lista.nuevaConsola(p = consola)
            finish()
        }
    }

}