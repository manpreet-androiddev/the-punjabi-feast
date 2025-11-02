package com.app.thepunjabifeast.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector
import com.app.thepunjabifeast.R

sealed class RailDestination(
    val route: String,
    val label: String,
     val icon: Int,
    val contentDescription: String
) {
    object Pizza : RailDestination("pizza", "Pizza", R.drawable.ic_pizza, "Pizza")
    object Burger : RailDestination("burger", "Burger", R.drawable.ic_burger, "Burger")
    object Sandwich : RailDestination("sandwich", "Sandwich", R.drawable.ic_sandwich, "Sandwich")
    object Pasta : RailDestination("pasta", "Pasta", R.drawable.ic_pasta, "Pasta")
    object Shakes : RailDestination("shakes", "Shakes", R.drawable.ic_shake, "Shakes")
    object Wraps : RailDestination("wraps", "Wraps", R.drawable.ic_wrap, "Wraps")

    override fun toString(): String = label

    companion object {
        val railDestination: List<RailDestination> = listOf(
            Pizza, Burger, Sandwich, Pasta, Shakes, Wraps
        )
    }
}

enum class DestinationGroup { BOTTOM, RAIL }

sealed class DestinationIcon {
    data class Vector(val icon: ImageVector) : DestinationIcon()
    data class Drawable(val resId: Int) : DestinationIcon()
}

sealed class AppDestination(
    val route: String,
    val label: String,
    val icon: DestinationIcon,
    val group: DestinationGroup,
    val contentDescription: String
) {
    // Bottom nav destinations
    object Home : AppDestination("home", "Home", DestinationIcon.Vector(Icons.Filled.Home), DestinationGroup.BOTTOM,"Home")
     object Menu : AppDestination("menu", "Menu", DestinationIcon.Vector(Icons.Filled.RestaurantMenu), DestinationGroup.BOTTOM, "Menu")
     object Cart : AppDestination("cart", "Cart", DestinationIcon.Vector(Icons.Filled.ShoppingCart), DestinationGroup.BOTTOM, "Cart")
     object Account : AppDestination("account", "Account", DestinationIcon.Vector(Icons.Filled.PersonPin), DestinationGroup.BOTTOM, "Account")

    // Rail nav destinations (menus)
     object Pizza : AppDestination("pizza", "Pizza", DestinationIcon.Drawable(R.drawable.ic_pizza), DestinationGroup.RAIL, "Pizza")
     object Burger : AppDestination("burger", "Burger", DestinationIcon.Drawable(R.drawable.ic_burger), DestinationGroup.RAIL,"Burger")
     object Sandwich : AppDestination("sandwich", "Sandwich", DestinationIcon.Drawable(R.drawable.ic_sandwich), DestinationGroup.RAIL,"Sandwich")
     object Pasta : AppDestination("pasta", "Pasta", DestinationIcon.Drawable(R.drawable.ic_pasta), DestinationGroup.RAIL,"Pasta")
     object Shakes : AppDestination("shakes", "Shakes", DestinationIcon.Drawable(R.drawable.ic_shake), DestinationGroup.RAIL,"Shakes")
     object Wraps : AppDestination("wraps", "Wraps", DestinationIcon.Drawable(R.drawable.ic_wrap), DestinationGroup.RAIL,"Wraps")

    companion object {
        val bottomDestinations = listOf(Home, Menu, Cart, Account)
        val railDestinations1 = listOf(Pizza, Burger, Sandwich, Pasta, Shakes, Wraps)
    }
}
