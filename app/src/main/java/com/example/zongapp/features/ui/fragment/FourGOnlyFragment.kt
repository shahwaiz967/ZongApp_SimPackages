package com.example.zongapp.features.ui.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.zongapp.R
import com.example.zongapp.data.utils.privacyPolicy
import com.example.zongapp.databinding.FragmentSignalStrengthBinding
import com.example.zongapp.features.ui.base.BaseFragment
import com.example.zongapp.features.viewmodel.FourGOnlyViewModel
import com.example.zongapp.features.viewmodel.SpeedUiState
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel


class FourGOnlyFragment : BaseFragment<FragmentSignalStrengthBinding>() {
    private val viewModel: FourGOnlyViewModel by viewModel()


    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentSignalStrengthBinding {
        return FragmentSignalStrengthBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setRows()
        observeViewModel()
       viewModel.toggleOrStartMonitoring()

        binding.itemBelowAndroid11.root.setOnClickListener {
            openRadioInfo()
        }
        binding.itemAndroid11Above.root.setOnClickListener {
            openRadioInfo()
        }
        binding.btnHowToUse.setOnClickListener {
            requireContext().privacyPolicy()
        }
    }

    private fun setRows() {
        binding.itemAndroid11Above.tvIconText.text = getString(R.string.eleven)
        binding.itemAndroid11Above.tvTitle.text = getString(R.string.android_11_and_above)
        binding.itemAndroid11Above.tvSubtitle.text = getString(R.string.set_4g_only_android_11)

        binding.itemBelowAndroid11.tvIconText.text = getString(R.string.four_g)
        binding.itemBelowAndroid11.tvTitle.text = getString(R.string.below_android_11)
        binding.itemBelowAndroid11.tvSubtitle.text = getString(R.string.set_4g_only_android_10_and_below)
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    renderUiState(state)
                }
            }
        }
    }

    private fun renderUiState(state: SpeedUiState) {
        binding.tvIncomingSpeed.text = state.incomingSpeed
        binding.tvOutgoingSpeed.text = state.outgoingSpeed
    }

    private fun openRadioInfo() {
        try {
            val intent = Intent("android.intent.action.MAIN")
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            intent.setClassName("com.android.settings", "com.android.settings.RadioInfo")
            startActivity(intent)
            return
        } catch (e: Exception) {
            try {
                val intent = Intent("android.intent.action.MAIN")
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
                intent.setClassName("com.android.phone", "com.android.phone.settings.RadioInfo")
                startActivity(intent)
                return
            } catch (e2: Exception) {
                Toast.makeText(
                    requireContext(),
                    "Sorry! It seems your device doesn't support direct radio info settings",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }


}