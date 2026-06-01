package com.bluesmarket.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.bluesmarket.ui.theme.*

@Composable
fun HomeScreen(
    onNavigateToCoupon: () -> Unit,
    onNavigateToLocation: () -> Unit,
) {
    // 1. Language State Management
    var currentLanguage by remember { mutableStateOf(AppLanguage.KR) }
    val strings = translations[currentLanguage]!!

    fun toggleLanguage() {
        val nextIndex = (AppLanguage.entries.indexOf(currentLanguage) + 1) % AppLanguage.entries.size
        currentLanguage = AppLanguage.entries[nextIndex]
    }

    Scaffold(
        containerColor = OceanNavy,
        topBar = {
            BluesMarketTopBar(
                currentLanguage = currentLanguage,
                onLanguageToggle = { toggleLanguage() }
            )
        },
        bottomBar = { BluesMarketBottomBar(strings) },
        floatingActionButton = { BluesMarketFAB() },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            // 2. Immersive Hero Banner
            HeroBanner(strings)

            Spacer(modifier = Modifier.height(32.dp))

            // Service Quick Access Grid
            ServiceGrid(strings, onNavigateToCoupon, onNavigateToLocation)

            Spacer(modifier = Modifier.height(40.dp))

            // 3. Popular Listings
            PopularListings(strings)

            Spacer(modifier = Modifier.height(100.dp)) // Padding for BottomNav
        }
    }
}

@Composable
fun BluesMarketTopBar(
    currentLanguage: AppLanguage,
    onLanguageToggle: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Menu, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(12.dp))
            AsyncImage(
                model = "https://lh3.googleusercontent.com/aida-public/AB6AXuD6xpta1tn0bASUFzjTWbF7N0lCxc_JCKE-Cw9hOTQXCWYHNRbooysj6WDuFHDdhm1_OsDCZQgM_UH5xWaZ7r191ElKnDcdHuZBGYE8qzj0AcY3rMnDJEz4hkyUqhJ6y6UybP5ZeJCjDKfsLptITT6CYcwOfolzxWyEt-A1g6Sm7ReLS9_rIL74ymLmf_n7YcAbpl4nRS-2MASDBbFTCSI7X41PPt736uApbawnod-QLhOrvjQzWWYc20Ip74M-RjfgJmI-lL32FB4",
                contentDescription = "Logo",
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Blues Market",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold // Sora Font placeholder
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            // Language Switcher
            Surface(
                color = Color.White.copy(alpha = 0.1f),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .padding(end = 12.dp)
                    .clickable { onLanguageToggle() }
            ) {
                Text(
                    text = currentLanguage.label,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Icon(Icons.Default.Notifications, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color.Gray)
            )
        }
    }
}

@Composable
fun HeroBanner(strings: AppStrings) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(420.dp)
    ) {
        AsyncImage(
            model = "https://lh3.googleusercontent.com/aida-public/AB6AXuAFlNT9ZdRlLp1fnjWaoadRwdKi0ly4y9VnWflp3K9BaAzqouR8OsAbyUXS5ydyT6CMIZxKcFPWLi1iFeSKX3vapSrI98jGN6zgzBGRzQIHNmufkgo28sAKlcFzre_vON89tMt5UDse0KZDo5hq0lu3oyk9Y4Woxqh86itVWiW8bN5SCuc-akuBaq004dBPQ89_Fs28EnM3ABoLBHOfUnBxfV5EmhHVLdJ0qSryJSzdPbXwlihMUZ6_yP9ia-iF3EYrs2tLu9Mqg80",
            contentDescription = "Hero",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        // Premium Gradient Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(OceanNavy.copy(alpha = 0.7f), Color.Transparent, OceanNavy),
                        startY = 0f
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(24.dp)
        ) {
            Surface(
                color = SolarAmber,
                shape = RoundedCornerShape(4.dp),
                modifier = Modifier.padding(bottom = 12.dp)
            ) {
                Text(
                    text = strings.localSpotlight,
                    color = OceanNavy,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                )
            }
            Text(
                text = strings.heroTitle,
                color = Color.White,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 40.sp
            )
        }
    }
}

