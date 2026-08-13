package udb.edu.sv.dsm.practica06layoutsdsm104

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class FrameLayout : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_frame_layout)
    }

    fun onClickFrame(view: View) { finish() }
}
