package com.bluesmarket.ui.screens

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.view.ViewGroup
import android.webkit.*
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import com.bluesmarket.ui.theme.*
import com.google.firebase.auth.FirebaseAuth

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebViewScreen(
    url: String,
    modifier: Modifier = Modifier,
    onBack: (() -> Unit)? = null,
    onGoHome: (() -> Unit)? = null,
) {
    var webViewRef by remember { mutableStateOf<WebView?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var loadError by remember { mutableStateOf(false) }
    var pageTitle by remember { mutableStateOf("Blues Market") }
    var canGoBack by remember { mutableStateOf(false) }
    var progress by remember { mutableIntStateOf(0) }
    var menuOpen by remember { mutableStateOf(false) }

    BackHandler(enabled = canGoBack) { webViewRef?.goBack() }

    val spinDeg by rememberInfiniteTransition(label = "spin").animateFloat(
        initialValue = 0f, targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(900, easing = LinearEasing)), label = "s",
    )

    Scaffold(
        containerColor = OceanNavy,
        topBar = {
            Column {
                Surface(color = OceanNavy.copy(0.96f), modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.fillMaxWidth().statusBarsPadding()
                            .padding(horizontal = 4.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        IconButton(onClick = {
                            if (canGoBack) webViewRef?.goBack() else onBack?.invoke()
                        }) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack, "뒤로",
                                tint = if (canGoBack) SolarAmber else Color.White.copy(0.35f),
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        IconButton(onClick = { onGoHome?.invoke() }) {
                            Icon(
                                Icons.Default.Home, "홈으로",
                                tint = Color.White.copy(0.7f), modifier = Modifier.size(22.dp)
                            )
                        }
                        Row(
                            modifier = Modifier.weight(1f).padding(horizontal = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier.size(18.dp).clip(RoundedCornerShape(5.dp))
                                    .background(Brush.linearGradient(listOf(SolarAmber, SolarGold))),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    "B",
                                    color = Color(0xFF1A0F00),
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.ExtraBold
                                )
                            }
                            Spacer(Modifier.width(6.dp))
                            Text(
                                pageTitle, color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                                maxLines = 1, overflow = TextOverflow.Ellipsis
                            )
                        }
                        IconButton(onClick = { webViewRef?.reload() }) {
                            Icon(
                                Icons.Default.Refresh, "새로고침",
                                tint = Color.White.copy(0.7f),
                                modifier = Modifier.size(21.dp)
                                    .then(if (isLoading) Modifier.rotate(spinDeg) else Modifier)
                            )
                        }
                        Box {
                            IconButton(onClick = { menuOpen = true }) {
                                Icon(
                                    Icons.Default.MoreVert, "더보기",
                                    tint = Color.White.copy(0.7f), modifier = Modifier.size(21.dp)
                                )
                            }
                            DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false },
                                modifier = Modifier.background(Color(0xFF1E2630))) {
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Default.Share, null, tint = SolarAmber, modifier = Modifier.size(17.dp)) },
                                    text = { Text("공유하기", color = Color.White, fontSize = 13.sp) },
                                    onClick = {
                                        menuOpen = false
                                        val i = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"; putExtra(Intent.EXTRA_TEXT, webViewRef?.url ?: url)
                                        }
                                        webViewRef?.context?.startActivity(Intent.createChooser(i, "공유하기"))
                                    },
                                )
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Default.OpenInBrowser, null, tint = SolarAmber, modifier = Modifier.size(17.dp)) },
                                    text = { Text("브라우저로 열기", color = Color.White, fontSize = 13.sp) },
                                    onClick = {
                                        menuOpen = false
                                        webViewRef?.context?.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(webViewRef?.url ?: url)))
                                    },
                                )
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Default.Refresh, null, tint = SolarAmber, modifier = Modifier.size(17.dp)) },
                                    text = { Text("새로고침", color = Color.White, fontSize = 13.sp) },
                                    onClick = { menuOpen = false; webViewRef?.reload() },
                                )
                                DropdownMenuItem(
                                    leadingIcon = { Icon(Icons.Default.Home, null, tint = SolarAmber, modifier = Modifier.size(17.dp)) },
                                    text = { Text("홈으로 이동", color = Color.White, fontSize = 13.sp) },
                                    onClick = { menuOpen = false; onGoHome?.invoke() },
                                )
                            }
                        }
                    }
                }
                AnimatedVisibility(visible = isLoading && progress in 1..99) {
                    LinearProgressIndicator(
                        progress = { progress / 100f },
                        modifier = Modifier.fillMaxWidth().height(2.dp),
                        color = SolarAmber, trackColor = SolarAmber.copy(0.12f),
                    )
                }
            }
        },
    ) { pad ->
        Box(modifier = modifier.fillMaxSize().padding(pad)) {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { ctx ->
                    WebView(ctx).apply {
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT
                        )
                        addJavascriptInterface(AndroidBridge(ctx, this), "AndroidBridge")
                        webViewClient = object : WebViewClient() {
                            override fun onPageStarted(v: WebView, u: String, f: Bitmap?) {
                                isLoading = true; loadError = false; canGoBack = v.canGoBack()
                            }

                            override fun onPageFinished(v: WebView, u: String) {
                                isLoading = false
                                pageTitle = v.title?.takeIf { it.isNotBlank() } ?: "Blues Market"
                                canGoBack = v.canGoBack()
                            }

                            override fun onReceivedError(v: WebView, req: WebResourceRequest, err: WebResourceError) {
                                if (req.isForMainFrame) {
                                    isLoading = false; loadError = true
                                }
                            }

                            override fun shouldOverrideUrlLoading(v: WebView, req: WebResourceRequest): Boolean {
                                val u = req.url.toString()
                                if (u.startsWith("tel:") || u.startsWith("mailto:")) {
                                    ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(u)))
                                    return true
                                }
                                return false
                            }
                        }
                        webChromeClient = object : WebChromeClient() {
                            override fun onProgressChanged(v: WebView, p: Int) {
                                progress = p
                            }

                            override fun onReceivedTitle(v: WebView, t: String?) {
                                pageTitle = t?.takeIf { it.isNotBlank() } ?: "Blues Market"
                            }
                        }
                        settings.apply {
                            javaScriptEnabled = true; domStorageEnabled = true; databaseEnabled = true
                            useWideViewPort = true; loadWithOverviewMode = true
                            mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                            cacheMode = WebSettings.LOAD_DEFAULT
                            setSupportZoom(false); builtInZoomControls = false
                        }
                        loadUrl(url)
                        webViewRef = this
                    }
                },
                update = { view -> webViewRef = view },
            )

            AnimatedVisibility(
                visible = loadError,
                enter = fadeIn() + slideInVertically(), exit = fadeOut()
            ) {
                Box(
                    modifier = Modifier.fillMaxSize().background(OceanNavy),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.padding(32.dp)
                    ) {
                        Box(
                            modifier = Modifier.size(76.dp).clip(CircleShape)
                                .background(SolarAmber.copy(0.1f))
                                .border(1.dp, SolarAmber.copy(0.22f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.WifiOff, null, tint = SolarAmber, modifier = Modifier.size(34.dp))
                        }
                        Spacer(Modifier.height(18.dp))
                        Text("페이지를 불러올 수 없습니다", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "인터넷 연결을 확인하거나\n잠시 후 다시 시도해 주세요.",
                            color = Color.White.copy(0.48f), fontSize = 13.sp,
                            lineHeight = 20.sp, textAlign = TextAlign.Center
                        )
                        Spacer(Modifier.height(26.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Surface(color = Color.Transparent, shape = RoundedCornerShape(13.dp),
                                border = BorderStroke(0.8.dp, SolarAmber.copy(0.55f)),
                                modifier = Modifier.clickable { loadError = false; webViewRef?.reload() }) {
                                Row(
                                    modifier = Modifier
                                        .background(Brush.linearGradient(listOf(SolarAmber.copy(0.13f), SolarGold.copy(0.07f))))
                                        .padding(horizontal = 22.dp, vertical = 11.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(Icons.Default.Refresh, null, tint = SolarAmber, modifier = Modifier.size(17.dp))
                                    Text("다시 시도", color = SolarAmber, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                            Surface(color = Color.White.copy(0.05f), shape = RoundedCornerShape(13.dp),
                                border = BorderStroke(0.8.dp, Color.White.copy(0.12f)),
                                modifier = Modifier.clickable { onGoHome?.invoke() }) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 22.dp, vertical = 11.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(Icons.Default.Home, null, tint = Color.White.copy(0.6f), modifier = Modifier.size(17.dp))
                                    Text("홈으로", color = Color.White.copy(0.6f), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

class AndroidBridge(private val context: Context, private val webView: WebView) {

    @JavascriptInterface
    fun showToast(msg: String) =
        Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()

    @JavascriptInterface
    fun getUserName(): String =
        FirebaseAuth.getInstance().currentUser?.displayName ?: "Guest"

    @JavascriptInterface
    fun getUserEmail(): String =
        FirebaseAuth.getInstance().currentUser?.email ?: ""

    @JavascriptInterface
    fun openCamera() =
        context.startActivity(Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE))

    @JavascriptInterface
    fun openPhone(number: String) =
        context.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$number")))

    @JavascriptInterface
    fun shareContent(title: String, text: String) {
        val i = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"; putExtra(Intent.EXTRA_SUBJECT, title); putExtra(Intent.EXTRA_TEXT, text)
        }
        context.startActivity(Intent.createChooser(i, "공유하기"))
    }

    @JavascriptInterface
    fun vibrateDevice(ms: Long = 80L) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            (context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager)
                .defaultVibrator.vibrate(VibrationEffect.createOneShot(ms, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            (context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator).let {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                    it.vibrate(VibrationEffect.createOneShot(ms, VibrationEffect.DEFAULT_AMPLITUDE))
                else @Suppress("DEPRECATION") it.vibrate(ms)
            }
        }
    }

    @JavascriptInterface
    fun translateText(text: String, cb: String) {
        try {
            com.bluesmarket.utils.TranslationHelper.translateKRtoVI(text,
                onSuccess = { r -> webView.post { webView.evaluateJavascript("$cb('$r')", null) } },
                onError = { e -> webView.post { webView.evaluateJavascript("$cb('Error')", null) } },
            )
        } catch (_: Exception) {
            webView.post { webView.evaluateJavascript("$cb('Error')", null) }
        }
    }
}
