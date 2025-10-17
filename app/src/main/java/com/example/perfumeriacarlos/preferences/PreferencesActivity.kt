package com.example.perfumeriacarlos.preferences

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.perfumeriacarlos.R
import com.example.perfumeriacarlos.databinding.ActivityPreferencesBinding

class PreferencesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPreferencesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPreferencesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupForm()
    }

    private fun setupForm() {
        binding.buttonSubmitForm.setOnClickListener {
            val name = binding.inputName.text?.toString().orEmpty()
            val email = binding.inputEmail.text?.toString().orEmpty()
            val notes = binding.inputNotes.text?.toString().orEmpty()

            val intensity = when (binding.radioGroupIntensity.checkedRadioButtonId) {
                binding.radioFresh.id -> binding.radioFresh.text
                binding.radioSweet.id -> binding.radioSweet.text
                binding.radioWoody.id -> binding.radioWoody.text
                else -> null
            }

            val interests = mutableListOf<String>()
            if (binding.checkboxNewsletter.isChecked) {
                interests.add(binding.checkboxNewsletter.text.toString())
            }
            if (binding.checkboxSamples.isChecked) {
                interests.add(binding.checkboxSamples.text.toString())
            }

            val summary = buildString {
                if (name.isNotBlank()) {
                    appendLine("Nombre: $name")
                }
                if (email.isNotBlank()) {
                    appendLine("Correo: $email")
                }
                if (!intensity.isNullOrBlank()) {
                    appendLine("Intensidad: $intensity")
                }
                if (interests.isNotEmpty()) {
                    appendLine("Intereses: ${interests.joinToString(", ")}")
                }
                if (notes.isNotBlank()) {
                    appendLine("Notas: $notes")
                }
            }

            binding.textFormResult.text = if (summary.isBlank()) {
                getString(R.string.form_result_placeholder)
            } else {
                summary.trim()
            }
        }
    }
}
