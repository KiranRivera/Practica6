package mx.edu.itesca.practica6

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SeatSelection : AppCompatActivity() {

    private var selectedSeat: String? = null
    private lateinit var occupiedSeats: ArrayList<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_seat_selection)

        val title: TextView = findViewById(R.id.titleSeats)
        var posMovie = -1

        val bundle = intent.extras
        if (bundle != null) {
            title.text = bundle.getString("name")
            posMovie = bundle.getInt("id")
            occupiedSeats = bundle.getStringArrayList("occupiedSeats") ?: arrayListOf()
        } else {
            occupiedSeats = arrayListOf()
        }

        val confirm: Button = findViewById(R.id.confirm)

        val rows = listOf<RadioGroup>(
            findViewById(R.id.row1),
            findViewById(R.id.row2),
            findViewById(R.id.row3),
            findViewById(R.id.row4)
        )

        // Deshabilitar los asientos ocupados
        for (row in rows) {
            for (i in 0 until row.childCount) {
                val rb = row.getChildAt(i) as android.widget.RadioButton
                if (occupiedSeats.contains(rb.text.toString())) {
                    rb.isEnabled = false
                    rb.background = getDrawable(R.drawable.radio_disabled)
                }
            }
        }

        // Listener para selección
        for (row in rows) {
            row.setOnCheckedChangeListener { group, checkedId ->
                if (checkedId > -1) {
                    rows.filter { it != group }.forEach { it.clearCheck() }
                    val radioButton = group.findViewById<android.widget.RadioButton>(checkedId)
                    selectedSeat = radioButton?.text?.toString()
                }
            }
        }

        confirm.setOnClickListener {
            if (selectedSeat != null) {
                Toast.makeText(this, "Seat $selectedSeat reserved. Enjoy the movie! :D", Toast.LENGTH_LONG).show()
                val resultIntent = Intent()
                resultIntent.putExtra("selectedSeat", selectedSeat)
                setResult(RESULT_OK, resultIntent)
                finish()
            } else {
                Toast.makeText(this, "Please select a seat first", Toast.LENGTH_SHORT).show()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
