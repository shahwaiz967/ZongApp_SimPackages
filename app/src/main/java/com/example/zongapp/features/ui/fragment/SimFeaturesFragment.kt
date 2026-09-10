package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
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

}