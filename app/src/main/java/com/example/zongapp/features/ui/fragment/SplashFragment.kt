package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import android.os.Handler
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavOptions
import com.example.zongapp.R
import com.example.zongapp.data.utils.RemoteConfigHelper
import com.example.zongapp.data.utils.safeNavigate
import com.example.zongapp.databinding.FragmentSplashBinding
import com.example.zongapp.features.ui.base.BaseFragment
import kotlinx.coroutines.launch


class SplashFragment : BaseFragment<FragmentSplashBinding>() {
    private var progress = 0
    private var progressComplete = false

    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentSplashBinding {
        return FragmentSplashBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        startAnimation()
        lifecycleScope.launch {
            RemoteConfigHelper.checkRemoteConfig(
                onConfigLoaded = {
                    startAnimation()
                }
            )
        }

    }

    private fun startAnimation() {
        val handler = Handler()
        val intervalMs = 6000L / 100

        val progressRunnable = object : Runnable {
            override fun run() {
                if (progress <= 100) {
                    binding.progressBar.progress = progress
                    binding.progressTxt.text = getString(R.string.progress_format, progress)
                    progress++
                    handler.postDelayed(this, intervalMs)

                } else {
                    progressComplete = true
                    safeNavigate(R.id.homeFragment, navOptions = NavOptions.Builder().apply {
                        setPopUpTo(R.id.splashFragment, inclusive = true)
                    }.build())
                }
            }

        }

        handler.post(progressRunnable)
    }

}