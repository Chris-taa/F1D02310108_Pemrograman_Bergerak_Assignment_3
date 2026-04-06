package com.example.nusapersona

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        try {
            val etNama = findViewById<EditText>(R.id.etNama)
            val etNim = findViewById<EditText>(R.id.etNim)
            val spinnerProdi = findViewById<Spinner>(R.id.spinnerProdi)
            val rgGender = findViewById<RadioGroup>(R.id.rgGender)
            val cbCoding = findViewById<CheckBox>(R.id.cbCoding)
            val cbBadminton = findViewById<CheckBox>(R.id.cbBadminton)
            val cbMembaca = findViewById<CheckBox>(R.id.cbMembaca)
            val btnSubmit = findViewById<Button>(R.id.btnSubmit)

            btnSubmit.setOnClickListener {
                val nama = etNama.text.toString().trim()
                val nim = etNim.text.toString().trim()

                // Validasi: Nama & NIM tidak boleh kosong
                if (nama.isEmpty()) {
                    etNama.error = "Nama harus diisi!"
                    return@setOnClickListener
                }
                if (nim.isEmpty()) {
                    etNim.error = "NIM harus diisi!"
                    return@setOnClickListener
                }

                val prodi = spinnerProdi.selectedItem.toString()
                val selectedGenderId = rgGender.checkedRadioButtonId
                val gender = if (selectedGenderId != -1) {
                    findViewById<RadioButton>(selectedGenderId).text.toString()
                } else {
                    "Tidak memilih"
                }

                val hobiList = mutableListOf<String>()
                if (cbCoding.isChecked) hobiList.add("Ngoding")
                if (cbBadminton.isChecked) hobiList.add("Bulutangkis")
                if (cbMembaca.isChecked) hobiList.add("Membaca Novel/Manhwa")

                val hobi = if (hobiList.isNotEmpty()) hobiList.joinToString(", ") else "Tidak ada"

                val userProfile = UserProfile(nama, nim, prodi, gender, hobi)
                val intent = Intent(this, ProfileActivity::class.java)
                intent.putExtra("EXTRA_USER", userProfile)
                startActivity(intent)
            }
        } catch (e: Exception) {
            Toast.makeText(this, "Error saat memuat UI: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}