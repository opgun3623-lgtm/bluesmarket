package com.bluesmarket.junggo.presentation.usedmarket.components

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bluesmarket.junggo.ui.theme.Primary

@Composable
fun FilterBar(
    onlyAvailable: Boolean,
    onToggleAvailable: () -> Unit,
    onSortClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Only Available Toggle
        Row(
            modifier = Modifier
                .border(
                    width = 1.dp,
                    color = if (onlyAvailable) Primary else Color.White.copy(alpha = 0.07f),
                    shape = RoundedCornerShape(999.dp)
                )
                .clickable { onToggleAvailable() }
                .padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = if (onlyAvailable) Primary else Color.Gray
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "거래가능만",
                color = if (onlyAvailable) Primary else Color.Gray,
                fontSize = 12.sp
            )
        }

        // Sort Button
        Row(
            modifier = Modifier
                .clickable { onSortClick() }
                .padding(horizontal = 4.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Sort,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
                tint = Color.Gray
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = "최신순",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}

@Preview
@Composable
fun FilterBarPreview() {
    FilterBar(onlyAvailable = true, onToggleAvailable = {}, onSortClick = {})
}
