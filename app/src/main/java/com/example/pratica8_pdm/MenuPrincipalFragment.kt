package com.example.pratica8_pdm

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment // Use androidx version
import androidx.fragment.app.commit // Required for the .commit {} block extension

class MenuPrincipalFragment : AppCompatActivity() {

    private fun trocarFragment(fragment: Fragment) {
        supportFragmentManager.commit {
            setReorderingAllowed(true)
            replace(R.id.fragment_container, fragment)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        if (savedInstanceState == null) {
            return
        }

        val btnPerfil = findViewById<Button>(R.id.btn_perfil)
        val btnSeg = findViewById<Button>(R.id.btn_seg)
        val btnNot = findViewById<Button>(R.id.btn_not)

        btnPerfil.setOnClickListener { trocarFragment(PerfilFragment()) }
        btnSeg.setOnClickListener { trocarFragment(PerfilFragment()) }
        btnNot.setOnClickListener { trocarFragment(NotificacoesFragment()) }
    }
}
