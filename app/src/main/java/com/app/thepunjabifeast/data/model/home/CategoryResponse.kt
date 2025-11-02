package com.app.thepunjabifeast.data.model.home

import kotlinx.serialization.SerialName

data class CategoryResponse(
    @SerialName("recipes" ) var recipes : ArrayList<Recipes>,
    @SerialName("total"   ) var total   : Int,
    @SerialName("skip"    ) var skip    : Int,
    @SerialName("limit"   ) var limit   : Int
)
