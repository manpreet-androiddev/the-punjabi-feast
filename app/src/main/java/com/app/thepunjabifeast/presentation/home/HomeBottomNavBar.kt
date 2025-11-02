package com.app.thepunjabifeast.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.unit.dp
import com.app.thepunjabifeast.R
import com.app.thepunjabifeast.data.BottomBarDestinations
import com.app.thepunjabifeast.presentation.components.navBarCurveShape
import com.app.thepunjabifeast.presentation.components.rememberNavigationItemAnimations

@Composable
fun HomeBottomNavBar(
    bottomUiState: BottomNavUiState,
    onItemSelected: (Int, BottomBarDestinations) -> Unit,
    modifier: Modifier
) {
    Card(
        modifier = modifier
            .height(dimensionResource(R.dimen.navigation_bar_height))
            .padding(horizontal = dimensionResource(R.dimen.padding_20))
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
        shape = RoundedCornerShape(dimensionResource(R.dimen.icon_small)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            bottomUiState.destinations.forEachIndexed { index, destination ->
                NavigationItem(
                    icon = destination.icon,
                    isSelected = bottomUiState.selectedIndex == index,
                    onClick = { onItemSelected(index, destination) },
                    itemIndex = index,
                    selectedIndex = bottomUiState.selectedIndex,
                )
            }

        }
    }
}

@Composable
fun NavigationItem(
    itemIndex: Int,
    selectedIndex: Int,
    icon: ImageVector,
    isSelected: Boolean = false,
    onClick: () -> Unit = {},
) {
    val anim = rememberNavigationItemAnimations(
        isSelected,
        itemIndex,
        selectedIndex,
        dimensionResource(R.dimen.rail_container_height)
    )

    Box(
        modifier = Modifier
            .fillMaxHeight()
            .width(90.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        if (isSelected) {
            Box(
                modifier = Modifier
                    .offset(x = anim.animatedOffset - (itemIndex * 90).dp)
                    .height(46.dp)
                    .fillMaxWidth()
                    .clip(navBarCurveShape())
                    .background(MaterialTheme.colorScheme.surfaceContainerLow),
                contentAlignment = Alignment.TopCenter
            ) {
                Box(
                    modifier = Modifier
                        .size(30.dp)
                        .background(
                            color = MaterialTheme.colorScheme.primary,
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    IconButton(
                        onClick = { onClick() }
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier
                                .size(dimensionResource(R.dimen.padding_20))
                        )
                    }
                }
            }
        } else {
            IconButton(
                onClick = { onClick() }
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier
                        .size(dimensionResource(R.dimen.icon_default))
                        .align(Alignment.Center)
                )
            }
        }
    }
}