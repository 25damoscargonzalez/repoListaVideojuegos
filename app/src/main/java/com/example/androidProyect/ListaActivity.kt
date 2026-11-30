package com.example.androidProyect

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.androidProyect.ConsolaActivity.Companion.NUMERO_CONS
import com.example.androidProyect.vista.AdaptadorLista

lateinit var adaptador: AdaptadorLista

class ListaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lista)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val barra = findViewById<Toolbar>(R.id.toolbar_lista)
        setSupportActionBar(barra)  //IMPORTANTE DECLARAR LA BARRA

        val recycler = findViewById<RecyclerView>(R.id.lista)
        adaptador = AdaptadorLista(this)
        recycler.adapter = adaptador
        val layout = LinearLayoutManager(this)
        recycler.layoutManager = layout

    }

    override fun onResume() {
        super.onResume()
        adaptador.notifyDataSetChanged()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_vista_lista, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        Log.d("MENU", "PULSADO EL $item")

        val idBoton = item.itemId
        return when (idBoton) {
            R.id.boton_menu_anadir -> {
                val intent = Intent(this, AnadirActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }

    }


}