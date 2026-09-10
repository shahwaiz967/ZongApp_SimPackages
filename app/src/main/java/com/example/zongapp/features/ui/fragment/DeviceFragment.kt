package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.zongapp.R
import com.example.zongapp.data.models.DevicePackage
import com.example.zongapp.data.utils.OffersPackages
import com.example.zongapp.databinding.FragmentDeviceBinding
import com.example.zongapp.features.adapter.DevicePackageAdapter
import com.example.zongapp.features.ui.base.BaseFragment

class DeviceFragment : BaseFragment<FragmentDeviceBinding>() {

    private val deviceAdapter by lazy { DevicePackageAdapter() }

    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentDeviceBinding {
        return FragmentDeviceBinding.inflate(inflater, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        binding.rvDevice.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = deviceAdapter
        }
        deviceAdapter.submitList(OffersPackages.deviceOffers())
    }
}