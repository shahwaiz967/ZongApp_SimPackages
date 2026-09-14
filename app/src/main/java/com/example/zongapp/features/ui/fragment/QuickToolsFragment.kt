package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.zongapp.R
import com.example.zongapp.data.utils.OffersPackages
import com.example.zongapp.databinding.FragmentQuickToolsBinding
import com.example.zongapp.features.adapter.DevicePackageAdapter
import com.example.zongapp.features.ui.base.BaseFragment


class QuickToolsFragment : BaseFragment<FragmentQuickToolsBinding>() {
    private val quickToolAdapter by lazy { DevicePackageAdapter() }

    companion object{
        const val QUICKTOOL_KEY = "QuickTools_key"
    }
    private val quickToolFor get() = arguments?.getInt(QUICKTOOL_KEY,1) ?: 1
    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentQuickToolsBinding {
        return FragmentQuickToolsBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.root.title = when(quickToolFor){
            1 -> "Advance Balance"
            2 -> "Balance Check"
            3 -> "MB Check"
            4 -> "Emergency Numbers"
            else -> "Quick Tools"
        }

        binding.rvQuickTools.layoutManager = LinearLayoutManager(requireContext())
        binding.rvQuickTools.adapter = quickToolAdapter

        quickToolAdapter.submitList(OffersPackages.quickTool(quickToolFor))
    }

}