@Composable
fun ServiceGrid(
    strings: AppStrings,
    onNavigateToCoupon: () -> Unit,
    onNavigateToLocation: () -> Unit
) {
    val services = strings.services
    
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        services.chunked(3).forEach { row ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEach { service ->
                    val onClick = if (service == services[0]) onNavigateToLocation else onNavigateToCoupon
                    ServiceItem(service, onClick, modifier = Modifier.weight(1f))
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun ServiceItem(name: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .shadow(
                elevation = 15.dp,
                shape = RoundedCornerShape(32.dp),
                spotColor = SolarAmber.copy(alpha = 0.2f),
                ambientColor = SolarAmber.copy(alpha = 0.2f)
            )
            .clip(RoundedCornerShape(32.dp))
            .background(SurfaceContainer)
            .clickable { onClick() }
            .border(0.5.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(32.dp)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "✨", fontSize = 24.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = name, color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
fun PopularListings(strings: AppStrings) {
    val items = strings.popularItems
    
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = strings.popularListings, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text(text = strings.seeAll, color = SolarAmber, fontSize = 13.sp)
        }
        
        Spacer(modifier = Modifier.height(20.dp))
        
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            items.chunked(2).forEach { row ->
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    row.forEach { title ->
                        GlassCard(title, modifier = Modifier.weight(1f), dateLabel = strings.dateLabel)
                    }
                }
            }
        }
    }
}

@Composable
fun GlassCard(title: String, modifier: Modifier = Modifier, dateLabel: String) {
    Box(
        modifier = modifier
            .height(200.dp)
            .shadow(8.dp, RoundedCornerShape(24.dp))
            .background(
                Brush.linearGradient(listOf(Color(0x662F352C), Color(0x991A2026))),
                shape = RoundedCornerShape(24.dp)
            )
            .border(1.dp, Color(0x1AFFBA20), RoundedCornerShape(24.dp))
            .padding(16.dp)
    ) {
        Column {
            Box(modifier = Modifier.fillMaxWidth().height(100.dp).background(Color.White.copy(alpha = 0.05f), RoundedCornerShape(16.dp)))
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = title, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Text(text = dateLabel, color = OnSurfaceVariant, fontSize = 11.sp)
        }
        
        // Pulse Badge for Expert
        if (title.contains("디자이너") || title.contains("Designer")) {
            PulseBadge(modifier = Modifier.align(Alignment.BottomEnd))
        }
    }
}

@Composable
fun PulseBadge(modifier: Modifier) {
    val infiniteTransition = rememberInfiniteTransition()
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f, targetValue = 1.3f,
        animationSpec = infiniteRepeatable(tween(1000), RepeatMode.Reverse)
    )
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.5f, targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(1000), RepeatMode.Reverse)
    )

    Box(modifier = modifier.size(20.dp), contentAlignment = Alignment.Center) {
        Box(modifier = Modifier.fillMaxSize().graphicsLayer(scaleX = scale, scaleY = scale).background(SolarAmber.copy(alpha = alpha), CircleShape))
        Box(modifier = Modifier.size(8.dp).background(SolarAmber, CircleShape))
    }
}

@Composable
fun BluesMarketBottomBar(strings: AppStrings) {
    Surface(
        color = OceanNavy.copy(alpha = 0.8f),
        modifier = Modifier.blur(10.dp).fillMaxWidth()
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
            tonalElevation = 0.dp
        ) {
            val items = strings.bottomNavItems
            items.forEachIndexed { index, item ->
                NavigationBarItem(
                    selected = index == 0,
                    onClick = {},
                    icon = { Icon(Icons.Default.Home, contentDescription = null, tint = if (index == 0) SolarAmber else Color.White.copy(alpha = 0.5f)) },
                    label = { Text(item, fontSize = 10.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = SolarAmber,
                        selectedTextColor = SolarAmber,
                        unselectedIconColor = Color.White.copy(alpha = 0.5f),
                        unselectedTextColor = Color.White.copy(alpha = 0.5f),
                        indicatorColor = Color.Transparent
                    )
                )
            }
        }
    }
}

@Composable
fun BluesMarketFAB() {
    FloatingActionButton(
        onClick = {},
        containerColor = Color.Transparent,
        elevation = FloatingActionButtonDefaults.elevation(0.dp),
        modifier = Modifier
            .size(64.dp)
            .shadow(
                elevation = 20.dp,
                shape = RoundedCornerShape(24.dp),
                spotColor = SolarGold.copy(alpha = 0.6f)
            )
            .background(
                Brush.linearGradient(listOf(SolarAmber, SolarGold)),
                shape = RoundedCornerShape(24.dp)
            )
    ) {
        Icon(Icons.Default.Add, contentDescription = null, tint = OceanNavy, modifier = Modifier.size(32.dp))
    }
}

