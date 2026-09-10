package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.zongapp.R
import com.example.zongapp.databinding.FragmentSignalStrengthBinding
import com.example.zongapp.features.ui.base.BaseFragment


class SignalStrengthFragment : BaseFragment<FragmentSignalStrengthBinding>() {
    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentSignalStrengthBinding {
        return FragmentSignalStrengthBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.itemAndroid11Above.tvIconText.text = getString(R.string.eleven)
        binding.itemAndroid11Above.tvTitle.text = getString(R.string.android_11_and_above)
        binding.itemAndroid11Above.tvSubtitle.text = getString(R.string.set_4g_only_android_11)

        binding.itemBelowAndroid11.tvIconText.text = getString(R.string.four_g)
        binding.itemBelowAndroid11.tvTitle.text = getString(R.string.below_android_11)
        binding.itemBelowAndroid11.tvSubtitle.text = getString(R.string.set_4g_only_android_10_and_below)
    }
}