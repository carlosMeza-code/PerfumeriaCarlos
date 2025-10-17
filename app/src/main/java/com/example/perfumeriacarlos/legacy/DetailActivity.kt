package com.example.perfumeriacarlos.legacy

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.perfumeriacarlos.R
import com.example.perfumeriacarlos.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra(EXTRA_NAME).orEmpty()
        val family = intent.getStringExtra(EXTRA_FAMILY).orEmpty()
        val notes = intent.getStringExtra(EXTRA_NOTES).orEmpty()
        val price = intent.getStringExtra(EXTRA_PRICE).orEmpty()

        binding.textDetailName.text = name
        binding.textDetailFamily.text = getString(R.string.detail_family, family)
        binding.textDetailNotes.text = getString(R.string.detail_notes, notes)
        binding.textDetailPrice.text = getString(R.string.detail_price, price)
    }

    companion object {
        const val EXTRA_NAME = "extra_name"
        const val EXTRA_FAMILY = "extra_family"
        const val EXTRA_NOTES = "extra_notes"
        const val EXTRA_PRICE = "extra_price"
    }
}
