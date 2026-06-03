package com.bluesmarket.junggo.navigation

sealed class Screen(val route: String) {
    object UsedMarket : Screen("used_market")
    object ItemDetail : Screen("item_detail/{itemId}") {
        fun createRoute(itemId: String) = "item_detail/$itemId"
        const val ARG_ITEM_ID = "itemId"
    }
    object PostItem : Screen("post_item")
}
