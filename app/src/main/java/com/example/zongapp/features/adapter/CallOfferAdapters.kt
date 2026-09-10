package com.example.zongapp.features.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.zongapp.data.models.Package
import com.example.zongapp.data.utils.handleActivation
import com.example.zongapp.databinding.ItemCallOffersBinding

class CallOfferAdapters : ListAdapter<Package, CallOfferAdapters.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            ItemCallOffersBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemCallOffersBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: Package) {
            binding.apply {
                tvTitle.text = item.title
                tvDes.text = item.description ?: ""
                tvPriceTop.text = item.price
                tvOnNet.text = item.onNet
                tvOffNet.text = item.offNet
                tvSms.text = item.sms
                tvInternet.text = item.internet
                tvValidity.text = "${item.validity} days"
                tvPrice.text = item.price
                tvActivateCode.text = item.activate
                tvDeactivateCode.text = item.deactivate
                tvStatusCode.text = item.status
                tvDescription.text = item.desc
            }
            binding.activateBtn.setOnClickListener {
                item.activate?.let {code ->
                    handleActivation(binding.root.context, code)
                }
            }
        }

    }



    class DiffCallback : DiffUtil.ItemCallback<Package>() {
        override fun areItemsTheSame(oldItem: Package, newItem: Package): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Package, newItem: Package): Boolean =
            oldItem == newItem
    }
}
