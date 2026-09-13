package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.zongapp.databinding.FragmentDataUsageBinding
import com.example.zongapp.features.adapter.DataUsageAdapter
import com.example.zongapp.features.ui.base.BaseFragment
import com.example.zongapp.features.viewmodel.DataUsageViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel


class DataUsageFragment : BaseFragment<FragmentDataUsageBinding>() {

    private val viewModel: DataUsageViewModel by viewModel()
    private val adapter by lazy { DataUsageAdapter(emptyList()) }

    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentDataUsageBinding {
        return FragmentDataUsageBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.rvDataUsage.layoutManager = LinearLayoutManager(requireContext())
        binding.rvDataUsage.adapter = adapter

        viewModel.dataUsage.observe( viewLifecycleOwner) { list ->
            adapter.updateList(list)
            val totalMobileData = list.sumOf{it.mobileData}
            val totalWifiData = list.sumOf { it.wifiData }
            binding.tvTotalMobileData.text = "$totalMobileData MB"
            binding.tvTotalWifiData.text = "$totalWifiData MB"
        }
        viewModel.fetchDataUsage()
    }





}
