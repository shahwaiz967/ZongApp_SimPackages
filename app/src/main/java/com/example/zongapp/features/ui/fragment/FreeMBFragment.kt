package com.example.zongapp.features.ui.fragment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.zongapp.R
import com.example.zongapp.databinding.FragmentFreeMBBinding
import com.example.zongapp.features.ui.base.BaseFragment

class FreeMBFragment : BaseFragment<FragmentFreeMBBinding>() {
    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentFreeMBBinding {
        return FragmentFreeMBBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnNewSimActivate.setOnClickListener {
            handleCode("*10#")
        }

        binding.btnSimLagaoActivate.setOnClickListener {
            handleCode("*2244#")
        }
    }
    private fun handleCode(code: String) {
        val intent = Intent(Intent.ACTION_DIAL)
        val ussd = Uri.encode(code)
        intent.data = Uri.parse("tel:$ussd")
        startActivity(intent)
    }

}