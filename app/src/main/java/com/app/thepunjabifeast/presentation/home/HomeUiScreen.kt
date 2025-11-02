package com.app.thepunjabifeast.presentation.home

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.filled.ShoppingBasket
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.app.thepunjabifeast.R
import com.app.thepunjabifeast.data.model.AppUiState
import com.app.thepunjabifeast.data.model.home.CategoryResponse
import com.app.thepunjabifeast.data.model.home.Recipes
import com.app.thepunjabifeast.helpers.gradientBorderBrush
import com.app.thepunjabifeast.presentation.components.ErrorScreen
import com.app.thepunjabifeast.presentation.components.LoadingScreen
import com.app.thepunjabifeast.utilites.Shape
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Spacer
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.text.font.FontWeight
import androidx.hilt.navigation.compose.hiltViewModel
import coil.transform.CircleCropTransformation

@Composable
fun HomeUiScreen(
    uiState: AppUiState<CategoryResponse>,
    viewModel: HomeViewModel = hiltViewModel(),
    modifier: Modifier = Modifier,
) {
    val railUiState by viewModel.railUiState.collectAsState()

    Column {
        UserData(viewModel = viewModel, railUiState = railUiState)

        LazyColumn(
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_default)),
            contentPadding = PaddingValues(bottom = dimensionResource(R.dimen.padding_default))
        ) {
            item {
                AutoSwipePager()
            }

            when (uiState) {
                is AppUiState.Idle -> {}
                is AppUiState.Loading -> item { LoadingScreen() }

                is AppUiState.Success -> {
                    item { CategoriesUi((uiState as AppUiState.Success<CategoryResponse>).data) }
                    item { Special((uiState).data) }
                    item { Trending((uiState).data) }
                }

                is AppUiState.Failure -> item { ErrorScreen() }
                //  is AppUiState.Failure -> ErrorScreen((uiState as AppUiState.Failure).e.message)
            }
        }
    }
}

@Composable
fun UserData(
    viewModel: HomeViewModel,
    railUiState: RailUiState,
    modifier: Modifier = Modifier
) {
    ConstraintLayout(
        modifier = modifier
            .fillMaxWidth()
            .wrapContentHeight(),
    ) {
        val (menuIcon, userName, userLocation, searchIcon) = createRefs()

        AnimatedVisibility(
            visible = !railUiState.railVisible,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .constrainAs(menuIcon) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                }
                .width(dimensionResource(R.dimen.navigation_rail))
                .wrapContentHeight(),
        ) {
                IconButton(
                    modifier = Modifier
                        .background(Color.Transparent),
                    onClick = { viewModel.onRailToggle() }
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_menu),
                        contentDescription = "Hide menu",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .size(dimensionResource(R.dimen.icon_default))
                    )
                }

        }
        Text(
            text = "User Name huydsbaydudsy suydsuydu ydudyyd hhdh",
            fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_default).toSp() },
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onBackground,
            overflow = TextOverflow.Ellipsis,
            maxLines = 1,
            modifier = Modifier
                .constrainAs(userName) {
                    top.linkTo(parent.top)
                    start.linkTo(menuIcon.end)
                    end.linkTo(searchIcon.start)
                    width = Dimension.fillToConstraints
                }
                .padding(bottom = dimensionResource(R.dimen.padding_small))
        )

        Row(
            modifier = Modifier
                .constrainAs(userLocation) {
                    top.linkTo(userName.bottom)
                    start.linkTo(menuIcon.end)
                    end.linkTo(searchIcon.start)
                    width = Dimension.fillToConstraints
                }
        ) {
            Icon(
                imageVector = Icons.Filled.LocationOn,
                contentDescription = stringResource(R.string.user_location),
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .size(dimensionResource(R.dimen.icon_small))
                    .padding(end = dimensionResource(R.dimen.padding_small))
            )
            Text(
                text = "User Location abc, wa jhsag sdhhdh hdhhd hdhdhdhdh hdhhd",
                fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_small).toSp() },
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onBackground,
                overflow = TextOverflow.Ellipsis,
                maxLines = 1,
            )
        }

        IconButton(
            onClick = {},
            modifier = Modifier
                .constrainAs(searchIcon) {
                    top.linkTo(parent.top)
                    end.linkTo(parent.end)
                }
        ) {
            Icon(
                imageVector = Icons.Filled.Search,
                contentDescription = stringResource(R.string.login_with_gmail),
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .size(dimensionResource(R.dimen.icon_default))
            )
        }
    }
}

