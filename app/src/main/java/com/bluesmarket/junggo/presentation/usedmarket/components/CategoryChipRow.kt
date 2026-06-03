package com.bluesmarket.junggo.presentation.usedmarket.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bluesmarket.junggo.data.model.ItemCategory
import com.bluesmarket.junggo.ui.theme.*

@Composable
fun CategoryChipRow(
    selectedCategory: String,
    onCategorySelected: (String) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(ItemCategory.values()) { category ->
            val isSelected = selectedCategory == category.label
            val chipLabel = if (category == ItemCategory.ALL) category.label else "${category.emoji}${category.label}"
            
            Box(
                modifier = Modifier
                    .background(
                        color = if (isSelected) Primary else Color.White.copy(alpha = 0.05f),
                        shape = RoundedCornerShape(999.dp)
                    )
                    .then(
                        if (!isSelected) Modifier.border(
                            width = 1.dp,
                            color = Primary.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(999.dp)
                        ) else Modifier
                    )
                    .clickable { onCategorySelected(category.label) }
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Text(
                    text = chipLabel,
                    color = if (isSelected) OnPrimary else Color.Gray,
                    fontSize = 13.sp
                )
            }
        }
    }
}

@Preview
@Composable
fun CategoryChipRowPreview() {
    CategoryChipRow(selectedCategory = "전체", onCategorySelected = {})
}
