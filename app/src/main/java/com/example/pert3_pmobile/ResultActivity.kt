package com.example.pert3_pmobile

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.pert3_pmobile.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari Intent
        val nama = intent.getStringExtra(DATA_NAMA)
        val usn = intent.getStringExtra(DATA_USN)
        val umur = intent.getIntExtra(DATA_UMUR, 0)
        val email = intent.getStringExtra(DATA_EMAIL)
        val jk = intent.getStringExtra(DATA_JK)
        val pass1 = intent.getStringExtra(DATA_PASSWORD1)
        val pass2 = intent.getStringExtra(DATA_PASSWORD2)

        // Tampilkan ke TextView
        binding.apply {
            tampilNama.text = "Nama: $nama"
            tampilUsername.text = "Username: $usn"
            tampilUmur.text = "Umur: $umur"
            tampilEmail.text = "Email: $email"
            tampilJenisKelamin.text = "Jenis Kelamin: $jk"
            tampilPassword.text = "Password: $pass1"
        }
    }

    companion object {
        const val DATA_NAMA = "data_nama"
        const val DATA_USN = "data_usn"
        const val DATA_UMUR = "data_umur"
        const val DATA_EMAIL = "data_email"
        const val DATA_JK = "data_jk"
        const val DATA_PASSWORD1 = "data_pw1"
        const val DATA_PASSWORD2 = "data_pw2"
    }
}
