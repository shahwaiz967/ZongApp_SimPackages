package com.example.zongapp.features.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.zongapp.R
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
        setupRows()
    }

    private fun setupRows(){
        with(binding){
           callItem.imageView.setImageResource(R.drawable.call_icon)
            callItem.itemTitle.text = getString(R.string.call)
            callItem.itemDes.text = getString(R.string.call_packages)

            smsItem.imageView.setImageResource(R.drawable.msg_home_icon)
            smsItem.itemTitle.text = "Sms"
            smsItem.itemDes.text = "Sms Packages"

            internetItem.imageView.setImageResource(R.drawable.wifi_home_ic)
            internetItem.itemTitle.text = getString(R.string.internet)
            internetItem.itemDes.text = "Internet Packages"

            cityItem.imageView.setImageResource(R.drawable.location_icon)
            cityItem.itemTitle.text = "City"
            cityItem.itemDes.text = "Call Packages"

            globelItem.imageView.setImageResource(R.drawable.gloabe_icon)
            globelItem.itemTitle.text = "Globle"
            globelItem.itemDes.text = "International Packages"

            deviceItem.imageView.setImageResource(R.drawable.phone_icon)
            deviceItem.itemTitle.text = "Device"
            deviceItem.itemDes.text = "Device Offers"

            internetSpeedItem.ivMainIcon.setImageResource(R.drawable.speed_icon)
            internetSpeedItem.tvTitle.text = "Internet Speed Test"
            internetSpeedItem.tvSubtitle.text = "Check your real time internet speed"

            fourGLiteItem.ivMainIcon.setImageResource(R.drawable.internet_speed_icon)
            fourGLiteItem.tvTitle.text = getString(R.string.home_item_title)
            fourGLiteItem.tvSubtitle.text = getString(R.string.home_item_subtitle)

            simCodeItem.ivMainIcon.setImageResource(R.drawable.sim_codes_icon)
            simCodeItem.tvTitle.text = "Important Sim Codes"
            simCodeItem.tvSubtitle.text = "All useful USSD codes in one place"


        }
    }

}