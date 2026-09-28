package com.example.zongapp.features.adapter

import android.app.Activity
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.zongapp.data.ads.enums.getNativeLayout
import com.example.zongapp.data.ads.enums.getShimmerLayout
import com.example.zongapp.data.ads.nativeAds.NativeAdsUtil
import com.example.zongapp.data.models.Package
import com.example.zongapp.data.utils.RemoteConfigHelper
import com.example.zongapp.data.utils.handleActivation
import com.example.zongapp.databinding.ItemCallOffersBinding

class CallOfferAdapters : ListAdapter<Package, RecyclerView.ViewHolder>(DiffCallback()) {

    companion object {
        const val TYPE_VIEW = 0
        const val TYPE_AD_VIEW = 1
    }

    override fun getItemViewType(position: Int): Int {
        return if (getItem(position).isAd) TYPE_AD_VIEW else TYPE_VIEW
    }

    override fun submitList(list: List<Package>?) {
        if (list.isNullOrEmpty()) {
            super.submitList(null)
            return
        }

        val adItem = RemoteConfigHelper.adIds.frequencyNativeAd
        val frequency = RemoteConfigHelper.adIds.frequencyNative

        if (!adItem.isAdEnable || frequency <= 0) {
            super.submitList(list)
            return
        }

        val newList = mutableListOf<Package>()
        var count = 0
        list.forEach { pkg ->
            newList.add(pkg)
            count++
            if (count % frequency == 0) {
                newList.add(Package(id = -count, isAd = true))
            }
        }
        super.submitList(newList)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_AD_VIEW) {
            val frameLayout = FrameLayout(parent.context).apply {
                layoutParams = RecyclerView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            }
            AdViewHolder(frameLayout)
        } else {
            val binding = ItemCallOffersBinding.inflate(
                LayoutInflater.from(parent.context), parent, false
            )
            PackageViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        if (holder is PackageViewHolder) {
            holder.bind(getItem(position))
        } else if (holder is AdViewHolder) {
            holder.bind()
        }
    }

    inner class PackageViewHolder(private val binding: ItemCallOffersBinding) :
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
                item.activate?.let { code ->
                    handleActivation(binding.root.context, code)
                }
            }
        }
    }

    inner class AdViewHolder(private val container: FrameLayout) :
        RecyclerView.ViewHolder(container) {
        fun bind() {
            val adItem = RemoteConfigHelper.adIds.frequencyNativeAd
            val context = container.context
            if (context is Activity) {
                NativeAdsUtil.populateNativeAd(
                    isAdAllowed = adItem.isAdEnable,
                    loadingAdView = adItem.getShimmerLayout(),
                    nativeAdView = adItem.getNativeLayout(),
                    adContainerView = container,
                    nativeId = adItem.adId,
                    context = context,
                    adListener = null
                )
            }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<Package>() {
        override fun areItemsTheSame(oldItem: Package, newItem: Package): Boolean {
            return if (oldItem.isAd && newItem.isAd) {
                oldItem.id == newItem.id
            } else {
                oldItem.id == newItem.id && oldItem.isAd == newItem.isAd
            }
        }

        override fun areContentsTheSame(oldItem: Package, newItem: Package): Boolean =
            oldItem == newItem
    }
}
