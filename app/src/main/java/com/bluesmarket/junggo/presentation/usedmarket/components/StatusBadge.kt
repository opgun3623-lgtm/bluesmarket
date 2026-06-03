package com.bluesmarket.junggo.presentation.usedmarket.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bluesmarket.junggo.ui.theme.*

@Composable
fun StatusBadge(status: String, condition: String, isFree: Boolean = false) {
    val (backgroundColor, textColor, label) = when {
        isFree -> Triple(StatusNew.copy(alpha = 0.1f), StatusNew, "나눔")
        status == "RESERVED" -> Triple(Primary.copy(alpha = 0.1f), Primary, "예약중")
        status == "SOLD" -> Triple(StatusSold.copy(alpha = 0.2f), StatusSold, "거래완료")
        condition == "NEW" -> Triple(StatusNew.copy(alpha = 0.1f), StatusNew, "새상품")
        else -> return
    }

    Box(
        modifier = Modifier
            .background(color = backgroundColor, shape = RoundedCornerShape(4.dp))
            .padding(horizontal = 8.dp, vertical = 2.dp)
    ) {
        Text(
            text = label,
            color = textColor,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview
@Composable
fun StatusBadgePreview() {
    StatusBadge(status = "RESERVED", condition = "USED")
}