// --- Localization Setup ---

enum class AppLanguage(val label: String) {
    KR("KR"), EN("EN"), VI("VI"), RU("RU"), ZH("ZH")
}

data class AppStrings(
    val heroTitle: String,
    val localSpotlight: String,
    val services: List<String>,
    val popularListings: String,
    val seeAll: String,
    val popularItems: List<String>,
    val dateLabel: String,
    val bottomNavItems: List<String>
)

val translations = mutableStateMapOf(
    AppLanguage.KR to AppStrings(
        heroTitle = "푸꾸옥의 노을이\n당신의 일상이 되는 곳,\n블루스 마켓",
        localSpotlight = "Local Spotlight",
        services = listOf("마켓", "중고거래", "구인구직", "전문가", "렌탈", "커뮤니티"),
        popularListings = "Popular Listings",
        seeAll = "전체보기 →",
        popularItems = listOf("필름 카메라 세트", "프리랜서 디자이너 모집", "프리미엄 슈가애플 5kg", "미사용 요가 매트"),
        dateLabel = "Phu Quoc • 오늘",
        bottomNavItems = listOf("홈", "마켓", "중고거래", "구인", "커뮤니티")
    ),
    AppLanguage.EN to AppStrings(
        heroTitle = "Where Phu Quoc Sunset\nBecomes Your Daily Life,\nBlues Market",
        localSpotlight = "Local Spotlight",
        services = listOf("Market", "Second-hand", "Jobs", "Experts", "Rental", "Community"),
        popularListings = "Popular Listings",
        seeAll = "See All →",
        popularItems = listOf("Film Camera Set", "Freelance Designer", "Premium Sugar Apple", "Unused Yoga Mat"),
        dateLabel = "Phu Quoc • Today",
        bottomNavItems = listOf("Home", "Market", "Used", "Jobs", "Community")
    ),
    AppLanguage.VI to AppStrings(
        heroTitle = "Nơi hoàng hôn Phú Quốc\ntrở thành cuộc sống hàng ngày,\nBlues Market",
        localSpotlight = "Điểm sáng địa phương",
        services = listOf("Chợ", "Đồ cũ", "Việc làm", "Chuyên gia", "Cho thuê", "Cộng đồng"),
        popularListings = "Danh sách phổ biến",
        seeAll = "Xem tất cả →",
        popularItems = listOf("Bộ máy ảnh phim", "Tuyển thiết kế tự do", "Mãng cầu xiêm 5kg", "Thảm Yoga mới"),
        dateLabel = "Phú Quốc • Hôm nay",
        bottomNavItems = listOf("Trang chủ", "Chợ", "Đồ cũ", "Việc làm", "Cộng đồng")
    ),
    AppLanguage.RU to AppStrings(
        heroTitle = "Там, где закат Фукуока\nстановится вашей жизнью,\nBlues Market",
        localSpotlight = "Местный прожектор",
        services = listOf("Маркет", "Б/У товары", "Работа", "Эксперты", "Аренда", "Сообщество"),
        popularListings = "Популярные товары",
        seeAll = "Показать все →",
        popularItems = listOf("Фотоаппарат", "Дизайнер фриланс", "Сахарное яблоко 5кг", "Коврик для йоги"),
        dateLabel = "Фукуок • Сегодня",
        bottomNavItems = listOf("Главная", "Маркет", "Б/У", "Работа", "Общение")
    ),
    AppLanguage.ZH to AppStrings(
        heroTitle = "富国岛的落日\n成为你日常生活的地方，\n蓝调市场",
        localSpotlight = "当地焦点",
        services = listOf("市场", "二手交易", "招聘", "专家", "租赁", "社区"),
        popularListings = "热门列表",
        seeAll = "查看全部 →",
        popularItems = listOf("胶片相机套装", "招聘自由设计师", "优质释迦果 5kg", "未使用瑜伽垫"),
        dateLabel = "富国岛 • 今天",
        bottomNavItems = listOf("首页", "市场", "二手", "招聘", "社区")
    )
)
