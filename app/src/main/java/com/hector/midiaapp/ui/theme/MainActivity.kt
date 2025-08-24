package com.hector.midiaapp.ui.theme

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.snackbar.Snackbar
import com.hector.midiaapp.ui.theme.MainActivity2
import com.hector.midiaapp.R
import com.hector.midiaapp.databinding.ActivityMainBinding
import com.hector.midiaapp.viewmodel.MainViewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel.estado.observe(this){
            binding.tvEstado.text = it
        }
        viewModel.actualizarEstado("onCreate")

        //Evento UI

        binding.btnToast.setOnClickListener {
            Toast.makeText(this, "este es un Toast", Toast.LENGTH_SHORT).show()

        }
        binding.btnSnackbar.setOnClickListener {
            Snackbar.make(binding.root,"este es un Snackbar", Snackbar.LENGTH_LONG).show()
        }

        binding.btnDialog.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("confirmacion")
                .setMessage("¿quieres continuar con este recordatorio")
                .setPositiveButton("si") {_,_->
                    Toast.makeText(this,"confirmacion", Toast.LENGTH_SHORT).show()
                }
                .setNegativeButton("No",null)
                .show()
            true

        }
        //navegacion con BottonNavigation
        binding.bottomNav.setOnItemSelectedListener { item->
            when(item.itemId){
                R.id.nav_home ->{
                    Snackbar.make(binding.root,"estas en inicio",
                        Snackbar.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_recordatorios ->{
                    startActivity(Intent(this, MainActivity2::class.java))
                    true
                }
                else -> false

            }

        }
    }

    override fun onStart() {
        super.onStart()
        viewModel.actualizarEstado("onStart")
    }

    override fun onResume() {
        super.onResume()
        viewModel.actualizarEstado("onResume")
    }

    override fun onPause() {
        super.onPause()
        viewModel.actualizarEstado("onPause")
    }

    override fun onStop() {
        super.onStop()
        viewModel.actualizarEstado("onStop")
    }
    override fun onDestroy() {
        super.onDestroy()
        viewModel.actualizarEstado("onDestroy")
    }
}