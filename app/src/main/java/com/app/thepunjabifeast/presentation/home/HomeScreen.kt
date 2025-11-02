package com.app.thepunjabifeast.presentation.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.material3.Text
import kotlinx.serialization.Serializable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.Icon
import com.app.thepunjabifeast.presentation.components.RailCurvedIndicator
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.windowsizeclass.WindowSizeClass
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.app.thepunjabifeast.R
import com.app.thepunjabifeast.data.BottomBarDestinations
import com.app.thepunjabifeast.data.HomeDestinations
import com.app.thepunjabifeast.data.model.AppUiState
import com.app.thepunjabifeast.data.model.home.CategoryResponse
import kotlinx.coroutines.flow.collectLatest

@Serializable
object HomeRoute

sealed class IconVariation {
    data class Vector(val icon: ImageVector) : IconVariation()
    data class Drawable(val resId: Int) : IconVariation()
}

@Composable
fun HomeScreen(
    windowSize: WindowSizeClass,
    viewModel: HomeViewModel = hiltViewModel()
) {

    val navController = rememberNavController()

    // Collect states efficiently (lifecycle-aware, minimal recomposition)
    val bottomUiState by viewModel.bottomUiState.collectAsStateWithLifecycle()
    val railUiState by viewModel.railUiState.collectAsStateWithLifecycle()
    val categoriesState by viewModel.categoriesState.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.events.collectLatest { event ->
            when (event) {
                is HomeNavigationEvent.NavigateTo -> {
                    navController.navigate(event.route) {
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            }
        }
    }

    // Extracted to minimize top-level recomposition
    HomeScaffoldContent(
        navController = navController,
        viewModel = viewModel,
        railUiState = railUiState,
        bottomUiState = bottomUiState,
        categoriesState = categoriesState
    )
}

@Composable
private fun HomeScaffoldContent(
    navController: NavHostController,
    viewModel: HomeViewModel,
    railUiState: RailUiState,
    bottomUiState: BottomNavUiState,
    categoriesState: AppUiState<CategoryResponse>
) {

    Scaffold(
        bottomBar = {
            HomeBottomNavBar(
                bottomUiState = bottomUiState,
                onItemSelected = { index, dest ->
                    viewModel.onBottomNavDestSelected(index, dest)
                    //  navController.navigate(it.route)
                },
                modifier = Modifier
            )
        },
        topBar = {}
    ) { innerPadding ->

        Row(
            modifier = Modifier
                .padding(
                    paddingValues = PaddingValues(top = 0.dp)
                )
                .background(MaterialTheme.colorScheme.surfaceContainer)
                .fillMaxSize()
        ) {
            RailNavigation(
                visible = railUiState.railVisible,
                destinations = railUiState.destinations,
                selectedIndex = railUiState.selectedIndex,
                onDestinationSelected = { index, dest ->
                    viewModel.onRailDestinationSelected(index, dest)
                    //   navController.navigate(dest.route)
                },
                onToggle = { viewModel.onRailToggle() },

                innerPadding = innerPadding,
                modifier = Modifier
                //    .padding(bottom =  innerPadding.calculateBottomPadding())
            )

            HomeNavHost(
                navController = navController,
                startDestination = bottomUiState.selectedDestination,
                categoriesState = categoriesState,
                viewModel = viewModel,
                modifier = Modifier
                    .padding(bottom = innerPadding.calculateBottomPadding())
            )
        }
    }
}

@Composable
fun HomeNavHost(
    navController: NavHostController,
    startDestination: BottomBarDestinations,
    viewModel: HomeViewModel,
    categoriesState: AppUiState<CategoryResponse>,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination.route,
        modifier = modifier.fillMaxHeight()
    ) {
        composable(HomeDestinations.PIZZA.route) { SongsScreen() }
        composable(HomeDestinations.BURGER.route) { AlbumScreen() }
        composable(HomeDestinations.SANDWICH.route) { PlaylistScreen() }
        composable(HomeDestinations.PASTA.route) { SongsScreen() }
        composable(HomeDestinations.SHAKES.route) { AlbumScreen() }
        composable(HomeDestinations.WRAPS.route) { PlaylistScreen() }

        /*  HomeDestinations.entries.forEach { destination ->
              composable(destination.route) {
                  MenuItemScreen(destination = destination)
              }
          }*/

        // Bottom destinations
        composable(BottomBarDestinations.HOME.route) {
            HomeUiScreen(uiState = categoriesState, viewModel = viewModel)
        }
        composable(BottomBarDestinations.MENU.route) { SongsScreen() }
        composable(BottomBarDestinations.CART.route) { AlbumScreen() }
        composable(BottomBarDestinations.ACCOUNT.route) { PlaylistScreen() }
    }
}

