package com.example.zongapp.features.ui.fragment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.zongapp.R
import com.example.zongapp.databinding.FragmentSaveBalanceBinding
import com.example.zongapp.features.ui.base.BaseFragment


class SaveBalanceFragment : BaseFragment<FragmentSaveBalanceBinding>() {
    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentSaveBalanceBinding {
        return FragmentSaveBalanceBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.radioBtnPrepaid.isChecked = true


        binding.radioGroupType.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.radioBtnPrepaid -> {
                    binding.etCode.hint = "Enter Prepaid Code"
                }
                R.id.radioBtnPostpaid -> {
                    binding.etCode.hint = "Enter Postpaid Code"
                }
            }
        }


        binding.btnPostpaid.setOnClickListener {
            val code = binding.etCode.text.toString().trim()
            if (code.isNotEmpty()) {
                handleCode(code)
            }else{
                binding.etCode.error="Field Cannot be Empty"
                binding.etCode.requestFocus()
            }
        }
    }

    private fun handleCode(code: String) {
        try {
            val intent = Intent(Intent.ACTION_DIAL)
            val ussd = Uri.encode(code)
            intent.data = Uri.parse("tel:$ussd")
            startActivity(intent)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

}