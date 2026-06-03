package com.bluesmarket.junggo.presentation.itemdetail

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.bluesmarket.junggo.presentation.itemdetail.components.BottomActionBar
import com.bluesmarket.junggo.presentation.itemdetail.components.ImagePager
import com.bluesmarket.junggo.presentation.itemdetail.components.SellerInfoRow
import com.bluesmarket.junggo.presentation.usedmarket.components.StatusBadge
import com.bluesmarket.junggo.ui.theme.*
import java.text.NumberFormat
import java.util.*

@Composable
fun ItemDetailScreen(
    onBackClick: () -> Unit,
    onChatClick: () -> Unit,
    viewModel: ItemDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize().background(Background)) {
        if (uiState.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = Primary
            )
        } else if (uiState.error != null) {
            Text(
                text = uiState.error ?: "오류가 발생했습니다",
                color = Error,
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            uiState.item?.let { item ->
                Scaffold(
                    bottomBar = {
                        BottomActionBar(
                            isLiked = uiState.isLiked,
                            isFree = item.isFree,
                            price = item.price,
                            onLikeClick = { viewModel.toggleLike() },
                            onChatClick = onChatClick,
                            onBuyClick = { /* Handle buy */ }
                        )
                    },
                    containerColor = Background
                ) { innerPadding ->
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = innerPadding.calculateBottomPadding())
                    ) {
                        // Image Pager Section
                        item {
                            Box {
                                ImagePager(imageUrls = item.imageUrls)
                                
                                // Overlay Buttons
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp)
                                        .statusBarsPadding(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    IconButton(
                                        onClick = onBackClick,
                                        modifier = Modifier
                                            .background(Color.Black.copy(alpha = 0.3f), CircleShape)
                                    ) {
                                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = Color.White)
                                    }
                                    
                                    Row {
                                        IconButton(
                                            onClick = { },
                                            modifier = Modifier
                                                .background(Color.Black.copy(alpha = 0.3f), CircleShape)
                                        ) {
                                            Icon(Icons.Default.Share, contentDescription = null, tint = Color.White)
                                        }
                                        Spacer(modifier = Modifier.width(8.dp))
                                        IconButton(
                                            onClick = { },
                                            modifier = Modifier
                                                .background(Color.Black.copy(alpha = 0.3f), CircleShape)
                                        ) {
                                            Icon(Icons.Default.MoreVert, contentDescription = null, tint = Color.White)
                                        }
                                    }
                                }
                            }
                        }

                        // Seller Info Section
                        item {
                            SellerInfoRow(
                                sellerName = item.sellerName,
                                location = item.location,
                                avatar = item.sellerAvatar,
                                temperature = item.sellerTemperature,
                                onSellerClick = { }
                            )
                        }

                        // Product Detail Section
                        item {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    StatusBadge(status = item.status, condition = item.condition, isFree = item.isFree)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(text = item.category, fontSize = 12.sp, color = StatusSold)
                                }
                                
                                Spacer(modifier = Modifier.height(12.dp))
                                
                                Text(
                                    text = item.title,
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = OnSurface
                                )
                                
                                Spacer(modifier = Modifier.height(8.dp))
                                
                                if (item.isFree) {
                                    Text(
                                        text = "무료 나눔 🌱",
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = StatusNew
                                    )
                                } else {
                                    Text(
                                        text = formatPrice(item.price),
                                        fontSize = 24.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Primary
                                    )
                                }
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                HorizontalDivider(color = Color.White.copy(alpha = 0.05f))
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                Text(
                                    text = item.description,
                                    fontSize = 14.sp,
                                    lineHeight = 1.7.sp,
                                    color = OnSurface
                                )
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                // Tags (Simple Row for now)
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    item.tags.forEach { tag ->
                                        Surface(
                                            color = Color.White.copy(alpha = 0.05f),
                                            shape = RoundedCornerShape(4.dp)
                                        ) {
                                            Text(
                                                text = "#$tag",
                                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                                fontSize = 12.sp,
                                                color = StatusSold
                                            )
                                        }
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                Text(
                                    text = "조회 ${item.viewCount} · 관심 ${item.likeCount} · 2시간 전",
                                    fontSize = 12.sp,
                                    color = StatusSold
                                )
                                
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                // Price Negotiation Hint
                                if (item.isPriceNegotiable) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .border(1.dp, Primary.copy(alpha = 0.15f), RoundedCornerShape(10.dp))
                                            .background(Primary.copy(alpha = 0.06f), RoundedCornerShape(10.dp))
                                            .padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(Icons.Default.Lightbulb, contentDescription = null, tint = Primary, modifier = Modifier.size(20.dp))
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Text(
                                            text = "이 상품은 가격 제안이 가능해요.",
                                            fontSize = 13.sp,
                                            color = Primary
                                        )
                                    }
                                }
                                
                                Spacer(modifier = Modifier.height(80.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun formatPrice(price: Long): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale.KOREA)
    return formatter.format(price).replace("₩", "") + "원"
}

@Preview
@Composable
fun ItemDetailScreenPreview() {
    BluesMarketjunggoTheme {
        // ItemDetailScreen needs a ViewModel, difficult to preview without mock or FakeViewModel
    }
}
