package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.zongapp.R
import com.example.zongapp.databinding.FragmentNetSpeedBinding
import com.example.zongapp.features.ui.base.BaseFragment
import com.example.zongapp.features.viewmodel.NetSpeedViewModel
import org.koin.androidx.viewmodel.ext.android.viewModel
import java.util.Locale

class NetSpeedFragment : BaseFragment<FragmentNetSpeedBinding>() {

   private val viewModel : NetSpeedViewModel by viewModel()

    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentNetSpeedBinding {
        return FragmentNetSpeedBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupListeners()
        observeViewModel()
    }

    private fun setupListeners() {


        binding.btnStart.setOnClickListener {
            viewModel.startSpeedTest()
        }
    }

    private fun observeViewModel() {
        viewModel.currentSpeed.observe(viewLifecycleOwner) { speed ->
            binding.speedView.speedTo(speed)
        }

        viewModel.downloadSpeed.observe(viewLifecycleOwner) { speed ->
            binding.tvDownloadSpeed.text = String.format(Locale.getDefault(), "%.1f", speed)
        }

        viewModel.uploadSpeed.observe(viewLifecycleOwner) { speed ->
            binding.tvUploadSpeed.text = String.format(Locale.getDefault(), "%.1f", speed)
        }

        viewModel.isTesting.observe(viewLifecycleOwner) { isTesting ->
            binding.btnStart.isEnabled = !isTesting
            binding.btnStart.text = if (isTesting) "Testing..." else getString(R.string.start)
        }
    }
}
