package com.bluesmarket

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // 로고 등이 있는 레이아웃. 없으면 생성 필요.
        setContentView(R.layout.activity_splash)

        // 1.5초 후 로그인 상태 확인
        lifecycleScope.launch {
            delay(1500)
            checkLoginAndNavigate()
        }
    }

    private fun checkLoginAndNavigate() {
        val firebaseUser = FirebaseAuth.getInstance().currentUser
        val prefs = getSharedPreferences("blues_user", MODE_PRIVATE)
        val kakaoToken = prefs.getString("kakao_token", null)

        val isLoggedIn = firebaseUser != null || kakaoToken != null

        val dest = if (isLoggedIn) MainActivity::class.java else LoginActivity::class.java
        startActivity(Intent(this, dest))
        finish()
    }
}
