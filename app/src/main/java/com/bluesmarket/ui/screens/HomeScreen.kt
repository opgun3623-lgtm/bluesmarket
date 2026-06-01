package com.bluesmarket.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.bluesmarket.ui.theme.*

// ─────────────────────────────────────────────────────────────────────────────
//  언어 열거형
// ─────────────────────────────────────────────────────────────────────────────
enum class AppLanguage(val displayLabel: String, val flag: String) {
    KR("한국어", "🇰🇷"), VI("Tiếng Việt", "🇻🇳"),
    EN("English", "🇺🇸"), JA("日本語", "🇯🇵")
}

// ─────────────────────────────────────────────────────────────────────────────
//  데이터 모델
// ─────────────────────────────────────────────────────────────────────────────
data class ServiceItem(
    val key: String, val labelKr: String, val labelVi: String, val labelEn: String,
    val icon: ImageVector, val color: Color,
)
data class ListingItem(
    val id: String, val title: String, val price: String,
    val category: String, val catColor: Color, val location: String,
    val timeAgo: String, val imageUrl: String, val views: Int, val chats: Int,
)
data class ExpertItem(
    val name: String, val specialty: String,
    val rating: Float, val reviews: Int, val imageUrl: String,
)

// ─────────────────────────────────────────────────────────────────────────────
//  샘플 데이터
// ─────────────────────────────────────────────────────────────────────────────
private val SERVICES = listOf(
    ServiceItem("market",    "마켓",    "Chợ",        "Market",    Icons.Default.Store,         MarketColor),
    ServiceItem("flea",      "중고거래", "Đồ cũ",      "Used",      Icons.Default.Refresh,       FleaColor),
    ServiceItem("jobs",      "구인구직", "Việc làm",   "Jobs",      Icons.Default.Work,          JobsColor),
    ServiceItem("expert",    "전문가",   "Chuyên gia", "Experts",   Icons.Default.Verified,      ExpertColor),
    ServiceItem("rental",    "렌탈",    "Cho thuê",   "Rental",    Icons.Default.DirectionsCar, RentalColor),
    ServiceItem("community", "커뮤니티", "Cộng đồng",  "Community", Icons.Default.Groups,        CommunityColor),
)
private val LISTINGS = listOf(
    ListingItem("l1", "필름 카메라 세트", "2,160,000 ₫", "Flea", FleaColor, "즈엉동", "2시간 전",
        "https://images.unsplash.com/photo-1452780212940-6f5c0d14d848?w=400&q=80", 184, 5),
    ListingItem("l2", "프리랜서 디자이너 모집", "협의 후 결정", "Jobs", JobsColor, "소나시", "어제",
        "https://images.unsplash.com/photo-1561070791-2526d30994b5?w=400&q=80", 295, 14),
    ListingItem("l3", "프리미엄 슈가애플 5kg", "450,000 ₫", "Market", MarketColor, "로컬팜", "4시간 전",
        "https://images.unsplash.com/photo-1619566636858-adf3ef46400b?w=400&q=80", 122, 3),
    ListingItem("l4", "혼다 비전 110 렌탈", "120,000 ₫/일", "Rental", RentalColor, "즈엉동", "오늘",
        "https://images.unsplash.com/photo-1558981403-c5f9899a28bc?w=400&q=80", 310, 25),
)
private val EXPERTS = listOf(
    ExpertItem("이미나", "비즈니스 컨설팅", 4.9f, 120,
        "https://images.unsplash.com/photo-1551836022-deb4988cc6c0?w=200&q=80"),
    ExpertItem("박준혁", "부동산 컨설팅", 4.8f, 87,
        "https://images.unsplash.com/photo-1560250097-0b93528c311a?w=200&q=80"),
    ExpertItem("홍기준", "현지 투어 가이드", 4.9f, 215,
        "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=200&q=80"),
)

