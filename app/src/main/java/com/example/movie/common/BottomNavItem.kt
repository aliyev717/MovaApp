package com.example.movie.common

import androidx.annotation.DrawableRes
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.movie.R
import com.example.movie.ui.theme.Gray20
import com.example.movie.ui.theme.Purple83
import com.example.movie.ui.theme.Red21

data class BottomNavItem(
    val title: String,
    @DrawableRes val icon: Int,
    val badgeCount: Int = 0
)

val bottomNavItems = listOf(
    BottomNavItem(title = "Home", icon = R.drawable.home_nav_bar),
    BottomNavItem(title = "Explore", icon = R.drawable.explore_nav_bar),
    BottomNavItem(title = "My List", icon = R.drawable.mylist_nav_bar),
    BottomNavItem(title = "Download", icon = R.drawable.download_nav_bar),
    BottomNavItem(title = "Profile", icon = R.drawable.profile_nav_bar)
)

@Composable
fun AppBottomNavBar(
    items: List<BottomNavItem>,
    selectedIndex: Int,
    onItemClick: (Int) -> Unit
) {
    NavigationBar(containerColor = Gray20) {
        items.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = selectedIndex == index,
                onClick = { onItemClick(index) },
                icon = {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = item.title
                    )
                },
                label = { Text(text = item.title, fontSize = 10.sp) },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.Transparent,
                    selectedIconColor = Red21,
                    unselectedIconColor = Purple83,
                    selectedTextColor = Red21,
                    unselectedTextColor = Purple83
                )
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun PreviewNav() {
    val items = listOf(
        BottomNavItem(title = "Home", icon = R.drawable.home_nav_bar),
        BottomNavItem(title = "Explore", icon = R.drawable.explore_nav_bar),
        BottomNavItem(title = "Cart", icon = R.drawable.mylist_nav_bar),
        BottomNavItem(title = "Offer", icon = R.drawable.download_nav_bar),
        BottomNavItem(title = "Account", icon = R.drawable.profile_nav_bar)
    )
    AppBottomNavBar(items = items, selectedIndex = 4, onItemClick = {})
}