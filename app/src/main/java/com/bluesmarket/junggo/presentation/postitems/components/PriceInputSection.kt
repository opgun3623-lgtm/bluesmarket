package com.bluesmarket.junggo.presentation.postitems.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bluesmarket.junggo.ui.theme.Primary

@Composable
fun PriceInputSection(
    price: String,
    isFree: Boolean,
    isPriceNegotiable: Boolean,
    onPriceChange: (String) -> Unit,
    onFreeToggle: () -> Unit,
    onNegotiableToggle: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = price,
            onValueChange = onPriceChange,
            enabled = !isFree,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("가격을 입력해주세요", color = Color.Gray) },
            suffix = { Text("VND", color = Color.Gray, fontWeight = FontWeight.Bold) },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            shape = RoundedCornerShape(10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White.copy(alpha = 0.05f),
                unfocusedContainerColor = Color.White.copy(alpha = 0.05f),
                disabledContainerColor = Color.White.copy(alpha = 0.02f),
                focusedBorderColor = Primary.copy(alpha = 0.4f),
                unfocusedBorderColor = Color.White.copy(alpha = 0.08f)
            )
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ToggleChip(
                label = "💬 협의가능",
                isSelected = isPriceNegotiable,
                onClick = onNegotiableToggle
            )
            ToggleChip(
                label = "🎁 무료나눔",
                isSelected = isFree,
                onClick = onFreeToggle
            )
        }
    }
}

@Composable
private fun ToggleChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .background(
                color = if (isSelected) Primary.copy(alpha = 0.15f) else Color.White.copy(alpha = 0.05f),
                shape = RoundedCornerShape(999.dp)
            )
            .border(
                width = 1.dp,
                color = if (isSelected) Primary else Color.White.copy(alpha = 0.08f),
                shape = RoundedCornerShape(999.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = if (isSelected) Primary else Color.Gray,
            fontSize = 13.sp,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Preview
@Composable
fun PriceInputSectionPreview() {
    PriceInputSection(
        price = "150000",
        isFree = false,
        isPriceNegotiable = true,
        onPriceChange = {},
        onFreeToggle = {},
        onNegotiableToggle = {}
    )
}
