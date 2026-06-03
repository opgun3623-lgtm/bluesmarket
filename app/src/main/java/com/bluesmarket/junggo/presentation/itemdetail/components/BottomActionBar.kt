package com.bluesmarket.junggo.presentation.itemdetail.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bluesmarket.junggo.ui.theme.*
import java.text.NumberFormat
import java.util.*

@Composable
fun BottomActionBar(
    isLiked: Boolean,
    isFree: Boolean,
    price: Long,
    onLikeClick: () -> Unit,
    onChatClick: () -> Unit,
    onBuyClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Surface,
        tonalElevation = 8.dp
    ) {
        Column {
            HorizontalDivider(color = Color.White.copy(alpha = 0.05f))
            Row(
                modifier = Modifier
                    .padding(horizontal = 16.dp, vertical = 12.dp)
                    .navigationBarsPadding(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Like Button
                IconButton(
                    onClick = onLikeClick,
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            color = Color.White.copy(alpha = 0.05f),
                            shape = RoundedCornerShape(12.dp)
                        )
                ) {
                    Icon(
                        imageVector = if (isLiked) Icons.Default.Favorite else Icons.Outlined.FavoriteBorder,
                        contentDescription = null,
                        tint = if (isLiked) Error else StatusSold,
                        modifier = Modifier.size(24.dp)
                    )
                }

                // Chat Button
                OutlinedButton(
                    onClick = onChatClick,
                    modifier = Modifier
                        .height(48.dp)
                        .weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Primary.copy(alpha = 0.3f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Primary)
                ) {
                    Text("채팅하기", fontWeight = FontWeight.Bold)
                }

                // Buy Button
                Button(
                    onClick = onBuyClick,
                    modifier = Modifier
                        .height(48.dp)
                        .weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Primary,
                        contentColor = Color(0xFF0E141A)
                    )
                ) {
                    Text("구매하기", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Preview
@Composable
fun BottomActionBarPreview() {
    BottomActionBar(
        isLiked = false,
        isFree = false,
        price = 30000,
        onLikeClick = {},
        onChatClick = {},
        onBuyClick = {}
    )
}
