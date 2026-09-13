package com.example.zongapp.features.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.zongapp.data.models.DataUsage
import com.example.zongapp.databinding.ItemDataUsageBinding

class DataUsageAdapter(private var list: List<DataUsage>) : RecyclerView.Adapter<DataUsageAdapter.ViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        return ViewHolder(ItemDataUsageBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val item = list[position]
        with(holder.binding) {
            txtDate.text = item.date
            txtMobileData.text = "${item.mobileData} MB"
            txtWifiData.text = "${item.wifiData} MB"
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    fun updateList(newList: List<DataUsage>) {
        list = newList
        notifyDataSetChanged()
    }

    inner class ViewHolder(val binding: ItemDataUsageBinding) : RecyclerView.ViewHolder(binding.root)
}
