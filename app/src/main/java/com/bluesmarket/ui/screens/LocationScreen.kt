package com.bluesmarket.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bluesmarket.ui.theme.*

@Composable
fun LocationScreen(onBack: () -> Unit) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceBetween) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(text = "동네 인증하기", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(text = "뒤로가기", color = OnSurfaceVariant, modifier = Modifier.clickable { onBack() })
            }
            Spacer(modifier = Modifier.height(40.dp))
            Box(modifier = Modifier.size(260.dp).clip(RoundedCornerShape(24.dp)).background(SurfaceContainer), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "📍", fontSize = 48.sp)
                }
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text(text = "진짜 우리 동네 이웃을\n만나보세요", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        }
        Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = Color.Black), modifier = Modifier.fillMaxWidth().height(54.dp), shape = RoundedCornerShape(12.dp)) {
            Text("🎯 현재 위치로 인증하기", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}
