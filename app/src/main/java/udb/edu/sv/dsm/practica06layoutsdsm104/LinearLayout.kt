package udb.edu.sv.dsm.practica06layoutsdsm104

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class LinearLayout : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_linear_layout)
    }

    fun finalizarActividad(view: View) { finish() }
}