@Composable
fun CategoriesUi(
    categories: CategoryResponse,
) {
    HomeSegmentTitle(
        R.string.categories_title,
        icon = R.drawable.ic_categories
    )

    Row(
        modifier = Modifier
            .wrapContentHeight()
            .padding(vertical = dimensionResource(R.dimen.padding_default))
    ) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 0.dp),
            horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_default)),
        ) {
            items(categories.recipes, key = { it.id }) { recipe ->
                Row(
                    Modifier.animateItem(
                        fadeInSpec = tween(durationMillis = 250),
                        fadeOutSpec = tween(durationMillis = 100),
                        placementSpec = spring(
                            stiffness = Spring.StiffnessLow,
                            dampingRatio = Spring.DampingRatioMediumBouncy
                        )
                    )
                ) {
                    CategoryCard(
                        recipe = recipe
                    )
                }
            }
        }
    }
}

@Composable
fun CategoryCard(
    recipe: Recipes,
) {
    Box(
        modifier = Modifier
            .height(dimensionResource(R.dimen.category_card_compact)),
        contentAlignment = Alignment.Center
    ) {
        Shape(
            width = 75.dp,
            height = 75.dp,
            dynamicColor = MaterialTheme.colorScheme.secondaryContainer,
            modifier = Modifier.align(Alignment.BottomCenter)
        )

        SegmentImage(
            image = recipe.image,
            description = recipe.name,
            modifier = Modifier
                .size(40.dp)
                .border(BorderStroke(2.dp, MaterialTheme.colorScheme.onBackground), CircleShape)
                .clip(CircleShape)
                .align(Alignment.TopCenter)
        )

        Text(
            text = recipe.name,
            fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_small).toSp() },
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .width(75.dp)
                .align(Alignment.BottomCenter)
                .padding(dimensionResource(R.dimen.padding_small))
        )
    }
}

@Composable
fun Special(
    categories: CategoryResponse
) {
    HomeSegmentTitle(
        title = R.string.popular_title,
        icon = R.drawable.ic_special
    )

    LazyRow(
        contentPadding = PaddingValues(horizontal = 0.dp, vertical = dimensionResource(R.dimen.padding_default)),
        horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_12)),
    ) {
        items(categories.recipes, key = { it.id }) { recipe ->
            Row(
                Modifier.animateItem(
                    fadeInSpec = tween(durationMillis = 250),
                    fadeOutSpec = tween(durationMillis = 100),
                    placementSpec = spring(
                        stiffness = Spring.StiffnessLow,
                        dampingRatio = Spring.DampingRatioMediumBouncy
                    )
                )
            ) {
                SpecialItemsCard(
                    recipe = recipe
                )
            }
        }
    }
}

@Composable
fun SpecialItemsCard(
    recipe: Recipes
) {
    Box(
        modifier = Modifier
            .width(150.dp)
            .wrapContentHeight(),
        contentAlignment = Alignment.TopCenter
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 45.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
            shape = RoundedCornerShape(dimensionResource(R.dimen.icon_default)),
        ) {
            Column(
                modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium))
            ) {
                Spacer(modifier = Modifier.height(45.dp))

                Text(
                    text = recipe.name,
                    fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_default).toSp() },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    modifier = Modifier
                )

                Text(
                    text = stringResource(R.string.recipe_tag, recipe.cuisine),
                    fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_small).toSp() },
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.outline,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2,
                    modifier = Modifier
                )

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.CenterHorizontally)
                ) {
                    Text(
                        text = stringResource(R.string.recipe_price, recipe.prepTimeMinutes),
                        fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_heading).toSp() },
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                    )

                    IconButton(
                        onClick = {},
                        modifier = Modifier
                            .padding(0.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ShoppingBasket,
                            contentDescription = stringResource(R.string.add_to_cart),
                            tint = MaterialTheme.colorScheme.secondaryContainer,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary)
                                .padding(dimensionResource(R.dimen.padding_small))
                                .size(dimensionResource(R.dimen.padding_20))
                        )
                    }
                }
            }
        }

        SegmentImage(
            image = recipe.image,
            description = recipe.name,
            modifier = Modifier
                .size(90.dp)
                .border(BorderStroke(2.dp, MaterialTheme.colorScheme.onBackground), CircleShape)
                .clip(CircleShape)
        )
    }
}

