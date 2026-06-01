package com.bluesmarket

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.webkit.*
import android.widget.Toast
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat

class MainActivity : Activity() {

    private lateinit var webView: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ── 상태바 투명 (전체화면 몰입감) ──────────────────────
        window.setFlags(
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        )
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = android.graphics.Color.parseColor("#0e141a")

        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.webView)

        // ── WebView 설정 ────────────────────────────────────────
        webView.settings.apply {
            javaScriptEnabled = true          // JS 활성화
            domStorageEnabled = true          // localStorage 활성화
            allowFileAccess = true            // assets 파일 접근
            allowContentAccess = true
            loadWithOverviewMode = true
            useWideViewPort = true
            setSupportZoom(false)             // 줌 비활성화 (앱처럼)
            builtInZoomControls = false
            displayZoomControls = false
            cacheMode = WebSettings.LOAD_DEFAULT
            mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
            mediaPlaybackRequiresUserGesture = false
        }

        // ── 하드웨어 가속 (애니메이션 부드럽게) ────────────────
        webView.setLayerType(View.LAYER_TYPE_HARDWARE, null)

        // ── Android → JS 브릿지 ─────────────────────────────────
        webView.addJavascriptInterface(AndroidBridge(this), "AndroidBridge")

        // ── WebViewClient (페이지 로딩 처리) ──────────────────
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
                // 페이지 로드 완료 후 사용자 정보 전달 예시
                // webView.evaluateJavascript("BlueBridge.setUser('홍길동', '')", null)
            }

            override fun onReceivedError(
                view: WebView?,
                request: WebResourceRequest?,
                error: WebResourceError?
            ) {
                // 에러 처리 (오프라인 등)
            }
        }

        // ── WebChromeClient (JS alert, console.log 등) ─────────
        webView.webChromeClient = object : WebChromeClient() {
            override fun onConsoleMessage(msg: ConsoleMessage?): Boolean {
                // Android Studio Logcat에서 확인 가능
                android.util.Log.d("BluesMarket_JS", "${msg?.message()} -- From line ${msg?.lineNumber()}")
                return true
            }
        }

        // ── HTML 파일 로드 (assets 폴더) ───────────────────────
        webView.loadUrl("file:///android_asset/blues_market_home.html")
    }

    // ── 뒤로가기 버튼: WebView 히스토리 처리 ───────────────────
    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }

    // ── Android ↔ JS 브릿지 클래스 ─────────────────────────────
    inner class AndroidBridge(private val activity: Activity) {

        // JS에서 호출: AndroidBridge.showNativeToast("메시지")
        @JavascriptInterface
        fun showNativeToast(message: String) {
            activity.runOnUiThread {
                Toast.makeText(activity, message, Toast.LENGTH_SHORT).show()
            }
        }

        // JS에서 호출: AndroidBridge.goToScreen("login")
        @JavascriptInterface
        fun goToScreen(screen: String) {
            activity.runOnUiThread {
                when (screen) {
                    "login" -> {
                        // startActivity(Intent(activity, LoginActivity::class.java))
                        Toast.makeText(activity, "로그인 화면", Toast.LENGTH_SHORT).show()
                    }
                    "market" -> {
                        Toast.makeText(activity, "마켓 화면", Toast.LENGTH_SHORT).show()
                    }
                    else -> {
                        Toast.makeText(activity, screen, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        // JS에서 호출: AndroidBridge.getDeviceInfo()
        @JavascriptInterface
        fun getDeviceInfo(): String {
            return android.os.Build.MODEL
        }
    }
}
