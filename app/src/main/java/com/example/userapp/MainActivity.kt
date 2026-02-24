package com.example.userapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        supportActionBar?.hide()

        val inputNama = findViewById<TextInputEditText>(R.id.txtNama)
        val inputUmur = findViewById<TextInputEditText>(R.id.txtUmur)
        val btnSimpan = findViewById<Button>(R.id.btn_simpan)

        val hasilNama = findViewById<TextView>(R.id.txt_hasil_nama)
        val hasilUmur = findViewById<TextView>(R.id.txt_hasil_umur)
        val hasilStatus = findViewById<TextView>(R.id.txt_status)

        btnSimpan.setOnClickListener {
            val nama = inputNama.text.toString().trim()
            val umurString = inputUmur.text.toString().trim()

            if (nama.isNotEmpty() && umurString.isNotEmpty()){
                val umurInt = umurString.toInt()
                val status = if (umurInt >= 18) "Dewasa" else "Anak-anak"

                hasilNama.text = "Nama : $nama"
                hasilUmur.text = "Umur : $umurString"
                hasilStatus.text = "Status : $status"

                // Bersihkan inputan
                inputNama.text?.clear()
                inputUmur.text?.clear()

                // Hilangkan fokus kursor agar tidak menumpuk di UI
                inputNama.clearFocus()
                inputUmur.clearFocus()

            } else {
                if (nama.isEmpty()) inputNama.error = "Nama harus diisi!"
                if (umurString.isEmpty()) inputUmur.error = "Umur harus diisi!"
            }
        }
    }
}