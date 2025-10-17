package com.example.perfumeriacarlos.catalog

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.perfumeriacarlos.data.Perfume
import com.example.perfumeriacarlos.data.PerfumeRepository
import com.example.perfumeriacarlos.databinding.ActivityCatalogBinding
import com.example.perfumeriacarlos.legacy.DetailActivity

class CatalogActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCatalogBinding
    private val adapter = PerfumeAdapter { openDetail(it) }
    private val perfumes = PerfumeRepository.getAll()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCatalogBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
        setupFilters()
    }

    private fun setupRecycler() {
        binding.recyclerCatalog.layoutManager = LinearLayoutManager(this)
        binding.recyclerCatalog.adapter = adapter
        adapter.submitList(perfumes)
        updateEmptyState(perfumes)
    }

    private fun setupFilters() {
        binding.chipGroupFilters.setOnCheckedStateChangeListener { _, checkedIds ->
            val filtered = when (checkedIds.firstOrNull()) {
                binding.chipFilterFeminine.id -> perfumes.filter { it.audience == Perfume.Audience.FEMININE }
                binding.chipFilterMasculine.id -> perfumes.filter { it.audience == Perfume.Audience.MASCULINE }
                binding.chipFilterUnisex.id -> perfumes.filter { it.audience == Perfume.Audience.UNISEX }
                else -> perfumes
            }
            adapter.submitList(filtered)
            updateEmptyState(filtered)
        }

        binding.chipGroupFilters.check(binding.chipFilterAll.id)
    }

    private fun updateEmptyState(current: List<Perfume>) {
        binding.textEmptyCatalog.visibility = if (current.isEmpty()) View.VISIBLE else View.GONE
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
