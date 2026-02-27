package mx.edu.itesca.practica6

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ImageView
import android.widget.TextView

class Detalle_Pelicula : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_pelicula)

        val imagen : ImageView = findViewById(R.id.iv_pelicula_imagen)
        val nombre : TextView = findViewById(R.id.tv_pelicula_nombre)
        val desc : TextView = findViewById(R.id.tv_pelicula_desc)

        val bundle = intent.extras

        if(bundle != null) {
            imagen.setImageResource(bundle.getInt("header"))
            nombre.setText(bundle.getString("titulo"))
            desc.setText(bundle.getString("sinopsis"))
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}