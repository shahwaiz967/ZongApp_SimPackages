package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.example.zongapp.R
import com.example.zongapp.databinding.FragmentCallOffersBinding
import com.example.zongapp.features.ui.base.BaseFragment


class CallOffersFragment : BaseFragment<FragmentCallOffersBinding>() {
    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentCallOffersBinding {
        return FragmentCallOffersBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupTabs()
    }

    private fun setupTabs() {
        val tabs = listOf(binding.tvDaily, binding.tv3Day, binding.tvWeekly, binding.tvMonthly)

        tabs.forEach { tab ->
            tab.setOnClickListener {
                updateTabs(tab, tabs)
            }
        }
    }

    private fun updateTabs(selectedTab: TextView, allTabs: List<TextView>) {
        allTabs.forEach { tab ->
            if (tab == selectedTab) {
                tab.setBackgroundResource(R.drawable.bg_tab_selected)
                tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
            } else {
                tab.background = null
                tab.setTextColor(ContextCompat.getColor(requireContext(), R.color.primaryColor))
            }
        }
    }

}