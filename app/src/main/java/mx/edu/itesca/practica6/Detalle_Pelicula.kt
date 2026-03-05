package mx.edu.itesca.practica6

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Detalle_Pelicula : AppCompatActivity() {

    private lateinit var seatLeftText: TextView
    private var seatsAvailable = 20
    private val occupiedSeats = arrayListOf<String>() // lista de asientos ocupados

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_pelicula)

        val imagen: ImageView = findViewById(R.id.iv_pelicula_imagen)
        val nombre: TextView = findViewById(R.id.tv_pelicula_nombre)
        val desc: TextView = findViewById(R.id.tv_pelicula_desc)
        val button: Button = findViewById(R.id.buyTickets)
        seatLeftText = findViewById(R.id.seatLeft)

        val bundle = intent.extras
        if (bundle != null) {
            imagen.setImageResource(bundle.getInt("header"))
            nombre.text = bundle.getString("titulo")
            desc.text = bundle.getString("sinopsis")
        }

        updateSeatsText()

        button.setOnClickListener {
            val intent = Intent(this, SeatSelection::class.java)
            intent.putStringArrayListExtra("occupiedSeats", occupiedSeats)
            startActivityForResult(intent, 100)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun updateSeatsText() {
        seatLeftText.text = "$seatsAvailable seats available"
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 100 && resultCode == RESULT_OK) {
            val seat = data?.getStringExtra("selectedSeat")
            if (seat != null) {
                seatsAvailable--
                occupiedSeats.add(seat) // guardamos el asiento como ocupado
                seatLeftText.text = "You selected seat $seat. $seatsAvailable seats left"
            }
        }
    }
}
