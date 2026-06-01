package com.bluesmarket

import android.app.Application
import com.kakao.sdk.common.KakaoSdk

class BluesMarketApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Kakao SDK Init (Global)
        val kakaoAppKey = getString(R.string.kakao_app_key)
        KakaoSdk.init(this, kakaoAppKey)
    }
}