// ─────────────────────────────────────────────────────────────────────────────
//  HomeScreen  ← 메인 진입 화면
// ─────────────────────────────────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onNavigateToWebView:    (String) -> Unit,
    onNavigateToOcr:        () -> Unit,
    onNavigateToTranslator: () -> Unit,
    onNavigateToSearch:     () -> Unit,
    onNavigateToSettings:   () -> Unit,
    onNavigateToCoupon:     () -> Unit,
    onNavigateToLocation:   () -> Unit,
) {
    var currentLang     by remember { mutableStateOf(AppLanguage.KR) }
    var langMenuOpen    by remember { mutableStateOf(false) }
    var drawerOpen      by remember { mutableStateOf(false) }
    var searchQuery     by remember { mutableStateOf("") }
    var selectedTab     by remember { mutableStateOf(0) }  // 하단 탭 인덱스
    val bookmarkedIds   = remember { mutableStateOf(setOf<String>()) }
    val scrollState     = rememberScrollState()

    // 햄버거 드로어
    if (drawerOpen) {
        HamburgerDrawer(
            lang            = currentLang,
            onClose         = { drawerOpen = false },
            onNavigateOcr           = { drawerOpen = false; onNavigateToOcr() },
            onNavigateTranslator    = { drawerOpen = false; onNavigateToTranslator() },
            onNavigateSearch        = { drawerOpen = false; onNavigateToSearch() },
            onNavigateSettings      = { drawerOpen = false; onNavigateToSettings() },
            onNavigateCoupon        = { drawerOpen = false; onNavigateToCoupon() },
            onNavigateLocation      = { drawerOpen = false; onNavigateToLocation() },
            onNavigateWebView       = { key -> drawerOpen = false; onNavigateToWebView(key) },
        )
    }

    Scaffold(
        containerColor = OceanNavy,
        topBar = {
            HomeTopBar(
                lang        = currentLang,
                langOpen    = langMenuOpen,
                onHamburger = { drawerOpen = true },
                onLangClick = { langMenuOpen = true },
                onLangDismiss = { langMenuOpen = false },
                onLangSelect  = { currentLang = it; langMenuOpen = false },
                onSearchClick = onNavigateToSearch,
                onOcrClick    = onNavigateToOcr,
            )
        },
        bottomBar = {
            HomeBottomBar(
                selectedTab  = selectedTab,
                lang         = currentLang,
                onTabSelect  = { idx ->
                    selectedTab = idx
                    when (idx) {
                        1 -> onNavigateToWebView("market")
                        2 -> onNavigateToWebView("flea")
                        3 -> onNavigateToWebView("jobs")
                        4 -> onNavigateToWebView("community")
                    }
                },
            )
        },
        floatingActionButton = {
            HomeFAB(onClick = onNavigateToCoupon)
        },
    ) { pad ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(pad)
                .verticalScroll(scrollState)
        ) {
            // 1. 히어로 배너
            HeroBanner(lang = currentLang)

            // 2. 빠른 기능 바 (OCR, 번역, 검색)
            QuickActionBar(
                onOcr        = onNavigateToOcr,
                onTranslate  = onNavigateToTranslator,
                onSearch     = onNavigateToSearch,
                modifier     = Modifier.padding(horizontal = 16.dp),
            )

            Spacer(Modifier.height(8.dp))

            // 3. 서비스 그리드
            ServiceGrid(lang = currentLang, onSelect = onNavigateToWebView)

            // 4. 프로모 배너
            PromoBanner(onClick = onNavigateToLocation)
            Spacer(Modifier.height(16.dp))

            // 5. 검색바
            HomeSearchBar(
                query         = searchQuery,
                onQueryChange = { searchQuery = it },
                onSearch      = onNavigateToSearch,
                modifier      = Modifier.padding(horizontal = 16.dp),
            )
            Spacer(Modifier.height(24.dp))

            // 6. 인기 거래 목록
            SectionHeader(
                title    = if (currentLang == AppLanguage.VI) "Danh sách phổ biến"
                           else if (currentLang == AppLanguage.EN) "Popular Listings"
                           else "인기 거래 목록",
                subtitle = if (currentLang == AppLanguage.VI) "Hàng hot nhất hôm nay"
                           else if (currentLang == AppLanguage.EN) "Hottest items right now"
                           else "지금 푸꾸옥에서 가장 핫한 아이템",
                onSeeAll = { onNavigateToWebView("market") },
            )

            val filtered = LISTINGS.filter {
                searchQuery.isBlank() ||
                it.title.contains(searchQuery, true) ||
                it.location.contains(searchQuery, true)
            }
            ListingsGrid(
                items        = filtered,
                bookmarkedIds= bookmarkedIds.value,
                onBookmark   = { id ->
                    bookmarkedIds.value = if (bookmarkedIds.value.contains(id))
                        bookmarkedIds.value - id else bookmarkedIds.value + id
                },
                onItemClick  = { onNavigateToWebView("market") },
                modifier     = Modifier.padding(horizontal = 16.dp),
            )

            Spacer(Modifier.height(32.dp))

            // 7. 이달의 전문가
            SectionHeader(
                title    = if (currentLang == AppLanguage.EN) "Expert of the Month"
                           else "이달의 전문가",
                subtitle = "Verified Partners",
                onSeeAll = { onNavigateToWebView("expert") },
            )
            ExpertRow(
                experts     = EXPERTS,
                onItemClick = { onNavigateToWebView("expert") },
                modifier    = Modifier.padding(start = 16.dp),
            )
            Spacer(Modifier.height(120.dp))
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  TopBar
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun HomeTopBar(
    lang: AppLanguage, langOpen: Boolean,
    onHamburger: () -> Unit, onLangClick: () -> Unit,
    onLangDismiss: () -> Unit, onLangSelect: (AppLanguage) -> Unit,
    onSearchClick: () -> Unit, onOcrClick: () -> Unit,
) {
    Surface(color = OceanNavy.copy(alpha = 0.96f), modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth().statusBarsPadding()
                .padding(horizontal = 6.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // 햄버거 메뉴
            IconButton(onClick = onHamburger) {
                Icon(Icons.Default.Menu, "메뉴", tint = Color.White, modifier = Modifier.size(24.dp))
            }

            // 로고
            Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(30.dp).clip(RoundedCornerShape(9.dp))
                        .background(Brush.linearGradient(listOf(SolarAmber, SolarGold))),
                    contentAlignment = Alignment.Center,
                ) { Text("BM", color = Color(0xFF1A0F00), fontSize = 11.sp, fontWeight = FontWeight.ExtraBold) }
                Spacer(Modifier.width(8.dp))
                Column {
                    Text("Blues Market", color = SolarAmber, fontSize = 14.sp, fontWeight = FontWeight.Bold, lineHeight = 15.sp)
                    Text("PHU QUOC", color = OnSurfaceVariant.copy(0.5f), fontSize = 7.sp, letterSpacing = 1.sp)
                }
            }

            // OCR 카메라 버튼
            IconButton(onClick = onOcrClick) {
                Icon(Icons.Default.DocumentScanner, "OCR 스캔", tint = SolarAmber.copy(0.85f), modifier = Modifier.size(22.dp))
            }

            // 검색 버튼
            IconButton(onClick = onSearchClick) {
                Icon(Icons.Default.Search, "검색", tint = Color.White.copy(0.8f), modifier = Modifier.size(22.dp))
            }

            // 언어 드롭다운
            Box {
                Surface(
                    color = Color.White.copy(0.07f),
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(0.5.dp, SolarAmber.copy(0.22f)),
                    modifier = Modifier.clickable(onClick = onLangClick),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    ) {
                        Text(lang.flag, fontSize = 11.sp)
                        Spacer(Modifier.width(3.dp))
                        Text(lang.name, color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
                DropdownMenu(expanded = langOpen, onDismissRequest = onLangDismiss,
                    modifier = Modifier.background(Color(0xFF1E2630))) {
                    AppLanguage.entries.forEach { l ->
                        DropdownMenuItem(
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(l.flag, fontSize = 13.sp)
                                    Spacer(Modifier.width(8.dp))
                                    Text(l.displayLabel, color = if (l == lang) SolarAmber else OnSurfaceText, fontSize = 13.sp)
                                    if (l == lang) { Spacer(Modifier.width(6.dp)); Icon(Icons.Default.Check, null, tint = SolarAmber, modifier = Modifier.size(13.dp)) }
                                }
                            },
                            onClick = { onLangSelect(l) },
                        )
                    }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  햄버거 드로어
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun HamburgerDrawer(
    lang: AppLanguage,
    onClose: () -> Unit,
    onNavigateOcr: () -> Unit,
    onNavigateTranslator: () -> Unit,
    onNavigateSearch: () -> Unit,
    onNavigateSettings: () -> Unit,
    onNavigateCoupon: () -> Unit,
    onNavigateLocation: () -> Unit,
    onNavigateWebView: (String) -> Unit,
) {
    // 전체 화면 반투명 오버레이
    Box(modifier = Modifier.fillMaxSize()) {
        // 배경 클릭 시 닫기
        Box(
            modifier = Modifier.fillMaxSize()
                .background(Color.Black.copy(alpha = 0.6f))
                .clickable(onClick = onClose)
        )

        // 드로어 패널 (왼쪽에서 슬라이드)
        Column(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(0.78f)
                .align(Alignment.CenterStart)
                .background(
                    Brush.verticalGradient(listOf(Color(0xFF0E141A), Color(0xFF161C22)))
                )
                .border(BorderStroke(0.5.dp, SolarAmber.copy(0.15f)),
                    RoundedCornerShape(topEnd = 20.dp, bottomEnd = 20.dp))
                .clip(RoundedCornerShape(topEnd = 20.dp, bottomEnd = 20.dp))
                .verticalScroll(rememberScrollState())
        ) {
            // 헤더
            Box(
                modifier = Modifier.fillMaxWidth()
                    .background(Brush.horizontalGradient(listOf(SolarAmber.copy(0.12f), Color.Transparent)))
                    .padding(20.dp)
            ) {
                Column {
                    Spacer(Modifier.statusBarsPadding())
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(48.dp).clip(RoundedCornerShape(14.dp))
                                .background(Brush.linearGradient(listOf(SolarAmber, SolarGold))),
                            contentAlignment = Alignment.Center,
                        ) { Text("BM", color = Color(0xFF1A0F00), fontSize = 18.sp, fontWeight = FontWeight.ExtraBold) }
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("Blues Market", color = SolarAmber, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold)
                            Text("Phu Quoc, Vietnam", color = OnSurfaceVariant.copy(0.6f), fontSize = 11.sp)
                        }
                        Spacer(Modifier.weight(1f))
                        IconButton(onClick = onClose) {
                            Icon(Icons.Default.Close, "닫기", tint = Color.White.copy(0.5f))
                        }
                    }
                }
            }

            Spacer(Modifier.height(8.dp))

            // ── 주요 기능 섹션 ──────────────────────────────────
            DrawerSectionLabel("주요 기능")

            DrawerItem(Icons.Default.DocumentScanner, "OCR 텍스트 스캔", "카메라로 텍스트 인식",
                SolarAmber, onClick = onNavigateOcr)
            DrawerItem(Icons.Default.Translate, "번역기", "한↔베↔영 실시간 번역",
                Color(0xFF64B5F6), onClick = onNavigateTranslator)
            DrawerItem(Icons.Default.Search, "통합 검색", "마켓 전체 검색",
                Color(0xFF4DB6AC), onClick = onNavigateSearch)

            Spacer(Modifier.height(8.dp))
            DrawerDivider()

            // ── 카테고리 섹션 ──────────────────────────────────
            DrawerSectionLabel("카테고리")

            DrawerItem(Icons.Default.Store,         "마켓",    "로컬 신선식품·생필품",    MarketColor,    onClick = { onNavigateWebView("market") })
            DrawerItem(Icons.Default.Refresh,       "중고거래", "이웃 간 중고 거래",        FleaColor,      onClick = { onNavigateWebView("flea") })
            DrawerItem(Icons.Default.Work,          "구인구직", "현지 일자리 매칭",         JobsColor,      onClick = { onNavigateWebView("jobs") })
            DrawerItem(Icons.Default.Verified,      "전문가",   "검증된 로컬 전문가",       ExpertColor,    onClick = { onNavigateWebView("expert") })
            DrawerItem(Icons.Default.DirectionsCar, "렌탈",    "오토바이·자전거 렌탈",     RentalColor,    onClick = { onNavigateWebView("rental") })
            DrawerItem(Icons.Default.Groups,        "커뮤니티", "동네 소식·정보 공유",      CommunityColor, onClick = { onNavigateWebView("community") })

            Spacer(Modifier.height(8.dp))
            DrawerDivider()

            // ── 내 활동 섹션 ──────────────────────────────────
            DrawerSectionLabel("내 활동")

            DrawerItem(Icons.Default.LocalActivity, "쿠폰함", "내 쿠폰 및 혜택",
                Color(0xFFFF7043), onClick = onNavigateCoupon)
            DrawerItem(Icons.Default.LocationOn, "동네 인증", "현재 위치 등록",
                Color(0xFFF48FB1), onClick = onNavigateLocation)

            Spacer(Modifier.height(8.dp))
            DrawerDivider()

            // ── 설정 섹션 ──────────────────────────────────────
            DrawerSectionLabel("앱 설정")

            DrawerItem(Icons.Default.Settings, "설정", "알림·언어·앱 정보",
                MutedBlue, onClick = onNavigateSettings)

            Spacer(Modifier.height(40.dp))

            // 앱 버전
            Text(
                "Blues Market v1.0.0",
                color = Color.White.copy(0.2f),
                fontSize = 10.sp,
                modifier = Modifier.padding(start = 20.dp, bottom = 24.dp),
            )
        }
    }
}

@Composable
private fun DrawerSectionLabel(text: String) {
    Text(
        text,
        color = SolarAmber.copy(0.5f),
        fontSize = 10.sp,
        fontWeight = FontWeight.Bold,
        letterSpacing = 1.2.sp,
        modifier = Modifier.padding(start = 20.dp, top = 12.dp, bottom = 4.dp),
    )
}

@Composable
private fun DrawerDivider() {
    Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp).height(0.5.dp)
        .background(Color.White.copy(0.07f)))
}

