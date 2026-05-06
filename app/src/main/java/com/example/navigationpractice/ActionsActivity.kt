package com.example.navigationpractice

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.navigationpractice.databinding.ActivityActionsBinding

class ActionsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityActionsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityActionsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnWriteLog.setOnClickListener {
            Log.d("ActionsActivity", "Test message for LogCat")
        }

        binding.btnShowToast.setOnClickListener {
            Toast.makeText(this, "Hello from Actions Activity", Toast.LENGTH_SHORT).show()
        }

        binding.btnWriteEdittext.setOnClickListener {
            binding.editTextAction.setText("Hello professor")
        }

        binding.btnBackToFirstActivity.setOnClickListener {
            // Cierra esta actividad y regresa a la pantalla que la llamó (MainActivity con el FirstFragment)
            finish()
        }
    }
}