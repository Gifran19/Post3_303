package com.farhan.prak3_303

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.farhan.prak3_303.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            btnSubmit.setOnClickListener {
                val nama = isinama.text.toString().trim()
                val username = usernameInput.text.toString().trim()
                val age = ageInput.text.toString().trim()
                val email = emailInput.text.toString().trim()
                val password = passwordInput.text.toString()
                val confirmPassword = confirmPasswordInput.text.toString()

                if (nama.isEmpty()) {
                    isinama.error = "Nama tidak boleh kosong!"
                    isinama.requestFocus()
                    return@setOnClickListener
                }
                if (username.isEmpty()) {
                    usernameInput.error = "Username tidak boleh kosong!"
                    usernameInput.requestFocus()
                    return@setOnClickListener
                }
                if (age.isEmpty()) {
                    ageInput.error = "Usia tidak boleh kosong!"
                    ageInput.requestFocus()
                    return@setOnClickListener
                }
                if (!age.matches("\\d+".toRegex())) {
                    ageInput.error = "Usia harus berupa angka!"
                    ageInput.requestFocus()
                    return@setOnClickListener
                }
                if (email.isEmpty()) {
                    emailInput.error = "Email tidak boleh kosong!"
                    emailInput.requestFocus()
                    return@setOnClickListener
                }
                if (password.isEmpty()) {
                    passwordInput.error = "Password tidak boleh kosong!"
                    passwordInput.requestFocus()
                    return@setOnClickListener
                }
                if (confirmPassword.isEmpty()) {
                    confirmPasswordInput.error = "Konfirmasi password harus diisi!"
                    confirmPasswordInput.requestFocus()
                    return@setOnClickListener
                }

                if (password != confirmPassword) {
                    passwordErrorMessage.visibility = View.VISIBLE
                    confirmPasswordInput.error = "Password dan Konfirmasi tidak cocok!"
                    confirmPasswordInput.requestFocus()
                    return@setOnClickListener
                } else {
                    passwordErrorMessage.visibility = View.GONE
                    confirmPasswordInput.error = null
                }

                val jk = when {
                    rdb1.isChecked -> "Laki-laki"
                    rdb2.isChecked -> "Perempuan"
                    else -> "Tidak memilih"
                }

                val intent = Intent(this@MainActivity, ResultActivity::class.java)
                intent.putExtra(ResultActivity.DATA_NAMA, nama)
                intent.putExtra(ResultActivity.DATA_USERNAME, username)
                intent.putExtra(ResultActivity.DATA_USIA, "$age tahun")
                intent.putExtra(ResultActivity.DATA_EMAIL, email)
                intent.putExtra(ResultActivity.DATA_PASSWORD, password)
                intent.putExtra(ResultActivity.DATA_JK, jk)

                startActivity(intent)
            }
        }
    }
}
