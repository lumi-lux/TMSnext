package com.example.tmsnext

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnShowSnackbar = findViewById<Button>(R.id.btnShowSnackbar)

        btnShowSnackbar.setOnClickListener { view ->
            showSnackbar(view)
        }
    }
    private fun showSnackbar(view: View) {
        Snackbar.make(view, "Действие выполнено", Snackbar.LENGTH_LONG)
            .setAction("Отмена") {
                Snackbar.make(view, "Действие отменено", Snackbar.LENGTH_SHORT).show()
            }
            .show()
    }
}