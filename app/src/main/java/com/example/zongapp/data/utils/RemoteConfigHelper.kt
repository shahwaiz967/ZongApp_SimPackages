package com.example.zongapp.data.utils

import android.content.Context
import android.util.Log
import com.example.zongapp.BuildConfig
import com.example.zongapp.data.models.AdItem
import com.example.zongapp.data.models.RemoteAdsConfig
import com.google.firebase.FirebaseApp
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeout
import kotlin.time.Duration.Companion.seconds

object RemoteConfigHelper {
    const val NATIVE_AD_TYPE = "native"
    const val INTER_AD_TYPE = "inter"
    const val OPEN_AD_TYPE = "open"
    const val BANNER_AD_TYPE = "banner"
    const val COLLAPSIBLE_AD_TYPE = "collapsible"


    val mFirebaseRemoteConfig: FirebaseRemoteConfig by lazy {
        FirebaseRemoteConfig.getInstance()
    }

    val TAG = "RemoteConfigHelper"

    private lateinit var application: Context
    var adIds: RemoteAdsConfig = RemoteAdsConfig()

    fun init(application: Context) {
        this@RemoteConfigHelper.application = application
        adIds = getDefaultAdIds()
        Log.i("RemoteConfigHelper", "init: Ad IDs initialized\n\n${Gson().toJson(adIds)}")
        CoroutineScope(Dispatchers.IO).launch {
            try {
                FirebaseApp.initializeApp(application)
            } catch (e: Exception) {
                Log.e(TAG, "Firebase initialization failed: ${e.message}")
            }
        }
    }

    suspend fun checkRemoteConfig(onConfigLoaded: () -> Unit) {
        runCatching {
            val configSettings: FirebaseRemoteConfigSettings =
                FirebaseRemoteConfigSettings.Builder()
                    .setMinimumFetchIntervalInSeconds(if (BuildConfig.DEBUG) 0 else 2600)
                    .build()

            mFirebaseRemoteConfig.setConfigSettingsAsync(configSettings)
            withTimeout(20.seconds) {
                mFirebaseRemoteConfig.fetchAndActivate().await()
            }
        }.onSuccess {
            val key =
                if (BuildConfig.DEBUG) "ads_config_test_${BuildConfig.VERSION_CODE}" else "ads_config_${BuildConfig.VERSION_CODE}"
            val json = mFirebaseRemoteConfig.getString(key)

            Log.d(TAG, "checkRemoteConfig: Fetched JSON: $json")
            if (json.isNotEmpty()) {
                try {
                    adIds = Gson().fromJson(json, RemoteAdsConfig::class.java)
                    Log.d(TAG, "checkRemoteConfig: Ad IDs updated successfully")
                } catch (e: Exception) {
                    Log.e(TAG, "checkRemoteConfig: JSON Parsing Error: ${e.message}")
                }
            } else {
                Log.w(TAG, "checkRemoteConfig: 'ads_config' is empty in Remote Config")
            }
            onConfigLoaded()
        }.onFailure {
            Log.e(TAG, "checkRemoteConfig: Fetch Failure: ${it.message}")
            onConfigLoaded()
        }
    }


    fun getDefaultAdIds(): RemoteAdsConfig {
        return RemoteAdsConfig(

            resumeAppOpen = AdItem(BuildConfig.app_open_id, true, OPEN_AD_TYPE),

            splashInter = AdItem(BuildConfig.inter_id, true, INTER_AD_TYPE),

            homeNative = AdItem(BuildConfig.advance_native_id, true, NATIVE_AD_TYPE),
            homeBanner = AdItem(BuildConfig.banner_id, true, COLLAPSIBLE_AD_TYPE),

            frequencyNative = 2,
            frequencyNativeAd = AdItem(BuildConfig.advance_native_id, true, NATIVE_AD_TYPE),

            offerBannerAd = AdItem(BuildConfig.banner_id, true, COLLAPSIBLE_AD_TYPE),

            frequencyInterAd = 3, homeFirstClickInter = true,
            interstitialAd = AdItem(BuildConfig.inter_id, true, INTER_AD_TYPE)


        )
    }
}