@Composable
private fun DrawerItem(
    icon: ImageVector, title: String, subtitle: String,
    iconColor: Color, onClick: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier.size(38.dp).clip(RoundedCornerShape(11.dp))
                .background(iconColor.copy(0.12f))
                .border(0.5.dp, iconColor.copy(0.25f), RoundedCornerShape(11.dp)),
            contentAlignment = Alignment.Center,
        ) { Icon(icon, null, tint = iconColor, modifier = Modifier.size(20.dp)) }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = OnSurfaceText, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(subtitle, color = MutedBlue.copy(0.7f), fontSize = 11.sp)
        }
        Icon(Icons.Default.ChevronRight, null, tint = Color.White.copy(0.2f), modifier = Modifier.size(16.dp))
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  빠른 기능 바 (OCR / 번역 / 검색)
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun QuickActionBar(
    onOcr: () -> Unit, onTranslate: () -> Unit, onSearch: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        QuickActionChip(Icons.Default.DocumentScanner, "OCR 스캔", SolarAmber, Modifier.weight(1f), onOcr)
        QuickActionChip(Icons.Default.Translate, "번역기", Color(0xFF64B5F6), Modifier.weight(1f), onTranslate)
        QuickActionChip(Icons.Default.Search, "검색", Color(0xFF4DB6AC), Modifier.weight(1f), onSearch)
    }
}