@Composable
fun Trending(
    categories: CategoryResponse,
    modifier: Modifier = Modifier
) {
    HomeSegmentTitle(
        R.string.trending_title,
        icon = R.drawable.ic_trending
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = dimensionResource(R.dimen.padding_medium)),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.padding_12)),
    ) {
        /*items(categories.recipes, key = { it.id }) { recipe ->
            Row(
                Modifier.animateItem(
                    fadeInSpec = tween(durationMillis = 250),
                    fadeOutSpec = tween(durationMillis = 100),
                    placementSpec = spring(
                        stiffness = Spring.StiffnessLow,
                        dampingRatio = Spring.DampingRatioMediumBouncy
                    )
                )
            ) {
                PopularItemsCard(
                    recipe = recipe,
                    modifier = Modifier
                )
            }
        }*/
        categories.recipes.forEach { recipe ->
            TrendingItemsCard(recipe = recipe)
        }
    }
}

@Composable
fun TrendingItemsCard(
    recipe: Recipes,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = Modifier
            .wrapContentWidth()
            .height(150.dp)
            .padding(top = dimensionResource(R.dimen.padding_12)),
        contentAlignment = Alignment.CenterStart
    ) {

        Card(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 45.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
            shape = RoundedCornerShape(
                topStart = dimensionResource(R.dimen.icon_default),
                bottomStart = dimensionResource(R.dimen.icon_default)
            ),
        ) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(dimensionResource(R.dimen.padding_medium))
                ) {
                    Spacer(modifier = Modifier.width(65.dp))

                    Column(
                        modifier = Modifier.weight(1f) // take the rest of space
                    ) {
                        Text(
                            text = recipe.name,
                            fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_default).toSp() },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 2,
                            modifier = Modifier
                        )

                        Text(
                            text = stringResource(R.string.recipe_tag, recipe.cuisine),
                            fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_small).toSp() },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.outline,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 2,
                            modifier = Modifier
                        )

                        Row(
                            horizontalArrangement = Arrangement.Absolute.Left,
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = dimensionResource(R.dimen.padding_medium))
                                .align(Alignment.CenterHorizontally)
                        ) {
                            Image(
                                painter = painterResource(R.drawable.rating_star),
                                contentDescription = stringResource(R.string.rating_of_cuisine),
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .padding(end = dimensionResource(R.dimen.padding_medium))
                                    .size(dimensionResource(R.dimen.padding_default))
                            )

                            Text(
                                text = stringResource(
                                    R.string.cuisine_rating,
                                    recipe.rating.toString(),
                                    recipe.reviewCount.toString(),
                                ),
                                fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_default).toSp() },
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.outline,
                                modifier = Modifier
                            )
                        }
                    }
                }

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 65.dp)
                        .align(Alignment.BottomStart)
                ) {
                    Text(
                        text = stringResource(
                            R.string.recipe_price,
                            recipe.prepTimeMinutes
                        ),
                        fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_heading).toSp() },
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                    )

                    IconButton(
                        onClick = {},
                        modifier = Modifier
                    ) {
                        Icon(
                            imageVector = Icons.Filled.ShoppingBasket,
                            contentDescription = stringResource(R.string.login_with_gmail),
                            tint = MaterialTheme.colorScheme.secondaryContainer,
                            modifier = Modifier
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primary)
                                .padding(dimensionResource(R.dimen.padding_small))
                                .size(dimensionResource(R.dimen.padding_20))
                        )
                    }
                }
            }
        }

        SegmentImage(
            image = recipe.image,
            description = recipe.name,
            modifier = Modifier
                .size(width = 110.dp, height = 105.dp)
                .border(BorderStroke(3.dp, gradientBorderBrush), CircleShape)
                .clip(CircleShape)
        )
    }
}


@Composable
fun SegmentImage(
    image: String,
    description: String,
    modifier: Modifier = Modifier
) {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(image)
            .transformations(CircleCropTransformation())
            .crossfade(true) // Optional: Adds a crossfade animation
            .build(),
        contentDescription = description,
        error = painterResource(R.drawable.ic_broken_image),
        placeholder = painterResource(R.drawable.loading_img),
        contentScale = ContentScale.Crop,
        modifier = modifier
    )
}

@Composable
fun HomeSegmentTitle(
    @StringRes title: Int,
    @DrawableRes icon: Int,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(icon),
            contentDescription = stringResource(R.string.categories_title),
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .padding(end = dimensionResource(R.dimen.padding_small))
                .size(dimensionResource(R.dimen.icon_small))
        )
        Text(
            text = stringResource(title),
            fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_default).toSp() },
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.W300,
            color = MaterialTheme.colorScheme.primary,
            modifier = modifier
        )
    }
}