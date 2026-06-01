package com.bluesmarket

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.graphics.toColorInt
import androidx.core.view.WindowCompat
import com.bluesmarket.ui.navigation.BluesMarketAppNavigation
import com.bluesmarket.ui.theme.BluesMarketTheme
import com.google.firebase.messaging.FirebaseMessaging

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // UI 설정: 상태바 투명 및 네비게이션 바 색상 설정
        WindowCompat.setDecorFitsSystemWindows(window, false)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        )
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = "#0e141a".toColorInt()

        setContent {
            BluesMarketTheme {
                BluesMarketAppNavigation()
            }
        }

        // FCM 토큰 로깅 (디버그용)
        FirebaseMessaging.getInstance().token.addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val token = task.result
                android.util.Log.d("FCM", "Token: $token")
            }
        }
    }
}
