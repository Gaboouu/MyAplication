package udb.edu.sv.dsm.practica06layoutsdsm104

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class TableLayout : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_table_layout)
    }

    fun finalizarActividad(view: View) { finish() }
}
