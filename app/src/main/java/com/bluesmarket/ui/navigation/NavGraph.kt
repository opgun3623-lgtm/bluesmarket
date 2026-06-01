package com.bluesmarket.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.bluesmarket.ui.screens.*

// ── 서브페이지 URL 매핑 ──────────────────────────────────────────────────────
private const val BASE_URL = "https://bluesmarkte.web.app"

fun subPageUrl(key: String): String = when (key) {
    "market"         -> "$BASE_URL/market.html"
    "flea", "flea-market" -> "$BASE_URL/flea-market.html"
    "jobs"           -> "$BASE_URL/jobs.html"
    "expert"         -> "$BASE_URL/expert.html"
    "rental"         -> "$BASE_URL/rental.html"
    "community"      -> "$BASE_URL/community.html"
    else             -> BASE_URL
}

// ── 라우트 상수 ─────────────────────────────────────────────────────────────
object Routes {
    const val HOME       = "home"
    const val WEBVIEW    = "webview/{encodedUrl}"
    const val OCR        = "ocr"
    const val TRANSLATOR = "translator"
    const val SEARCH     = "search"
    const val SETTINGS   = "settings"
    const val COUPON     = "coupon"
    const val LOCATION   = "location"
}

@Composable
fun BluesMarketAppNavigation() {
    val navController = rememberNavController()

    // 웹뷰로 이동하는 헬퍼 람다
    val goToWebView: (String) -> Unit = { key ->
        val encoded = java.net.URLEncoder.encode(subPageUrl(key), "UTF-8")
        navController.navigate("webview/$encoded")
    }

    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
    ) {

        // ── 1. 홈 대시보드 ───────────────────────────────────────────────
        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToWebView     = goToWebView,
                onNavigateToOcr         = { navController.navigate(Routes.OCR) },
                onNavigateToTranslator  = { navController.navigate(Routes.TRANSLATOR) },
                onNavigateToSearch      = { navController.navigate(Routes.SEARCH) },
                onNavigateToSettings    = { navController.navigate(Routes.SETTINGS) },
                onNavigateToCoupon      = { navController.navigate(Routes.COUPON) },
                onNavigateToLocation    = { navController.navigate(Routes.LOCATION) },
            )
        }

        // ── 2. 웹뷰 (동적 URL) ──────────────────────────────────────────
        composable(
            route = "webview/{encodedUrl}",
            arguments = listOf(navArgument("encodedUrl") { type = NavType.StringType }),
        ) { back ->
            val encoded = back.arguments?.getString("encodedUrl") ?: BASE_URL
            val url = java.net.URLDecoder.decode(encoded, "UTF-8")
            WebViewScreen(
                url    = url,
                onBack = { navController.popBackStack() },
                onGoHome = {
                    navController.popBackStack(Routes.HOME, inclusive = false)
                },
                modifier = Modifier.fillMaxSize(),
            )
        }

        // ── 3. OCR 카메라 스캔 ───────────────────────────────────────────
        composable(Routes.OCR) {
            OcrScreen(onBack = { navController.popBackStack() })
        }

        // ── 4. 번역기 ────────────────────────────────────────────────────
        composable(Routes.TRANSLATOR) {
            TranslatorScreen(onBack = { navController.popBackStack() })
        }

        // ── 5. 통합 검색 ─────────────────────────────────────────────────
        composable(Routes.SEARCH) {
            SearchScreen(
                onBack          = { navController.popBackStack() },
                onOpenWebView   = goToWebView,
            )
        }

        // ── 6. 설정 ──────────────────────────────────────────────────────
        composable(Routes.SETTINGS) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }

        // ── 7. 쿠폰 ──────────────────────────────────────────────────────
        composable(Routes.COUPON) {
            CouponScreen(onBack = { navController.popBackStack() })
        }

        // ── 8. 동네 인증 ─────────────────────────────────────────────────
        composable(Routes.LOCATION) {
            LocationScreen(onBack = { navController.popBackStack() })
        }
    }
}
