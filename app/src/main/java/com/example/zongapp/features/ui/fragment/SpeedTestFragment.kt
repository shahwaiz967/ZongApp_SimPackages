package com.example.zongapp.features.ui.fragment

import android.annotation.SuppressLint
import android.content.Context
import android.os.Bundle
import android.telephony.SubscriptionManager
import android.telephony.TelephonyManager
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.zongapp.R
import com.example.zongapp.databinding.FragmentSpeedTestBinding
import com.example.zongapp.features.ui.base.BaseFragment
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL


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
                stopAnimation()
            }else{
                startAnimation()
                val handler = android.os.Handler()
                handler.postDelayed(
                    {
                        showServer()
                       showIp()
                    }
                        ,3000L)

               
            }
        }
        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }
    }
    private fun stopAnimation(){

        binding.lottieAnimation.cancelAnimation()
        binding.lottieAnimation.progress = 0f
        binding.startScan.text = getString(R.string.start)

    }
    private fun startAnimation(){
        binding.lottieAnimation.playAnimation()
        binding.lottieAnimation.loop(true)
        binding.lottieAnimation.progress = 0f
        binding.startScan.text = getString(R.string.stop)
        binding.textIP.text = "IP: Loading..."
        binding.serverText.text = "Server: Loading..."
    }

    @SuppressLint("MissingPermission")
    private fun showServer() {
        val subscriptionManager =
            requireContext().getSystemService(Context.TELEPHONY_SUBSCRIPTION_SERVICE) as SubscriptionManager
        val activeSubscriptions = try {
            subscriptionManager.activeSubscriptionInfoList
        } catch (e: Exception) {
            null
        }

        if (!activeSubscriptions.isNullOrEmpty()) {
            val servers = activeSubscriptions.mapIndexed { index, info ->
                if (activeSubscriptions.size > 1) "SIM ${index + 1}: ${info.carrierName}" else info.carrierName.toString()
            }.joinToString(" | ")
            binding.serverText.text = "Server: $servers"
        } else {
            val telephonyManager =
                requireContext().getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager
            val server = telephonyManager.networkOperatorName

            binding.serverText.text =
                if (server.isNotEmpty()) "Server: $server" else "Server: Not Available"
        }
    }

    private fun showIp(){
        binding.textIP.text = "IP: Loading..."

        CoroutineScope(Dispatchers.IO).launch {

            try {

                val ip = URL("https://api.ipify.org").readText()

                withContext(Dispatchers.Main) {
                    binding.textIP.text = "IP: $ip"
                    stopAnimation()
                }


            } catch (e: Exception) {

                withContext(Dispatchers.Main) {
                    binding.textIP.text = "IP: Unable to get IP"
                    stopAnimation()

                    Toast.makeText(
                        requireContext(),
                        "Unable to get IP address",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

}