package com.example.zongapp

import android.app.Application
import com.example.zongapp.data.ads.CodecxAd
import com.example.zongapp.data.ads.CodecxAdsConfig
import com.example.zongapp.data.ads.openAd.OpenAdConfig
import com.example.zongapp.data.ads.openAd.OpenApp
import com.example.zongapp.data.di.appModule
import com.example.zongapp.data.utils.RemoteConfigHelper
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

@HiltAndroidApp
class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            modules(appModule)
        }
        RemoteConfigHelper.init(this)
        OpenAdConfig.enableResumeAd()
        OpenApp(this)
        CoroutineScope(Dispatchers.Main).launch {
            CodecxAd.initAds(
                CodecxAdsConfig.Builder()
                    .setIsGoogleAdsAllowed(true)
                    .build(),
                this@MyApplication
            )
        }


    }
}