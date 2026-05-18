package com.kutirakushala.models

import androidx.annotation.Keep

@Keep
data class Business(
    var id: String = "",
    var name: String = "",
    var businessName: String = "",
    var ownerName: String = "",
    var category: String = "",
    var location: String = "",
    var description: String = "",
    var availableUnits: Int = 0,
    var weeklyCapacity: Int = 0,
    var isAcceptingOrders: Boolean = false,
    var profileImageUrl: String? = null,
    var workshopImageUrl: String? = null,
    var imageUrl: String? = null,
    var phone: String = "",
    var skillTags: List<String>? = null  // ← changed to nullable
)