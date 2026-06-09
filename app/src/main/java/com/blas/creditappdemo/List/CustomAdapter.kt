package com.blas.creditappdemo.list

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.blas.creditappdemo.databinding.TextRowItemBinding

// TAMBAHAN: Parameter onItemClick di dalam konstruktor adapter
class CustomAdapter(
    private val dataSet: Array<String>,
    private val onItemClick: (String) -> Unit
) : RecyclerView.Adapter<CustomAdapter.ViewHolder>() {

    class ViewHolder(val binding: TextRowItemBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(viewGroup: ViewGroup, viewType: Int): ViewHolder {
        val binding = TextRowItemBinding.inflate(
            LayoutInflater.from(viewGroup.context),
            viewGroup,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
        val itemText = dataSet[position]
        viewHolder.binding.textView.text = itemText

        viewHolder.itemView.setOnClickListener {
            onItemClick(itemText)
        }
    }

    override fun getItemCount() = dataSet.size
}