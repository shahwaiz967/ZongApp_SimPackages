package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.zongapp.R
import com.example.zongapp.data.ads.utils.bindNative
import com.example.zongapp.data.utils.OffersPackages
import com.example.zongapp.data.utils.RemoteConfigHelper
import com.example.zongapp.databinding.FragmentCallOffersBinding
import com.example.zongapp.features.adapter.CallOfferAdapters
import com.example.zongapp.features.ui.base.BaseFragment

class OffersFragment : BaseFragment<FragmentCallOffersBinding>() {

    private val offerAdapter by lazy { CallOfferAdapters() }

    companion object {
        const val PACKAGE_KEY = "package_key"
    }

    //1 for Call, 2 for SMS, 3 for Internet 4, for City Offers, 5 for Global Offers
    private val packageFor get() = arguments?.getInt(PACKAGE_KEY, 1) ?: 1
    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentCallOffersBinding {
        return FragmentCallOffersBinding.inflate(inflater, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.root.title = when(packageFor){
            1 -> getString(R.string.call_offers)
            2 -> getString(R.string.sms_offers)
            3 -> getString(R.string.internet_offers)
            4 -> getString(R.string.city_offers)
            else -> getString(R.string.global_offers)
        }
        setupRecyclerView()
        setupTabs()
        updateTabs(
            selectedTab = binding.tvDaily,
            allTabs = listOf(binding.tvDaily, binding.tv3Day, binding.tvWeekly, binding.tvMonthly)
        )
        bindNative(
            RemoteConfigHelper.adIds.offerBannerAd,
            false,
            binding.bottomBanner
        )
    }

    private fun setupRecyclerView() {
        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = offerAdapter
        }
    }

    private fun setupTabs() {
        if (packageFor == 5) {
            binding.tvDaily.text = getString(R.string.saudia)
            binding.tv3Day.text = getString(R.string.uae)
            binding.tvWeekly.text = getString(R.string.turkey)
            binding.tvMonthly.text = getString(R.string.china)

            val tabsMapping = mapOf(
                binding.tvDaily to "Saudia",
                binding.tv3Day to "UAE",
                binding.tvWeekly to "Turkey",
                binding.tvMonthly to "China"
            )

            tabsMapping.forEach { (tab, country) ->
                tab.setOnClickListener {
                    updateTabs(tab, tabsMapping.keys.toList())
                    filterOffersByCountry(country)
                }
            }
            filterOffersByCountry("Saudia")
        } else {
            val tabsMapping = mapOf(
                binding.tvDaily to 1,
                binding.tv3Day to 3,
                binding.tvWeekly to 7,
                binding.tvMonthly to 30
            )

            tabsMapping.forEach { (tab, validity) ->
                tab.setOnClickListener {
                    updateTabs(tab, tabsMapping.keys.toList())
                    filterOffers(validity)
                }
            }
            filterOffers(1)
        }
    }

    private fun filterOffers(validity: Int) {
        val filteredList = OffersPackages.getOffers(packageFor).filter { item ->
            item.validity == validity
        }
        offerAdapter.submitList(filteredList)
    }

    private fun filterOffersByCountry(country: String) {
        val filteredList = OffersPackages.getOffers(packageFor).filter { item ->
            item.title?.contains(country, ignoreCase = true) == true
        }
        offerAdapter.submitList(filteredList)
    }

    private fun updateTabs(selectedTab: TextView, allTabs: List<TextView>) {
        allTabs.forEach { tab ->
            if (tab.id == selectedTab.id) {
                tab.setBackgroundResource(R.drawable.bg_tab_selected)
                tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
            } else {
                tab.setBackgroundResource(R.drawable.bg_tab_unselected)
                tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.primaryColor))
            }
        }
    }
}
