package com.bluesmarket.junggo.presentation.usedmarket.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.bluesmarket.junggo.data.model.UsedItem
import com.bluesmarket.junggo.ui.theme.*
import java.text.NumberFormat
import java.util.*

@Composable
fun UsedItemListItem(
    item: UsedItem,
    isLiked: Boolean,
    onItemClick: () -> Unit,
    onLikeClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onItemClick)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            // Image
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(SurfaceVariant)
            ) {
                AsyncImage(
                    model = item.imageUrls.firstOrNull(),
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                
                if (item.status == "SOLD") {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Black.copy(alpha = 0.5f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "거래완료",
                            color = Color.White,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .height(100.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        StatusBadge(status = item.status, condition = item.condition, isFree = item.isFree)
                        if (item.status != "AVAILABLE" || item.condition == "NEW" || item.isFree) {
                            Spacer(modifier = Modifier.width(4.dp))
                        }
                        Text(
                            text = item.title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = OnSurface,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            modifier = Modifier.size(12.dp),
                            tint = Color.Gray
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = "${item.location} · ${formatTime(item.createdAt)}",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    if (item.isFree) {
                        Text(
                            text = "무료 나눔 🌱",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = StatusNew
                        )
                    } else {
                        Text(
                            text = formatPrice(item.price),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Primary
                        )
                    }

                    // Stats
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        if (item.chatCount > 0) {
                            StatItem(icon = Icons.Outlined.ChatBubbleOutline, count = item.chatCount)
                        }
                        if (item.likeCount > 0) {
                            StatItem(icon = Icons.Outlined.FavoriteBorder, count = item.likeCount)
                        }
                    }
                }
            }
        }

        // Like Button (Top Right)
        IconButton(
            onClick = onLikeClick,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = 12.dp, y = (-12).dp)
        ) {
            Icon(
                imageVector = if (isLiked) Icons.Default.Favorite else Icons.Outlined.FavoriteBorder,
                contentDescription = null,
                tint = if (isLiked) Error else StatusSold,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun StatItem(icon: androidx.compose.ui.graphics.vector.ImageVector, count: Int) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.padding(start = 8.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            modifier = Modifier.size(13.dp),
            tint = Color.Gray
        )
        Spacer(modifier = Modifier.width(2.dp))
        Text(text = count.toString(), fontSize = 12.sp, color = Color.Gray)
    }
}

private fun formatPrice(price: Long): String {
    val formatter = NumberFormat.getCurrencyInstance(Locale.KOREA)
    return formatter.format(price).replace("₩", "") + "원"
}

private fun formatTime(createdAt: Long): String {
    // Simple logic for preview/prototype
    return "방금 전"
}

@Preview(showBackground = true, backgroundColor = 0xFF0E141A)
@Composable
fun UsedItemListItemPreview() {
    UsedItemListItem(
        item = UsedItem(title = "맥북 프로 M3", price = 2500000, location = "즈엉동"),
        isLiked = true,
        onItemClick = {},
        onLikeClick = {}
    )
}