@Composable
private fun QuickActionChip(
    icon: ImageVector, label: String, color: Color,
    modifier: Modifier = Modifier, onClick: () -> Unit,
) {
    Surface(
        color = color.copy(0.1f),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(0.7.dp, color.copy(0.28f)),
        modifier = modifier.clickable(onClick = onClick),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(5.dp))
            Text(label, color = color, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  히어로 배너
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun HeroBanner(lang: AppLanguage) {
    val lines = when (lang) {
        AppLanguage.VI -> listOf("Nơi hoàng hôn Phú Quốc", "Trở thành cuộc sống,", "Blues Market")
        AppLanguage.EN -> listOf("Where Phu Quoc Sunset", "Becomes Your Daily Life,", "Blues Market")
        AppLanguage.JA -> listOf("フーコックの夕日が", "あなたの日常になる場所、", "Blues Market")
        else           -> listOf("푸꾸옥의 노을이", "당신의 일상이 되는 곳,", "Blues Market")
    }
    val sub = when (lang) {
        AppLanguage.VI -> "Vượt qua các giao dịch, sẻ chia sự ấm áp của hòn đảo."
        AppLanguage.EN -> "Beyond transactions. Discover local island stories."
        AppLanguage.JA -> "単なる取引を超え、島の温もりを分かち合おう。"
        else           -> "단순한 거래를 넘어, 섬의 온기를 나누는 이야기."
    }
    val inf = rememberInfiniteTransition(label = "p")
    val pa by inf.animateFloat(initialValue = 1f, targetValue = 0.3f,
        animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Reverse), label = "pa")

    Box(modifier = Modifier.fillMaxWidth().height(420.dp)) {
        AsyncImage(
            model = "https://lh3.googleusercontent.com/aida-public/AB6AXuAFlNT9ZdRlLp1fnjWaoadRwdKi0ly4y9VnWflp3K9BaAzqouR8OsAbyUXS5ydyT6CMIZxKcFPWLi1iFeSKX3vapSrI98jGN6zgzBGRzQIHNmufkgo28sAKlcFzre_vON89tMt5UDse0KZDo5hq0lu3oyk9Y4Woxqh86itVWiW8bN5SCuc-akuBaq004dBPQ89_Fs28EnM3ABoLBHOfUnBxfV5EmhHVLdJ0qSryJSzdPbXwlihMUZ6_yP9ia-iF3EYrs2tLu9Mqg80",
            contentDescription = null, contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(modifier = Modifier.fillMaxSize().background(
            Brush.verticalGradient(0f to OceanNavy.copy(0.5f), 0.35f to Color.Transparent, 0.65f to OceanNavy.copy(0.55f), 1f to OceanNavy)
        ))
        Column(modifier = Modifier.align(Alignment.BottomStart).padding(start = 20.dp, end = 20.dp, bottom = 20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.width(32.dp).height(1.5.dp).background(SolarAmber.copy(alpha = pa)))
                Spacer(Modifier.width(8.dp))
                Text("LOCAL SPOTLIGHT · PHU QUOC", color = SolarAmber, fontSize = 9.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            }
            Spacer(Modifier.height(8.dp))
            lines.forEach { line ->
                Text(line,
                    color = if (line == "Blues Market") SolarAmber else Color.White,
                    fontSize = if (line == "Blues Market") 28.sp else 24.sp,
                    fontWeight = FontWeight.ExtraBold, lineHeight = 30.sp, letterSpacing = (-0.5).sp)
            }
            Spacer(Modifier.height(8.dp))
            Text(sub, color = Color.White.copy(0.7f), fontSize = 12.sp, lineHeight = 18.sp)
            Spacer(Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                HeroBadge("🌴 No.1 마켓"); HeroBadge("🔥 실시간")
            }
        }
    }
}

@Composable
private fun HeroBadge(text: String) {
    Surface(color = SolarAmber.copy(0.14f), shape = RoundedCornerShape(20.dp),
        border = BorderStroke(0.7.dp, SolarAmber.copy(0.32f))) {
        Text(text, color = SolarAmber, fontSize = 10.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  서비스 그리드 (6개 카테고리)
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun ServiceGrid(lang: AppLanguage, onSelect: (String) -> Unit) {
    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
        SERVICES.chunked(3).forEach { row ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { svc ->
                    ServiceCell(svc, lang, { onSelect(svc.key) }, Modifier.weight(1f))
                }
            }
            Spacer(Modifier.height(10.dp))
        }
    }
}

@Composable
private fun ServiceCell(item: ServiceItem, lang: AppLanguage, onClick: () -> Unit, modifier: Modifier) {
    val label = when (lang) { AppLanguage.VI -> item.labelVi; AppLanguage.EN -> item.labelEn; else -> item.labelKr }
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier.clickable(onClick = onClick)) {
        Box(modifier = Modifier.fillMaxWidth().aspectRatio(1f)
            .shadow(8.dp, RoundedCornerShape(20.dp), spotColor = item.color.copy(0.12f))
            .clip(RoundedCornerShape(20.dp)).background(Color.White.copy(0.04f))
            .border(0.7.dp, item.color.copy(0.22f), RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center) {
            Icon(item.icon, label, tint = item.color, modifier = Modifier.size(26.dp))
        }
        Spacer(Modifier.height(5.dp))
        Text(label, color = OnSurfaceText.copy(0.85f), fontSize = 11.sp, fontWeight = FontWeight.SemiBold,
            maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  프로모 배너
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun PromoBanner(onClick: () -> Unit) {
    Surface(color = Color.Transparent, shape = RoundedCornerShape(16.dp),
        border = BorderStroke(0.7.dp, SolarAmber.copy(0.22f)),
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).clickable(onClick = onClick)) {
        Row(modifier = Modifier.background(Brush.horizontalGradient(listOf(SolarAmber.copy(0.10f), OceanNavy)))
            .padding(horizontal = 16.dp, vertical = 13.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Text("🌅", fontSize = 20.sp)
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("신규 가입 혜택 — 첫 거래 수수료 0%", color = SolarAmber, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                Text("지금 블루스 마켓에 합류하세요", color = OnSurfaceVariant.copy(0.75f), fontSize = 11.sp)
            }
            Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = SolarAmber, modifier = Modifier.size(17.dp))
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  검색바
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun HomeSearchBar(
    query: String, onQueryChange: (String) -> Unit,
    onSearch: () -> Unit, modifier: Modifier = Modifier,
) {
    Surface(color = Color(0xFF161C22).copy(0.95f), shape = RoundedCornerShape(14.dp),
        border = BorderStroke(0.7.dp, SolarAmber.copy(0.18f)),
        modifier = modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Search, null, tint = SolarAmber.copy(0.7f), modifier = Modifier.size(19.dp))
            Spacer(Modifier.width(9.dp))
            BasicTextField(
                value = query, onValueChange = onQueryChange,
                modifier = Modifier.weight(1f), singleLine = true,
                textStyle = TextStyle(color = OnSurfaceText, fontSize = 13.sp),
                cursorBrush = SolidColor(SolarAmber),
                decorationBox = { inner ->
                    if (query.isEmpty()) Text("마켓, 중고거래, 구인구직 검색...", color = OnSurfaceVariant.copy(0.4f), fontSize = 13.sp)
                    inner()
                },
            )
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }, modifier = Modifier.size(18.dp)) {
                    Icon(Icons.Default.Close, null, tint = SolarAmber.copy(0.6f), modifier = Modifier.size(14.dp))
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  섹션 헤더
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun SectionHeader(title: String, subtitle: String, onSeeAll: (() -> Unit)? = null) {
    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
        Column {
            Text(title, color = SolarAmber, fontSize = 17.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.3).sp)
            Text(subtitle, color = OnSurfaceVariant.copy(0.6f), fontSize = 11.sp)
        }
        if (onSeeAll != null) {
            Row(verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clickable(onClick = onSeeAll).padding(4.dp)) {
                Text("전체보기", color = SolarAmber.copy(0.8f), fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Icon(Icons.Default.ChevronRight, null, tint = SolarAmber.copy(0.8f), modifier = Modifier.size(15.dp))
            }
        }
    }
    Spacer(Modifier.height(10.dp))
}

// ─────────────────────────────────────────────────────────────────────────────
//  거래 목록 그리드
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun ListingsGrid(
    items: List<ListingItem>, bookmarkedIds: Set<String>,
    onBookmark: (String) -> Unit, onItemClick: (ListingItem) -> Unit, modifier: Modifier = Modifier,
) {
    if (items.isEmpty()) {
        Box(modifier = modifier.fillMaxWidth().padding(28.dp), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.SearchOff, null, tint = OnSurfaceVariant.copy(0.25f), modifier = Modifier.size(36.dp))
                Spacer(Modifier.height(8.dp))
                Text("검색 결과가 없습니다", color = OnSurfaceVariant.copy(0.35f), fontSize = 13.sp)
            }
        }
        return
    }
    Column(modifier = modifier) {
        items.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(11.dp)) {
                row.forEach { item ->
                    ListingCard(item, bookmarkedIds.contains(item.id),
                        { onBookmark(item.id) }, { onItemClick(item) }, Modifier.weight(1f))
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
            Spacer(Modifier.height(11.dp))
        }
    }
}

@Composable
private fun ListingCard(
    item: ListingItem, isBookmarked: Boolean,
    onBookmark: () -> Unit, onClick: () -> Unit, modifier: Modifier = Modifier,
) {
    Surface(color = Color.Transparent, shape = RoundedCornerShape(14.dp),
        border = BorderStroke(0.6.dp, SolarAmber.copy(0.09f)),
        modifier = modifier.shadow(6.dp, RoundedCornerShape(14.dp)).clickable(onClick = onClick)) {
        Column(modifier = Modifier.background(Brush.linearGradient(listOf(NavyMid.copy(0.8f), OceanNavy.copy(0.95f))))) {
            Box(modifier = Modifier.fillMaxWidth().aspectRatio(4f / 3f)) {
                AsyncImage(model = item.imageUrl, contentDescription = item.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize().clip(RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp)))
                // 카테고리 배지
                Surface(color = item.catColor.copy(0.85f), shape = RoundedCornerShape(6.dp),
                    modifier = Modifier.align(Alignment.TopStart).padding(6.dp)) {
                    Text(item.category, color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 5.dp, vertical = 2.dp))
                }
                // 북마크 버튼
                Surface(color = Color(0xFF0E141A).copy(0.72f), shape = RoundedCornerShape(7.dp),
                    border = BorderStroke(0.5.dp, Color.White.copy(0.1f)),
                    modifier = Modifier.align(Alignment.TopEnd).padding(6.dp).size(26.dp).clickable(onClick = onBookmark)) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Icon(if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            null, tint = if (isBookmarked) SolarAmber else Color.White.copy(0.4f),
                            modifier = Modifier.size(13.dp))
                    }
                }
            }
            Column(modifier = Modifier.padding(9.dp)) {
                Text(item.title, color = OnSurfaceText, fontSize = 11.sp, fontWeight = FontWeight.Bold,
                    maxLines = 2, overflow = TextOverflow.Ellipsis, lineHeight = 15.sp)
                Spacer(Modifier.height(3.dp))
                Text(item.price, color = SolarAmber, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
                Spacer(Modifier.height(5.dp))
                Row(verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.LocationOn, null, tint = MutedBlue.copy(0.45f), modifier = Modifier.size(10.dp))
                        Text(item.location, color = MutedBlue.copy(0.5f), fontSize = 9.sp)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Visibility, null, tint = MutedBlue.copy(0.38f), modifier = Modifier.size(10.dp))
                            Text(item.views.toString(), color = MutedBlue.copy(0.4f), fontSize = 9.sp)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.ChatBubbleOutline, null, tint = MutedBlue.copy(0.38f), modifier = Modifier.size(10.dp))
                            Text(item.chats.toString(), color = MutedBlue.copy(0.4f), fontSize = 9.sp)
                        }
                    }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  전문가 가로 스크롤
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun ExpertRow(experts: List<ExpertItem>, onItemClick: (ExpertItem) -> Unit, modifier: Modifier = Modifier) {
    LazyRow(modifier = modifier, horizontalArrangement = Arrangement.spacedBy(11.dp),
        contentPadding = PaddingValues(end = 16.dp)) {
        items(experts) { expert ->
            Surface(color = Color(0xFF1A2026), shape = RoundedCornerShape(14.dp),
                border = BorderStroke(0.6.dp, SolarAmber.copy(0.15f)),
                modifier = Modifier.width(140.dp).shadow(5.dp, RoundedCornerShape(14.dp)).clickable { onItemClick(expert) }) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(12.dp)) {
                    Box {
                        AsyncImage(model = expert.imageUrl, contentDescription = expert.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(60.dp).clip(CircleShape).border(1.5.dp, SolarAmber.copy(0.35f), CircleShape))
                        Surface(color = SolarAmber, shape = CircleShape,
                            modifier = Modifier.size(17.dp).align(Alignment.BottomEnd).border(1.5.dp, Color(0xFF1A2026), CircleShape)) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                                Icon(Icons.Default.Check, null, tint = Color(0xFF1A0F00), modifier = Modifier.size(9.dp))
                            }
                        }
                    }
                    Spacer(Modifier.height(7.dp))
                    Text(expert.name, color = OnSurfaceText, fontSize = 12.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(expert.specialty, color = MutedBlue.copy(0.6f), fontSize = 9.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Spacer(Modifier.height(5.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, null, tint = SolarAmber, modifier = Modifier.size(11.dp))
                        Spacer(Modifier.width(2.dp))
                        Text("${expert.rating}", color = SolarAmber, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                        Text(" (${expert.reviews}+)", color = MutedBlue.copy(0.45f), fontSize = 9.sp)
                    }
                }
            }
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  하단 네비게이션 바
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun HomeBottomBar(selectedTab: Int, lang: AppLanguage, onTabSelect: (Int) -> Unit) {
    data class Tab(val icon: ImageVector, val kr: String, val vi: String, val en: String)
    val tabs = listOf(
        Tab(Icons.Default.Home,    "홈",    "Trang chủ", "Home"),
        Tab(Icons.Default.Store,   "마켓",  "Chợ",       "Market"),
        Tab(Icons.Default.Refresh, "중고",  "Đồ cũ",     "Used"),
        Tab(Icons.Default.Work,    "구인",  "Việc làm",  "Jobs"),
        Tab(Icons.Default.Groups,  "커뮤니티", "Cộng đồng", "Community"),
    )
    val topLine = SolarAmber.copy(alpha = 0.12f)
    NavigationBar(
        containerColor = OceanNavy.copy(0.97f), tonalElevation = 0.dp,
        modifier = Modifier.drawBehind {
            drawLine(topLine, Offset(0f, 0f), Offset(size.width, 0f), strokeWidth = 1.dp.toPx())
        },
    ) {
        tabs.forEachIndexed { idx, tab ->
            val label = when (lang) { AppLanguage.VI -> tab.vi; AppLanguage.EN -> tab.en; else -> tab.kr }
            NavigationBarItem(
                selected = selectedTab == idx,
                onClick  = { onTabSelect(idx) },
                icon     = { Icon(tab.icon, label, modifier = Modifier.size(21.dp)) },
                label    = { Text(label, fontSize = 9.sp, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                colors   = NavigationBarItemDefaults.colors(
                    selectedIconColor   = SolarAmber, selectedTextColor   = SolarAmber,
                    unselectedIconColor = Color.White.copy(0.36f), unselectedTextColor = Color.White.copy(0.36f),
                    indicatorColor      = SolarAmber.copy(0.1f),
                ),
            )
        }
    }
}

// ─────────────────────────────────────────────────────────────────────────────
//  FAB
// ─────────────────────────────────────────────────────────────────────────────
@Composable
fun HomeFAB(onClick: () -> Unit) {
    Box(
        modifier = Modifier.size(56.dp)
            .shadow(16.dp, RoundedCornerShape(17.dp), spotColor = SolarAmber.copy(0.42f))
            .clip(RoundedCornerShape(17.dp))
            .background(Brush.linearGradient(listOf(SolarAmber, SolarGold)))
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) { Icon(Icons.Default.Add, "등록", tint = Color(0xFF1A0F00), modifier = Modifier.size(28.dp)) }
}
