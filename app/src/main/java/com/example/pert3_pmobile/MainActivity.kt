package com.example.pert3_pmobile

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.pert3_pmobile.ResultActivity.Companion.DATA_EMAIL
import com.example.pert3_pmobile.ResultActivity.Companion.DATA_JK
import com.example.pert3_pmobile.ResultActivity.Companion.DATA_NAMA
import com.example.pert3_pmobile.ResultActivity.Companion.DATA_PASSWORD1
import com.example.pert3_pmobile.ResultActivity.Companion.DATA_PASSWORD2
import com.example.pert3_pmobile.ResultActivity.Companion.DATA_UMUR
import com.example.pert3_pmobile.ResultActivity.Companion.DATA_USN
import com.example.pert3_pmobile.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            btnSubmit.setOnClickListener {
                val nama = inputNama.text.toString()
                val usn = inputUSN.text.toString()
                val email = inputEmail.text.toString()
                val pass1Text = pass1.text.toString()
                val pass2Text = pass2.text.toString()
                val umurText = inputUmur.text.toString()

                if (nama.isEmpty() || usn.isEmpty() || email.isEmpty() ||
                    umurText.isEmpty() || pass1Text.isEmpty() || pass2Text.isEmpty()
                ) {
                    Toast.makeText(
                        this@MainActivity,
                        "Semua field harus diisi!",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                val umur: Int
                try {
                    umur = umurText.toInt()
                } catch (e: NumberFormatException) {
                    Toast.makeText(
                        this@MainActivity,
                        "Umur harus berupa angka!",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                if (pass1Text != pass2Text) {
                    Toast.makeText(
                        this@MainActivity,
                        "Password dan konfirmasi password tidak sama!",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                val jk = when {
                    rdb1.isChecked -> "Laki-laki"
                    rdb2.isChecked -> "Perempuan"
                    else -> "Tidak memilih"
                }

                val intent = Intent(this@MainActivity, ResultActivity::class.java)
                intent.putExtra(DATA_NAMA, nama)
                intent.putExtra(DATA_USN, usn)
                intent.putExtra(DATA_UMUR, umur)
                intent.putExtra(DATA_EMAIL, email)
                intent.putExtra(DATA_JK, jk)
                intent.putExtra(DATA_PASSWORD1, pass1Text)
                intent.putExtra(DATA_PASSWORD2, pass2Text)
                startActivity(intent)
            }
        }
    }
}
