package com.example.zongapp.features.ui.fragment

import android.Manifest
import android.content.Context
import android.content.Context.TELEPHONY_SUBSCRIPTION_SERVICE
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.telephony.SubscriptionInfo
import android.telephony.SubscriptionManager
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.annotation.RequiresPermission
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.ContextCompat.getSystemService
import androidx.navigation.fragment.findNavController
import com.example.zongapp.R
import com.example.zongapp.databinding.FragmentSimFeaturesBinding
import com.example.zongapp.features.ui.base.BaseFragment


class SimFeaturesFragment : BaseFragment<FragmentSimFeaturesBinding>() {
    private val phoneStatePermissionCode = 101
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
        checkPermission()
    }

    private fun checkPermission() {
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.READ_PHONE_STATE
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(
                arrayOf(Manifest.permission.READ_PHONE_STATE),
                phoneStatePermissionCode
            )
        } else {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP_MR1) {
                getSimDetails()
            }
        }
    }

    private fun getSimDetails() {

        try {
            val subscriptionManager =
                requireContext().getSystemService(TELEPHONY_SUBSCRIPTION_SERVICE) as SubscriptionManager

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP_MR1) {
                if (ContextCompat.checkSelfPermission(
                        requireContext(),
                        Manifest.permission.READ_PHONE_STATE
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    val subscriptionInfoList: List<SubscriptionInfo>? =
                        subscriptionManager.activeSubscriptionInfoList
                    if (subscriptionInfoList != null) {
                        for (subscriptionInfo in subscriptionInfoList) {
                            val carrierName = subscriptionInfo.carrierName.toString()
                            val displayName = subscriptionInfo.displayName.toString()
                            val countryIso = subscriptionInfo.countryIso.toString()
                            val mnc = subscriptionInfo.mnc.toString()
                            val mcc = subscriptionInfo.mcc.toString()
                            val slotIndex = subscriptionInfo.simSlotIndex
                            val subscriptionId = subscriptionInfo.subscriptionId.toString()
                            val roaming = if (subscriptionInfo.dataRoaming == 1) "Yes" else "No"

                            when (slotIndex) {
                                0 -> { // SIM one
                                    binding.sim1HeaderName.text = carrierName
                                    binding.sim1CName.text = carrierName
                                    binding.sim1DName.text = displayName
                                    binding.sim1Country.text = countryIso
                                    binding.sim1MNC.text = mnc
                                    binding.sim1MCC.text = mcc
                                    binding.sim1SlotIndex.text = slotIndex.toString()
                                    binding.sim1Roaming.text = roaming
                                    binding.sim1SubscriptionID.text = subscriptionId
                                }

                                1 -> { // SIM two
                                    binding.sim2HeaderName.text = carrierName
                                    binding.sim2CName.text = carrierName
                                    binding.sim2DName.text = displayName
                                    binding.sim2Country.text = countryIso
                                    binding.sim2MNC.text = mnc
                                    binding.sim2MCC.text = mcc
                                    binding.sim2SlotIndex.text = slotIndex.toString()
                                    binding.sim2Roaming.text = roaming
                                    binding.sim2SubscriptionID.text = subscriptionId

                                    binding.sim2Details.visibility = View.VISIBLE
                                    binding.sim2Empty.visibility = View.GONE
                                }
                            }
                        }
                    }
                } else {
                    println("Permission not granted")
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == phoneStatePermissionCode && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            getSimDetails()
        }
    }

}