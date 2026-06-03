package com.bluesmarket.junggo.presentation.itemdetail.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.bluesmarket.junggo.ui.theme.Primary
import com.bluesmarket.junggo.ui.theme.StatusSold

@Composable
fun SellerInfoRow(
    sellerName: String,
    location: String,
    avatar: String,
    temperature: Float,
    onSellerClick: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clickable(onClick = onSellerClick)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = avatar,
                contentDescription = null,
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White.copy(alpha = 0.1f)),
                contentScale = androidx.compose.ui.layout.ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = sellerName,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Text(
                    text = location,
                    fontSize = 12.sp,
                    color = StatusSold
                )
            }

            // Manner Temperature Chip
            Box(
                modifier = Modifier
                    .border(
                        width = 1.dp,
                        color = Primary.copy(alpha = 0.2f),
                        shape = RoundedCornerShape(999.dp)
                    )
                    .background(
                        color = Primary.copy(alpha = 0.1f),
                        shape = RoundedCornerShape(999.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = "${temperature}°",
                    color = Primary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        HorizontalDivider(color = Color.White.copy(alpha = 0.05f))
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0E141A)
@Composable
fun SellerInfoRowPreview() {
    SellerInfoRow(
        sellerName = "푸꾸옥요정",
        location = "즈엉동",
        avatar = "",
        temperature = 36.5f,
        onSellerClick = {}
    )
}