@Composable
fun RailNavigation(
    visible: Boolean,
    destinations: List<HomeDestinations>,
    selectedIndex: Int,
    onDestinationSelected: (Int, HomeDestinations) -> Unit,
    onToggle: () -> Unit,
    innerPadding: PaddingValues,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = visible,
        enter = slideInHorizontally(initialOffsetX = { -it }) + fadeIn(),
        exit = slideOutHorizontally(targetOffsetX = { -it }) + fadeOut(),
        modifier = modifier
    ) {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxHeight()
                .wrapContentWidth()
                .padding(bottom =  innerPadding.calculateBottomPadding()),
        ) {
            val (closeBtn, rail, railIndicator) = createRefs()
            IconButton(
                modifier = modifier
                    .constrainAs(closeBtn) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                    }
                    .width(dimensionResource(R.dimen.navigation_rail))
                    .wrapContentHeight()
                    .background(MaterialTheme.colorScheme.primary),
                onClick = onToggle
            ) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close Menu",
                    tint = MaterialTheme.colorScheme.onPrimary,
                    modifier = Modifier
                        .size(dimensionResource(R.dimen.icon_default))
                        .background(
                            MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(5.dp))
                )
            }
            // Navigation icons
            Column(
                modifier = Modifier
                    .constrainAs(rail) {
                        top.linkTo(closeBtn.bottom)
                        bottom.linkTo(parent.bottom)
                        start.linkTo(parent.start)
                        height = Dimension.fillToConstraints
                    }
                    .clip(RoundedCornerShape(bottomEnd = 50.dp))
                    .width(dimensionResource(R.dimen.navigation_rail))
                    .fillMaxHeight()
                    .background(MaterialTheme.colorScheme.primary),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                destinations.forEachIndexed { index, destination ->

                    IconButton(
                        modifier = Modifier
                            .height(dimensionResource(R.dimen.rail_container_height))
                            .align(Alignment.CenterHorizontally),
                        onClick = {
                            onDestinationSelected(index, destination)
                        }
                    ) {
                        Icon(
                            painter = painterResource(destination.icon),
                            contentDescription = destination.contentDescription,
                            tint = Color.Unspecified,
                            modifier = Modifier
                                .size(dimensionResource(R.dimen.icon_default))
                        )
                    }
                }
            }

            RailCurvedIndicator(
                modifier = Modifier
                    .constrainAs(railIndicator) {
                        top.linkTo(rail.top)
                        start.linkTo(rail.end)
                    },
                selectedIndex = selectedIndex,
                itemHeight = dimensionResource(R.dimen.rail_container_height)
            )
        }
    }
}

@Composable
fun DestinationIconView(icon: IconVariation, contentDescription: String?) {
    when (icon) {
        is IconVariation.Vector -> Icon(
            imageVector = icon.icon,
            tint = MaterialTheme.colorScheme.primary,
            contentDescription = contentDescription
        )

        is IconVariation.Drawable -> Icon(
            painter = painterResource(icon.resId),
            contentDescription = contentDescription,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .size(dimensionResource(R.dimen.icon_default))
        )
    }
}


@Composable
fun SongsScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Songs Screen")
    }
}

@Composable
fun AlbumScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Album Screen")
    }
}

@Composable
fun PlaylistScreen(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Playlist Screen")
    }
}

/*@Preview(showBackground = true, widthDp = 400, heightDp = 800)
@Composable
fun AppNavHostPreview() {
    val navController = rememberNavController()
    AppNavHost(
        categoriesState = AppUiState.Idle,
        navController = navController,
        startDestination = AppDestination.Home
    )
}*/