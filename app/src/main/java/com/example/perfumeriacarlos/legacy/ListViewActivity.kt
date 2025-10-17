package com.example.perfumeriacarlos.legacy

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.perfumeriacarlos.R
import com.example.perfumeriacarlos.data.Perfume
import com.example.perfumeriacarlos.data.PerfumeRepository
import com.example.perfumeriacarlos.databinding.ActivityListviewBinding

class ListViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityListviewBinding
    private lateinit var adapter: ArrayAdapter<Perfume>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityListviewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupList()
        setupButton()
    }

    private fun setupList() {
        val perfumes = PerfumeRepository.getAll()
        adapter = object : ArrayAdapter<Perfume>(
            this,
            android.R.layout.simple_list_item_2,
            android.R.id.text1,
            perfumes
        ) {
            override fun getView(position: Int, convertView: android.view.View?, parent: android.view.ViewGroup): android.view.View {
                val view = super.getView(position, convertView, parent)
                val perfume = getItem(position)
                val title = view.findViewById<android.widget.TextView>(android.R.id.text1)
                val subtitle = view.findViewById<android.widget.TextView>(android.R.id.text2)
                title.text = perfume?.name
                subtitle.text = perfume?.olfactoryFamily
                return view
            }
        }
        binding.listPerfumes.adapter = adapter
        binding.listPerfumes.setOnItemClickListener { _, _, position, _ ->
            val perfume = adapter.getItem(position) ?: return@setOnItemClickListener
            openDetail(perfume)
        }
    }

    private fun setupButton() {
        binding.buttonListRecommendation.setOnClickListener {
            Toast.makeText(this, R.string.list_toast_recommendation, Toast.LENGTH_SHORT).show()
        }
    }

    private fun openDetail(perfume: Perfume) {
        val intent = Intent(this, DetailActivity::class.java).apply {
            putExtra(DetailActivity.EXTRA_NAME, perfume.name)
            putExtra(DetailActivity.EXTRA_FAMILY, perfume.olfactoryFamily)
            putExtra(DetailActivity.EXTRA_NOTES, perfume.notes)
            putExtra(DetailActivity.EXTRA_PRICE, perfume.price)
        }
        startActivity(intent)
    }
}
