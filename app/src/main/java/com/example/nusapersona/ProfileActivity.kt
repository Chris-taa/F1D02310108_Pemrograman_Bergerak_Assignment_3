package com.example.nusapersona

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvHeaderName = findViewById<TextView>(R.id.tvTitleProfil)
        val tvNim = findViewById<TextView>(R.id.tvProfilNim)
        val tvProdi = findViewById<TextView>(R.id.tvProfilProdi)
        val tvGender = findViewById<TextView>(R.id.tvProfilGender)
        val tvHobi = findViewById<TextView>(R.id.tvProfilHobi)
        val btnKembali = findViewById<Button>(R.id.btnKembali)

        val userProfile = intent.getParcelableExtra<UserProfile>("EXTRA_USER")

        userProfile?.let {
            tvHeaderName.text = it.fullName
            tvNim.text = it.nim
            tvProdi.text = it.studyProgram
            tvGender.text = it.gender
            tvHobi.text = it.hobbies
        }

        btnKembali.setOnClickListener {
            finish()
        }
    }
}