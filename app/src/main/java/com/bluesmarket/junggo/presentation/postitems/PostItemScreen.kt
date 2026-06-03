package com.bluesmarket.junggo.presentation.postitems

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.bluesmarket.junggo.data.model.ItemCategory
import com.bluesmarket.junggo.data.model.ItemCondition
import com.bluesmarket.junggo.presentation.postitems.components.PhotoPickerRow
import com.bluesmarket.junggo.presentation.postitems.components.PriceInputSection
import com.bluesmarket.junggo.ui.theme.Background
import com.bluesmarket.junggo.ui.theme.Primary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostItemScreen(
    onBackClick: () -> Unit,
    onSubmitSuccess: () -> Unit,
    viewModel: PostItemViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val scrollState = rememberScrollState()

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickMultipleVisualMedia(maxItems = 10)
    ) { uris ->
        uris.forEach { viewModel.addImage(it) }
    }

    LaunchedEffect(uiState.isSuccess) {
        if (uiState.isSuccess) {
            onSubmitSuccess()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("중고거래 등록", fontSize = 16.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.Close, contentDescription = "닫기")
                    }
                },
                actions = {
                    TextButton(
                        onClick = { viewModel.submit() },
                        enabled = uiState.title.isNotBlank() && !uiState.isLoading,
                        colors = ButtonDefaults.textButtonColors(contentColor = Primary)
                    ) {
                        if (uiState.isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = Primary
                            )
                        } else {
                            Text("완료", fontWeight = FontWeight.Bold)
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Background)
            )
        },
        containerColor = Background
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {
            // Photos
            PhotoPickerRow(
                imageUris = uiState.imageUris,
                onAddPhoto = {
                    photoPickerLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly))
                },
                onRemovePhoto = { viewModel.removeImage(it) }
            )
            
            HorizontalDivider(color = Color.White.copy(alpha = 0.05f))

            // Title
            RegistrationTextField(
                value = uiState.title,
                onValueChange = { viewModel.updateTitle(it) },
                placeholder = "상품명을 입력해주세요"
            )

            HorizontalDivider(color = Color.White.copy(alpha = 0.05f))

            // Category
            Column(modifier = Modifier.padding(vertical = 12.dp)) {
                Text(
                    text = "카테고리",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(ItemCategory.entries) { category ->
                        val isSelected = uiState.category == category.label
                        Box(
                            modifier = Modifier
                                .background(
                                    color = if (isSelected) Primary else Color.White.copy(alpha = 0.05f),
                                    shape = RoundedCornerShape(999.dp)
                                )
                                .clickable { viewModel.selectCategory(category.label) }
                                .padding(horizontal = 14.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = category.label,
                                color = if (isSelected) Color(0xFF0E141A) else Color.Gray,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }

            HorizontalDivider(color = Color.White.copy(alpha = 0.05f))

            // Price
            Spacer(modifier = Modifier.height(16.dp))
            PriceInputSection(
                price = uiState.price,
                isFree = uiState.isFree,
                isPriceNegotiable = uiState.isPriceNegotiable,
                onPriceChange = { viewModel.updatePrice(it) },
                onFreeToggle = { viewModel.setFree(!uiState.isFree) },
                onNegotiableToggle = { /* To implement logic if needed */ }
            )
            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(color = Color.White.copy(alpha = 0.05f))

            // Condition
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "상품 상태", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Color.White)
                Row(
                    modifier = Modifier.padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ItemCondition.entries.forEach { condition ->
                        val isSelected = uiState.condition == condition.label
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .background(
                                    color = if (isSelected) Primary.copy(alpha = 0.15f) else Color.White.copy(alpha = 0.05f),
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .border(
                                    width = 1.dp,
                                    color = if (isSelected) Primary else Color.Transparent,
                                    shape = RoundedCornerShape(8.dp)
                                )
                                .clickable { viewModel.selectCondition(condition.label) }
                                .padding(vertical = 10.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = condition.label,
                                color = if (isSelected) Primary else Color.Gray,
                                fontSize = 12.sp,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            HorizontalDivider(color = Color.White.copy(alpha = 0.05f))

            // Description
            RegistrationTextField(
                value = uiState.description,
                onValueChange = { viewModel.updateDescription(it) },
                placeholder = "상품 상태, 구매 시기, 사용 기간 등 자세히 써주세요 😊",
                singleLine = false,
                minLines = 5
            )

            HorizontalDivider(color = Color.White.copy(alpha = 0.05f))

            // Location
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = Primary, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = uiState.location, color = Color.White, fontSize = 14.sp)
            }
            
            if (uiState.error != null) {
                Text(
                    text = uiState.error ?: "",
                    color = Color.Red,
                    modifier = Modifier.padding(16.dp),
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun RegistrationTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    singleLine: Boolean = true,
    minLines: Int = 1
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text(placeholder, color = Color.Gray, fontSize = 14.sp) },
        singleLine = singleLine,
        minLines = minLines,
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor = Primary,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White
        )
    )
}

@Preview
@Composable
fun PostItemScreenPreview() {
    PostItemScreen(onBackClick = {}, onSubmitSuccess = {})
}
