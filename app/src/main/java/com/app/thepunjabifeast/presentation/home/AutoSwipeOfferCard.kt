package com.app.thepunjabifeast.presentation.home

import android.content.res.Configuration
import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import com.app.thepunjabifeast.R
import com.app.thepunjabifeast.data.MainPagerDataSource
import com.app.thepunjabifeast.data.OffersDataSource
import com.app.thepunjabifeast.data.model.home.OfferData
import com.app.thepunjabifeast.presentation.components.CenterCurveRectangleShape
import kotlinx.coroutines.delay

@Composable
fun AutoSwipePager() {

    val pageCount = 5
    val pagerState = rememberPagerState(initialPage = Int.MAX_VALUE / 2) { Int.MAX_VALUE }

    // Auto scroll effect
    LaunchedEffect(pagerState) {
        while (true) {
            delay(3000)
            val nextPage = pagerState.currentPage + 1
            pagerState.animateScrollToPage(nextPage)
        }
    }

    HorizontalPager(
        state = pagerState,
        modifier = Modifier
            .wrapContentSize()
    ) { page ->
        val color: Color
        val index = page % OffersDataSource.offerData.size

        when (index) {
            0,3 -> color = MaterialTheme.colorScheme.secondaryContainer
            1,4 -> color = MaterialTheme.colorScheme.inverseSurface
            2,5 -> color = MaterialTheme.colorScheme.errorContainer
            else -> color = MaterialTheme.colorScheme.secondaryContainer
        }
        OfferCard( offerData = OffersDataSource.offerData[index], color = color)
    }
}

@Composable
fun OfferCard(
    offerData: OfferData,
    color: Color,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(dimensionResource(R.dimen.offer_card_compact))
            .padding(
                top = dimensionResource(R.dimen.padding_default),
                end = dimensionResource(R.dimen.padding_default),
            ),
        colors = CardDefaults.cardColors(containerColor = color),
        shape = CenterCurveRectangleShape,
    ) {

        ConstraintLayout(
            modifier = Modifier
                .padding(dimensionResource(R.dimen.padding_default))
                .fillMaxSize()
        ) {
            val (offerTitle, offerDesc, offerImage, offerCode) = createRefs()

            Text(
                text = offerData.offerTitle,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier
                    .constrainAs(offerTitle) {
                        top.linkTo(parent.top)
                        end.linkTo(offerImage.start)
                        start.linkTo(parent.start)
                        width = Dimension.fillToConstraints
                    }
            )

            Text(
                text = offerData.offerDesc,
                fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_small).toSp() },
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .constrainAs(offerDesc) {
                        top.linkTo(offerTitle.bottom)
                        end.linkTo(offerImage.start)
                        start.linkTo(parent.start)
                        width = Dimension.fillToConstraints
                    }
                    .padding(top = dimensionResource(R.dimen.padding_small))
            )

            Image(
                painter = painterResource(offerData.offerImg),
                contentDescription = "offer Image",
                modifier = Modifier
                    .size(90.dp)
                    .constrainAs(offerImage) {
                        top.linkTo(parent.top)
                        bottom.linkTo(parent.bottom)
                        end.linkTo(parent.end)
                    }
            )

            Box(
                modifier = Modifier
                    .padding(top = dimensionResource(R.dimen.padding_medium))
                    .wrapContentWidth()
                    .clip(RoundedCornerShape(dimensionResource(R.dimen.round_corner_medium)))
                    .background(MaterialTheme.colorScheme.primary)
                    .constrainAs(offerCode) {
                        start.linkTo(parent.start)
                        bottom.linkTo(parent.bottom)
                    }

            ) {
                Text(
                    text = offerData.offerCode,
                    fontSize = with(LocalDensity.current) { dimensionResource(R.dimen.text_default).toSp() },
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.surfaceDim,
                    modifier = Modifier
                        .padding(horizontal = dimensionResource(R.dimen.padding_medium), vertical = dimensionResource(
                            R.dimen.padding_small)
                        )
                )
            }
        }
    }
}