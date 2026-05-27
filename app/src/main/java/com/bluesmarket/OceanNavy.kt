package com.bluesmarket

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ==========================================
// 1. 블루스 마켓 전역 디자인 시스템 컬러 정의
// ==========================================
val OceanNavy = Color(0xFF0E141A)         // 배경 다크 네이비
val SurfaceContainer = Color(0xFF1A2026)   // 카드 배경 어두운 회색
val SolarAmber = Color(0xFFFFBA20)         // 핵심 포인트 앰버 골드
val SolarGold = Color(0xFFFF8A00)          // 서브 오렌지 컬러
val OnSurfaceText = Color(0xFFDDE3EB)      // 메인 밝은 글자색
val OnSurfaceVariant = Color(0xFFD5C4AB)   // 보조 연한 글자색

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                BluesMarketAppNavigation()
            }
        }
    }
}

// ==========================================
// 2. 간단한 화면 이동(Navigation) 제어 시스템
// ==========================================
@Composable
fun BluesMarketAppNavigation() {
    // 현재 보고 있는 화면 상태 관리 ("home", "coupon", "location")
    var currentScreen by remember { mutableStateOf("home") }

    Box(modifier = Modifier.fillMaxSize().background(OceanNavy)) {
        // 현재 라우팅 상태에 따라 화면을 다르게 렌더링
        when (currentScreen) {
            "home" -> HomeScreen(
                onNavigateToCoupon = { currentScreen = "coupon" },
                onNavigateToLocation = { currentScreen = "location" }
            )
            "coupon" -> CouponScreen(onBack = { currentScreen = "home" })
            "location" -> LocationScreen(onBack = { currentScreen = "home" })
        }
    }
}

// ==========================================
// 3. 메인 홈 화면 UI Components (1000013668.jpg 기반)
// ==========================================
@Composable
fun HomeScreen(onNavigateToCoupon: () -> Unit, onNavigateToLocation: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        // 상단 타이틀 배너 (그라디언트 배경)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(Color(0xFF1F252C), OceanNavy)
                    )
                )
                .padding(24.dp)
        ) {
            Column(modifier = Modifier.align(Alignment.BottomStart)) {
                Text(
                    text = "— LOCAL SPOTLIGHT",
                    color = SolarAmber,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "푸꾸옥의 태양 아래,\n우리의 마켓이 열립니다.",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    lineHeight = 34.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "블루스 마켓에서 로컬 전문가와 중고 거래, 새로운 일자리를 한 번에 만나보세요. 푸꾸옥의 라이프스타일을 완성하는 모든 것.",
                    color = OnSurfaceVariant,
                    fontSize = 13.sp,
                    lineHeight = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 카테고리 퀵 메뉴 버튼 모음
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            val menus = listOf("마켓", "중고거래", "구인구직", "전문가", "커뮤니티")
            menus.forEach { menu ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.clickable {
                        // 특정 카테고리 클릭 시 테스트용 화면 전환 예시
                        if (menu == "마켓") onNavigateToCoupon()
                    }
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(SurfaceContainer),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = "👜", fontSize = 18.sp)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = menu, color = OnSurfaceText, fontSize = 11.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // 하단 퀵 이동 데모용 버튼 배치
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Button(
                onClick = onNavigateToLocation,
                colors = ButtonDefaults.buttonColors(containerColor = SolarGold),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("📍 동네 인증 화면 테스트하기", color = Color.White)
            }

            Button(
                onClick = onNavigateToCoupon,
                colors = ButtonDefaults.buttonColors(containerColor = SurfaceContainer),
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("🎟️ 나의 쿠폰함 화면 테스트하기", color = OnSurfaceText)
            }
        }
    }
}

// ==========================================
// 4. 나의 쿠폰함 화면 UI (1000013678.jpg 기반)
// ==========================================
@Composable
fun CouponScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "나의 쿠폰함", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(
                text = "닫기 X",
                color = SolarAmber,
                modifier = Modifier.clickable { onBack() },
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = "보유하신 쿠폰을 확인하고 혜택을 누리세요.", color = OnSurfaceVariant, fontSize = 14.sp)

        Spacer(modifier = Modifier.height(24.dp))

        // 쿠폰 코드 등록 박스
        Card(
            colors = CardDefaults.cardColors(containerColor = SurfaceContainer),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "🎫 쿠폰 코드 등록", color = Color.White, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(12.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .background(Color(0xFF252B32), RoundedCornerShape(8.dp))
                        .padding(horizontal = 12.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(text = "쿠폰 코드를 입력해 주세요", color = OnSurfaceVariant, fontSize = 13.sp)
                }
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = SolarGold),
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("등록하기", color = Color.White)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // 보유 쿠폰 리스트 아이템 예시
        Card(
            colors = CardDefaults.cardColors(containerColor = SurfaceContainer),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = "신규 가입 웰컴", color = SolarAmber, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(text = "첫 구매 감사 쿠폰", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(text = "~ 2026.12.31 까지", color = OnSurfaceVariant, fontSize = 11.sp)
                }
                Text(text = "20%", color = SolarAmber, fontSize = 28.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

// ==========================================
// 5. 동네 인증 화면 UI (1000013680.jpg 기반)
// ==========================================
@Composable
fun LocationScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "동네 인증하기", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = "뒤로가기", color = OnSurfaceVariant, modifier = Modifier.clickable { onBack() })
            }

            Spacer(modifier = Modifier.height(40.dp))

            // 중앙 상징 그래픽 상자 (원래 지도가 나타나는 위치)
            Box(
                modifier = Modifier
                    .size(260.dp)
                    .clip(RoundedCornerShape(24.dp))
                    .background(SurfaceContainer),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "📍", fontSize = 48.sp)
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = "[ 지도 프리뷰 영역 ]", color = OnSurfaceVariant, fontSize = 12.sp)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "진짜 우리 동네 이웃을\n만나보세요",
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 28.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "현재 위치로 동네를 인증해 주세요.\n블루스 마켓은 이웃 간의 신뢰를 위해\n실제 거주지 인증을 권장합니다.",
                color = OnSurfaceVariant,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                lineHeight = 20.sp
            )
        }

        // 하단 고정 인증 버튼
        Button(
            onClick = { /* 실제 기기 GPS 권한 요청 연동부 */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("🎯 현재 위치로 인증하기", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}