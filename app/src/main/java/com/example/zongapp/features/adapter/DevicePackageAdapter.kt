package com.example.zongapp.features.adapter

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.zongapp.data.models.DevicePackage
import com.example.zongapp.data.utils.handleActivation
import com.example.zongapp.databinding.ItemDeviceFragmentBinding

class DevicePackageAdapter : ListAdapter<DevicePackage, DevicePackageAdapter.ViewHolder>(DiffCallback()) {
    

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemDeviceFragmentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val binding: ItemDeviceFragmentBinding)
        : RecyclerView.ViewHolder(binding.root){
            fun bind(item: DevicePackage){
                binding.apply {
                    tvTitle.text = item.title
                    tvCodeTop.text = item.code


                    dialBtn.setOnClickListener { handleActivation(root.context, item.code) }
                    whatsAppBtn.setOnClickListener {
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            setPackage("com.whatsapp")
                            putExtra(Intent.EXTRA_TEXT, item.code)
                        }
                        try {
                            root.context.startActivity(intent)
                        } catch (e: Exception) {
                            Toast.makeText(root.context, "WhatsApp not installed", Toast.LENGTH_SHORT).show()
                        }
                    }
                    copyBtn.setOnClickListener {
                        val clipboard = root.context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                        val clip = ClipData.newPlainText("Code", item.code)
                        clipboard.setPrimaryClip(clip)
                        Toast.makeText(root.context, "Code Copied", Toast.LENGTH_SHORT).show()
                    }
                    shareBtn.setOnClickListener {
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, item.code)
                        }
                        root.context.startActivity(Intent.createChooser(intent, "Share Via"))
                    }
                }
            }
        }

    

    class DiffCallback : DiffUtil.ItemCallback<DevicePackage>() {
        override fun areItemsTheSame(oldItem: DevicePackage, newItem: DevicePackage): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: DevicePackage, newItem: DevicePackage): Boolean {
            return oldItem == newItem
        }
    }
}
