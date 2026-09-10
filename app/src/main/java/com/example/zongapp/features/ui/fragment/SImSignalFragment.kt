package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.zongapp.databinding.FragmentSImSignalBinding
import com.example.zongapp.features.ui.base.BaseFragment

class SImSignalFragment : BaseFragment<FragmentSImSignalBinding>() {

    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentSImSignalBinding {
        return FragmentSImSignalBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

    }

}