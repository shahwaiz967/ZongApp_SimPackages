package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.OnBackPressedCallback
import androidx.activity.addCallback
import com.example.zongapp.R
import com.example.zongapp.data.utils.safeNavigate
import com.example.zongapp.databinding.FragmentHomeBinding
import com.example.zongapp.features.ui.base.BaseFragment


class HomeFragment : BaseFragment<FragmentHomeBinding>() {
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
    }


    private fun setUpListeners() {
        with(binding) {
            internetSpeedItem.setOnClickListener {
                safeNavigate(R.id.netSpeedFragment)
            }
            callItem.setOnClickListener {
                safeNavigate(R.id.callOffersFragment, args = Bundle().apply {
                    putInt(OffersFragment.PACKAGE_KEY, 1)
                })
            }
            smsItem.setOnClickListener {
                safeNavigate(R.id.callOffersFragment, args = Bundle().apply {
                    putInt(OffersFragment.PACKAGE_KEY, 2)
                })
            }
            internetItem.setOnClickListener {
                safeNavigate(R.id.callOffersFragment, args = Bundle().apply {
                    putInt(OffersFragment.PACKAGE_KEY, 3)
                })
            }

            cityItem.setOnClickListener {
                safeNavigate(R.id.callOffersFragment, args = Bundle().apply {
                    putInt(OffersFragment.PACKAGE_KEY, 4)
                })
            }

            globelItem.setOnClickListener {
                safeNavigate(R.id.callOffersFragment, args = Bundle().apply {
                    putInt(OffersFragment.PACKAGE_KEY, 5)
                })
            }
            deviceItem.setOnClickListener {
                safeNavigate(R.id.deviceFragment)
            }

            fourGLiteItem.setOnClickListener {
                safeNavigate(R.id.fourGFragment)
            }

            advanceBalance.setOnClickListener {
                safeNavigate(R.id.quickToolsFragment, args = Bundle().apply {
                    putInt(QuickToolsFragment.QUICKTOOL_KEY, 1)
                })
            }
            balanceCheck.setOnClickListener {
                safeNavigate(R.id.quickToolsFragment, args = Bundle().apply {
                    putInt(QuickToolsFragment.QUICKTOOL_KEY, 2)
                })
            }
            mbCheck.setOnClickListener {
                safeNavigate(R.id.quickToolsFragment, args = Bundle().apply {
                    putInt(QuickToolsFragment.QUICKTOOL_KEY, 3)
                })
            }
            emergencyNumbers.setOnClickListener {
                safeNavigate(R.id.quickToolsFragment, args = Bundle().apply {
                    putInt(QuickToolsFragment.QUICKTOOL_KEY, 4)
                })
            }
            freeMb.setOnClickListener {
                safeNavigate(R.id.freeMBFragment)
            }

            saveBalance.setOnClickListener {
                safeNavigate(R.id.saveBalanceFragment)
            }


        }
    }

}