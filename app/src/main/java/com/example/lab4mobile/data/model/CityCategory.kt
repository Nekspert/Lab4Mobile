package com.example.lab4mobile.data.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class CityCategory(
    val id: Int,
    @StringRes val nameRes: Int,
    @DrawableRes val iconRes: Int
)
