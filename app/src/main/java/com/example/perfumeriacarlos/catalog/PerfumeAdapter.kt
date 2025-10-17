package com.example.perfumeriacarlos.catalog

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.perfumeriacarlos.data.Perfume
import com.example.perfumeriacarlos.databinding.ItemPerfumeBinding

class PerfumeAdapter(
    private val onItemClick: (Perfume) -> Unit
) : RecyclerView.Adapter<PerfumeAdapter.PerfumeViewHolder>() {

    private val items = mutableListOf<Perfume>()

    fun submitList(newItems: List<Perfume>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PerfumeViewHolder {
        val binding = ItemPerfumeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PerfumeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PerfumeViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    inner class PerfumeViewHolder(
        private val binding: ItemPerfumeBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(perfume: Perfume) {
            binding.textPerfumeName.text = perfume.name
            binding.textPerfumePrice.text = binding.root.context.getString(
                com.example.perfumeriacarlos.R.string.catalog_card_price,
                perfume.price,
                perfume.audience.toLocalizedLabel(binding.root.context)
            )
            binding.textPerfumeNotes.text = binding.root.context.getString(
                com.example.perfumeriacarlos.R.string.catalog_card_notes,
                perfume.notes
            )
            binding.root.setOnClickListener { onItemClick(perfume) }
        }
    }
}

private fun Perfume.Audience.toLocalizedLabel(context: Context): String {
    return when (this) {
        Perfume.Audience.FEMININE -> context.getString(com.example.perfumeriacarlos.R.string.catalog_filter_feminine)
        Perfume.Audience.MASCULINE -> context.getString(com.example.perfumeriacarlos.R.string.catalog_filter_masculine)
        Perfume.Audience.UNISEX -> context.getString(com.example.perfumeriacarlos.R.string.catalog_filter_unisex)
    }
}
