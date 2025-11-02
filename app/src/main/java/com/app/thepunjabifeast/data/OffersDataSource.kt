package com.app.thepunjabifeast.data

import com.app.thepunjabifeast.R
import com.app.thepunjabifeast.data.model.home.OfferData

object OffersDataSource {
    val offerData = listOf(
        OfferData("Get 5% off", "Order for Rs. 199 and get discount of 5%", "PUN05", R.drawable.offer_image_1),
        OfferData("Get Rs. 30 Flat off", "Order for Rs. 299 and get discount of Rs. 30. Offer not valid for combos", "PUN30", R.drawable.offer_img_2),
        OfferData("Get upto 50% 0ff", "Order for Rs. 699 and get discount of 50%", "BOOM50", R.drawable.offer_img_3),
        OfferData("Get Rs. 50 Flat off", "Order for Rs. 399 and get discount of 50", "HUNGRY30", R.drawable.offer_img_4),
        OfferData("Get upto 60% 0ff", "Order for Rs. 899 and get discount of 60%", "BOOM60", R.drawable.offer_img_5),
        OfferData("Get upto Rs. 300 Flat off", "Order for Rs. 599 and get discount of 300", "HUNGRY300", R.drawable.offer_img_6),
    )
}