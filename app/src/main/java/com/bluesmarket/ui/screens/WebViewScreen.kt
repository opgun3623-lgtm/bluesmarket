package com.bluesmarket.ui.screens

import android.view.ViewGroup
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.webkit.JavascriptInterface
import android.widget.Toast
import android.content.Context
import android.content.Intent
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.bluesmarket.utils.TranslationHelper
import com.google.firebase.auth.FirebaseAuth

@Composable
fun WebViewScreen(url: String, modifier: Modifier = Modifier) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
                )
                
                addJavascriptInterface(AndroidBridge(context, this), "AndroidBridge")

                webViewClient = object : WebViewClient() {
                    override fun shouldOverrideUrlLoading(view: WebView?, url: String?): Boolean {
                        view?.loadUrl(url ?: "")
                        return true
                    }
                }

                // AI 스튜디오에서 제공된 상세 웹뷰 설정 적용
                settings.apply {
                    javaScriptEnabled = true
                    domStorageEnabled = true
                    databaseEnabled = true
                    useWideViewPort = true
                    loadWithOverviewMode = true
                    mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                    
                    // 사용자 요청 캐시 제어
                    cacheMode = WebSettings.LOAD_NO_CACHE
                }
                
                // 로컬 자산(assets) 대신 Firebase Hosting URL 로드
                loadUrl("https://bluesmarkte.web.app")
            }
        },
        update = { webView ->
            // 필요 시 동적으로 URL 업데이트 가능
            // webView.loadUrl(url)
        }
    )
}

class AndroidBridge(private val context: Context, private val webView: WebView) {

    @JavascriptInterface
    fun showToast(message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    @JavascriptInterface
    fun getUserName(): String {
        return FirebaseAuth.getInstance().currentUser?.displayName ?: "Guest"
    }

    @JavascriptInterface
    fun translateText(text: String, callback: String) {
        TranslationHelper.translateKRtoVI(text,
            onSuccess = { result ->
                webView.post {
                    webView.evaluateJavascript("$callback('$result')", null)
                }
            },
            onError = { e ->
                webView.post {
                    webView.evaluateJavascript("$callback('Error: ${e.message}')", null)
                }
            }
        )
    }

    @JavascriptInterface
    fun openCamera() {
        val intent = Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE)
        context.startActivity(intent)
    }

    @JavascriptInterface
    fun shareContent(title: String, text: String) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_SUBJECT, title)
            putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(intent, "Share via"))
    }

    @JavascriptInterface
    fun vibrateDevice() {
        val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(100, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(100)
        }
    }
}
