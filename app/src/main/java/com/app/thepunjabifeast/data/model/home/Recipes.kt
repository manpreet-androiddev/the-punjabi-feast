package com.app.thepunjabifeast.data.model.home

import kotlinx.serialization.SerialName

data class Recipes (
    @SerialName("id"                 ) var id                 : Int,
    @SerialName("name"               ) var name               : String,
    @SerialName("ingredients"        ) var ingredients        : ArrayList<String>,
    @SerialName("instructions"       ) var instructions       : ArrayList<String>,
    @SerialName("prepTimeMinutes"    ) var prepTimeMinutes    : Int,
    @SerialName("cookTimeMinutes"    ) var cookTimeMinutes    : Int,
    @SerialName("servings"           ) var servings           : Int,
    @SerialName("difficulty"         ) var difficulty         : String,
    @SerialName("cuisine"            ) var cuisine            : String,
    @SerialName("caloriesPerServing" ) var caloriesPerServing : Int,
    @SerialName("tags"               ) var tags               : ArrayList<String>,
    @SerialName("userId"             ) var userId             : Int,
    @SerialName("image"              ) var image              : String,
    @SerialName("rating"             ) var rating             : Float,
    @SerialName("reviewCount"        ) var reviewCount        : Int,
    @SerialName("mealType"           ) var mealType           : ArrayList<String>
)
