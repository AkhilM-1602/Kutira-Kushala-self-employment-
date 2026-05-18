package com.kutirakushala.models

import androidx.annotation.Keep

@Keep
data class Product(
    var businessId: String = "",
    var name: String = "",
    var description: String = "",
    var bulkPrice: Double = 0.0,
    var minimumOrder: Int = 0,
    var unit: String = "",
    var dailyCapacity: Int = 0,
    var imageUrl: String = "",
    var id: String = ""
)