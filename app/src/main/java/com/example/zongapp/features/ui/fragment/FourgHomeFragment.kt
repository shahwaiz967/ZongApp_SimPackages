package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.zongapp.R
import com.example.zongapp.data.utils.privacyPolicy
import com.example.zongapp.data.utils.safeNavigate
import com.example.zongapp.databinding.FragmentFourgHomeBinding
import com.example.zongapp.features.ui.base.BaseFragment

class FourgHomeFragment : BaseFragment<FragmentFourgHomeBinding>() {
    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentFourgHomeBinding {
        return FragmentFourgHomeBinding.inflate(inflater, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.itemFourGOnly.tvTitle.text = getString(R.string._4g_lite_only)
        binding.itemFourGOnly.tvIconText.text = getString(R.string.four_g)
        binding.itemFourGOnly.tvSubtitle.text = getString(R.string.set_network_to_4g_only)

        binding.itemFourGOnly.root.setOnClickListener {
            safeNavigate(R.id.fourGOnlyFragment)
        }
        binding.btnSimInfo.setOnClickListener {
            safeNavigate(R.id.simFeaturesFragment)
        }
        binding.btnSpeedTest.setOnClickListener {
            safeNavigate(R.id.speedTestFragment)
        }
        binding.btnSignalStrength.setOnClickListener {
            safeNavigate(R.id.sImSignalFragment)
        }
        binding.btnDataUses.setOnClickListener {
            safeNavigate(R.id.dataUsageFragment)
        }
        binding.btnHowToUse.setOnClickListener {
            requireContext().privacyPolicy()
        }

    }


}