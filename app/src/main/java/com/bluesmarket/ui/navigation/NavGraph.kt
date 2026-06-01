package com.bluesmarket.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.bluesmarket.ui.screens.HomeScreen
import com.bluesmarket.ui.screens.CouponScreen
import com.bluesmarket.ui.screens.LocationScreen
import com.bluesmarket.ui.screens.WebViewScreen

@Composable
fun BluesMarketAppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "webview"
    ) {
        // 1. 홈 화면
        composable("home") {
            HomeScreen(
                onNavigateToCoupon = { navController.navigate("coupon") },
                onNavigateToLocation = { navController.navigate("location") }
            )
        }

        // 2. 쿠폰 화면
        composable("coupon") {
            CouponScreen(onBack = { navController.popBackStack() })
        }

        // 3. 동네인증 화면
        composable("location") {
            LocationScreen(onBack = { navController.popBackStack() })
        }

        // 4. 웹뷰 화면 (필요 시 호출 가능)
        composable("webview") {
            WebViewScreen(url = "https://bluesmarkte.web.app")
        }
    }
}
