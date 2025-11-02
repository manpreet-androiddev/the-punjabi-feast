package com.app.thepunjabifeast.data.model.home

import androidx.annotation.DrawableRes

data class OfferData(
    val offerTitle: String,
    val offerDesc: String,
    val offerCode: String,
    @DrawableRes val offerImg: Int
)
