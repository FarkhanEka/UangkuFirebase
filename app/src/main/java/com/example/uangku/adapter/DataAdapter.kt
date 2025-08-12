package com.example.uangku.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.uangku.data.model.UangKu
import com.example.uangku.data.model.UangKuItem
import com.example.uangku.databinding.ItemListBinding

class DataAdapter(
    private val dataList: List<UangKuItem>,
    private val onItemClick: (UangKuItem) -> Unit, // ← ubah ini
    private val onDeleteClick: (String) -> Unit
) : RecyclerView.Adapter<DataAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemListBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: UangKuItem) {
            binding.tvDesc.text = item.desc
            binding.tvNominal.text = item.nominal.toString()

            binding.root.setOnClickListener {
                item.id?.let { onItemClick(item) }
            }

            binding.btnDelete.setOnClickListener {
                item.id?.let { onDeleteClick(it) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount() = dataList.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(dataList[position])
    }
}


