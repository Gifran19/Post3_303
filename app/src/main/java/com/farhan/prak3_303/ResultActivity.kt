package com.farhan.prak3_303

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.farhan.prak3_303.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nama = intent.getStringExtra(DATA_NAMA)
        val username = intent.getStringExtra(DATA_USERNAME)
        val usia = intent.getStringExtra(DATA_USIA)
        val email = intent.getStringExtra(DATA_EMAIL)
        val password = intent.getStringExtra(DATA_PASSWORD)
        val jk = intent.getStringExtra(DATA_JK)

        val hiddenPassword = password?.map { '*' }?.joinToString("") ?: ""

        binding.apply {
            tampilNama.text = nama
            tampilUsername.text = username
            tampilUsia.text = usia
            tampilEmail.text = email
            tampilPassword.text = hiddenPassword
            tampilJenisKelamin.text = jk
        }
    }

    companion object {
        const val DATA_NAMA = "data_nama"
        const val DATA_USERNAME = "data_username"
        const val DATA_USIA = "data_usia"
        const val DATA_EMAIL = "data_email"
        const val DATA_PASSWORD = "data_password"
        const val DATA_JK = "data_jk"
    }
}
