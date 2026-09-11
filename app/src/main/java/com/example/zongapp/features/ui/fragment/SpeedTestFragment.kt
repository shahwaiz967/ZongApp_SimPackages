package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.zongapp.R
import com.example.zongapp.databinding.FragmentNetSpeedBinding
import com.example.zongapp.databinding.FragmentSpeedTestBinding
import com.example.zongapp.features.ui.base.BaseFragment


class SpeedTestFragment : BaseFragment<FragmentSpeedTestBinding>() {
    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentSpeedTestBinding {
        return FragmentSpeedTestBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.startScan.setOnClickListener {
            if (binding.lottieAnimation.isAnimating){
                binding.lottieAnimation.pauseAnimation()
                binding.startScan.text = getString(R.string.start)
            }else{
                binding.lottieAnimation.playAnimation()
                binding.lottieAnimation.loop(true)
                binding.startScan.text = getString(R.string.stop)
            }
        }
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }

}