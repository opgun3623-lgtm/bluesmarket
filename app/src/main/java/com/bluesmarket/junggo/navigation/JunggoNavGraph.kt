package com.bluesmarket.junggo.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.bluesmarket.junggo.presentation.itemdetail.ItemDetailScreen
import com.bluesmarket.junggo.presentation.postitems.PostItemScreen
import com.bluesmarket.junggo.presentation.usedmarket.UsedMarketScreen

@Composable
fun JunggoNavGraph(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.UsedMarket.route
    ) {
        // 중고거래 목록
        composable(Screen.UsedMarket.route) {
            UsedMarketScreen(
                onItemClick = { itemId ->
                    navController.navigate(
                        Screen.ItemDetail.createRoute(itemId)
                    )
                },
                onWriteClick = {
                    navController.navigate(Screen.PostItem.route)
                }
            )
        }
        
        // 상품 상세
        composable(
            route = Screen.ItemDetail.route,
            arguments = listOf(
                navArgument(Screen.ItemDetail.ARG_ITEM_ID) {
                    type = NavType.StringType
                }
            )
        ) {
            ItemDetailScreen(
                onBackClick = { navController.popBackStack() },
                onChatClick = { navController.popBackStack() }
            )
        }
        
        // 상품 등록
        composable(Screen.PostItem.route) {
            PostItemScreen(
                onBackClick = { navController.popBackStack() },
                onSubmitSuccess = { 
                    navController.popBackStack() 
                }
            )
        }
    }
}
