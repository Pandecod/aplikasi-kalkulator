package com.pande.kalkulator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ambil referensi dari komponen XML
        val edtBilanganSatu = findViewById<EditText>(R.id.edtBilanganSatu)
        val edtBilanganDua = findViewById<EditText>(R.id.edtBilanganDua)

        val btnTambah = findViewById<Button>(R.id.btnTambah)
        val btnKurang = findViewById<Button>(R.id.btnKurang)
        val btnKali = findViewById<Button>(R.id.btnKali)
        val btnBagi = findViewById<Button>(R.id.btnBagi)

        // Penjumlahan
        btnTambah.setOnClickListener {
            val (num1, num2) = getInputNumbers(edtBilanganSatu, edtBilanganDua)
            if (num1 != null && num2 != null) {
                val hasil = num1 + num2
                showToast("Hasil Penjumlahan: $hasil")
            }
        }

        // Pengurangan
        btnKurang.setOnClickListener {
            val (num1, num2) = getInputNumbers(edtBilanganSatu, edtBilanganDua)
            if (num1 != null && num2 != null) {
                val hasil = num1 - num2
                showToast("Hasil Pengurangan: $hasil")
            }
        }

        // Perkalian
        btnKali.setOnClickListener {
            val (num1, num2) = getInputNumbers(edtBilanganSatu, edtBilanganDua)
            if (num1 != null && num2 != null) {
                val hasil = num1 * num2
                showToast("Hasil Perkalian: $hasil")
            }
        }

        // Pembagian
        btnBagi.setOnClickListener {
            val (num1, num2) = getInputNumbers(edtBilanganSatu, edtBilanganDua)
            if (num1 != null && num2 != null) {
                if (num2 != 0.0) {
                    val hasil = num1 / num2
                    showToast("Hasil Pembagian: $hasil")
                } else {
                    showToast("Tidak bisa dibagi dengan nol!")
                }
            }
        }
    }

    // Fungsi bantu untuk mengambil dan memvalidasi input
    private fun getInputNumbers(edt1: EditText, edt2: EditText): Pair<Double?, Double?> {
        val num1 = edt1.text.toString().toDoubleOrNull()
        val num2 = edt2.text.toString().toDoubleOrNull()

        if (num1 == null || num2 == null) {
            showToast("Masukkan dua angka yang valid!")
        }

        return Pair(num1, num2)
    }

    // Fungsi bantu untuk menampilkan Toast
    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
