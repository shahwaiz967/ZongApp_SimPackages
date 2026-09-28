package com.example.zongapp.data.models

import com.google.gson.annotations.SerializedName

data class RemoteAdsConfig(
    // App Open
    @SerializedName("resume_app_open")
    val resumeAppOpen: AdItem = AdItem(),

    //Splash
    @SerializedName("splash_inter")
    val splashInter: AdItem = AdItem(),


    //Home
    @SerializedName("home_native")
    val homeNative : AdItem = AdItem(),
    @SerializedName("home_banner")
    val homeBanner : AdItem = AdItem(),

    //Package List / Call Offers Screen
    @SerializedName("frequency_native")
    val frequencyNative : Int = 2,
    @SerializedName("frequency_native_ad")
    val frequencyNativeAd : AdItem = AdItem(),
    @SerializedName("offer_banner_ad")
    val offerBannerAd : AdItem = AdItem(),


    //InterstitialAd
    @SerializedName("frequency_inter_ad")
    val frequencyInterAd : Int = 3,
    @SerializedName("homeFirstClickInter")
    val homeFirstClickInter: Boolean = true,
    @SerializedName("interstitial_ad")
    val interstitialAd : AdItem = AdItem(),


    )
