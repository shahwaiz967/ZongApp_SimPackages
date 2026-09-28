package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import com.example.zongapp.R
import com.example.zongapp.data.ads.googleads.InterstitialAdHelper
import com.example.zongapp.data.ads.utils.bindNative
import com.example.zongapp.data.ads.utils.showInter
import com.example.zongapp.data.ads.utils.showInterWithCounter
import com.example.zongapp.data.utils.RemoteConfigHelper
import com.example.zongapp.data.utils.safeNavigate
import com.example.zongapp.databinding.FragmentHomeBinding
import com.example.zongapp.features.ui.base.BaseFragment


class HomeFragment : BaseFragment<FragmentHomeBinding>() {
    private val interstitialHelper = InterstitialAdHelper.InterstitialHelper()
    private var isFirstActionDone = false
    override fun binLayout(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): FragmentHomeBinding {
        return FragmentHomeBinding.inflate(inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setUpListeners()
        activity?.onBackPressedDispatcher?.addCallback(
            viewLifecycleOwner,
            onBackPressedCallback = object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {

                }
            })

        bindNative(
            RemoteConfigHelper.adIds.homeNative,
            false,
            binding.layoutNativeAd
        )
        bindNative(
            RemoteConfigHelper.adIds.homeBanner,
            false,
            binding.bottomBanner
        )
    }

    private fun loadInterstitial(onComplete: () -> Unit){
        if (!isFirstActionDone && RemoteConfigHelper.adIds.homeFirstClickInter){
            isFirstActionDone = true
            showInter(
                interstitialHelper,
                RemoteConfigHelper.adIds.interstitialAd.adId,
                RemoteConfigHelper.adIds.interstitialAd.isAdEnable,
                onComplete,
                onComplete
            )
        }else{
            showInterWithCounter(
                interstitialHelper,
                RemoteConfigHelper.adIds.interstitialAd,
                onComplete
            )
        }
    }


    private fun setUpListeners() {
        with(binding) {
            internetSpeedItem.setOnClickListener {
                loadInterstitial {
                    safeNavigate(R.id.netSpeedFragment)
                }

            }
            callItem.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.callOffersFragment, args = Bundle().apply {
                        putInt(OffersFragment.PACKAGE_KEY, 1)
                    })
                }
            }
            smsItem.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.callOffersFragment, args = Bundle().apply {
                        putInt(OffersFragment.PACKAGE_KEY, 2)
                    })
                }
            }
            internetItem.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.callOffersFragment, args = Bundle().apply {
                        putInt(OffersFragment.PACKAGE_KEY, 3)
                    })
                }
            }

            cityItem.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.callOffersFragment, args = Bundle().apply {
                        putInt(OffersFragment.PACKAGE_KEY, 4)
                    })
                }
            }

            globelItem.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.callOffersFragment, args = Bundle().apply {
                        putInt(OffersFragment.PACKAGE_KEY, 5)
                    })
                }
            }
            deviceItem.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.deviceFragment)
                }
            }

            fourGLiteItem.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.fourGFragment)
                }
            }

            advanceBalance.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.quickToolsFragment, args = Bundle().apply {
                        putInt(QuickToolsFragment.QUICKTOOL_KEY, 1)
                    })
                }
            }
            balanceCheck.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.quickToolsFragment, args = Bundle().apply {
                        putInt(QuickToolsFragment.QUICKTOOL_KEY, 2)
                    })
                }
            }
            mbCheck.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.quickToolsFragment, args = Bundle().apply {
                        putInt(QuickToolsFragment.QUICKTOOL_KEY, 3)
                    })
                }
            }
            emergencyNumbers.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.quickToolsFragment, args = Bundle().apply {
                        putInt(QuickToolsFragment.QUICKTOOL_KEY, 4)
                    })
                }
            }
            freeMb.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.freeMBFragment)
                }
            }

            saveBalance.setOnClickListener {
                loadInterstitial {

                    safeNavigate(R.id.saveBalanceFragment)
                }
            }


        }
    }

}