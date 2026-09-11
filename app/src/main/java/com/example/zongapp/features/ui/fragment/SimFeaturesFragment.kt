package com.example.zongapp.features.ui.fragment

import android.Manifest
import android.content.Context
import android.os.Bundle
import android.telephony.SubscriptionInfo
import android.telephony.SubscriptionManager
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresPermission
import androidx.navigation.fragment.findNavController
import com.example.zongapp.R
import com.example.zongapp.databinding.FragmentSimFeaturesBinding
import com.example.zongapp.features.ui.base.BaseFragment


class SimFeaturesFragment : BaseFragment<FragmentSimFeaturesBinding>() {
    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentSimFeaturesBinding {
        return FragmentSimFeaturesBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

    }

    @RequiresPermission(Manifest.permission.READ_PHONE_STATE)
    private fun loadSimData(){
        var sim1Loaded = false
        var sim2Loaded = false

        val subscriptionManager = requireContext().getSystemService(Context.TELEPHONY_SUBSCRIPTION_SERVICE) as? SubscriptionManager
        val subList: List<SubscriptionInfo>? = subscriptionManager?.activeSubscriptionInfoList

        if (!subList.isNullOrEmpty()) {
            for (sub in subList) {
                val slotIndex = sub.simSlotIndex
                val carrierName = sub.carrierName?.toString()?.takeIf { it.isNotBlank() }
                    ?: sub.displayName?.toString()?.takeIf { it.isNotBlank() }
                    ?: getString(R.string.ufone)


                if (slotIndex == 0) {
                    sim1Loaded = true
                    val sim1Name = getString(R.string.sim_1_, carrierName)
                    binding.sim1HeaderName.text = sim1Name
                    binding.sim1CName.text = sim1Name
                    binding.sim1DName.text = sim1Name
                } else if (slotIndex == 1) {
                    sim2Loaded = true
                    binding.tvSim2Title.text = getString(R.string.sim_2_, carrierName)
                }
            }
        }

    }

}