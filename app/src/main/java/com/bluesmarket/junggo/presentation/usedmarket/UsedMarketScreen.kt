package com.bluesmarket.junggo.presentation.usedmarket

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.bluesmarket.junggo.presentation.usedmarket.components.*
import com.bluesmarket.junggo.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UsedMarketScreen(
    onItemClick: (String) -> Unit,
    onWriteClick: () -> Unit,
    viewModel: UsedMarketViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "즈엉동 · 푸꾸옥",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = OnSurface
                        )
                        Icon(
                            imageVector = Icons.Default.KeyboardArrowDown,
                            contentDescription = null,
                            tint = OnSurface
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Search, contentDescription = "검색", tint = OnSurface)
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Outlined.Notifications, contentDescription = "알림", tint = OnSurface)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Background.copy(alpha = 0.85f)
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onWriteClick,
                shape = RoundedCornerShape(18.dp),
                containerColor = Color.Transparent,
                elevation = FloatingActionButtonDefaults.elevation(0.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            brush = Brush.linearGradient(listOf(Primary, AmberDim)),
                            shape = RoundedCornerShape(18.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "글쓰기",
                        tint = Background,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        },
        bottomBar = {
            NavigationBar(
                containerColor = Background,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Outlined.Home, contentDescription = null) },
                    label = { Text("홈") },
                    colors = NavigationBarItemDefaults.colors(unselectedIconColor = StatusSold, unselectedTextColor = StatusSold)
                )
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Filled.Storefront, contentDescription = null) },
                    label = { Text("중고거래") },
                    colors = NavigationBarItemDefaults.colors(selectedIconColor = Primary, selectedTextColor = Primary, indicatorColor = Color.Transparent)
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Outlined.ChatBubbleOutline, contentDescription = null) },
                    label = { Text("채팅") },
                    colors = NavigationBarItemDefaults.colors(unselectedIconColor = StatusSold, unselectedTextColor = StatusSold)
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Outlined.FavoriteBorder, contentDescription = null) },
                    label = { Text("찜") },
                    colors = NavigationBarItemDefaults.colors(unselectedIconColor = StatusSold, unselectedTextColor = StatusSold)
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { },
                    icon = { Icon(Icons.Outlined.Person, contentDescription = null) },
                    label = { Text("나의") },
                    colors = NavigationBarItemDefaults.colors(unselectedIconColor = StatusSold, unselectedTextColor = StatusSold)
                )
            }
        },
        containerColor = Background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            CategoryChipRow(
                selectedCategory = uiState.selectedCategory,
                onCategorySelected = { viewModel.selectCategory(it) }
            )
            
            FilterBar(
                onlyAvailable = uiState.onlyAvailable,
                onToggleAvailable = { viewModel.toggleOnlyAvailable() },
                onSortClick = { }
            )

            Box(modifier = Modifier.fillMaxSize()) {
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
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        item { SectionHeader("오늘 올라온 매물") }
                        items(
                            items = uiState.items,
                            key = { it.id }
                        ) { item ->
                            UsedItemListItem(
                                item = item,
                                isLiked = uiState.likedItemIds.contains(item.id),
                                onItemClick = { onItemClick(item.id) },
                                onLikeClick = { viewModel.toggleLike(item.id) }
                            )
                            HorizontalDivider(color = Color.White.copy(alpha = 0.05f))
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun UsedMarketScreenPreview() {
    BluesMarketjunggoTheme {
        UsedMarketScreen(onItemClick = {}, onWriteClick = {})
    }
}
