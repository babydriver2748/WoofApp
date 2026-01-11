package com.example.woof.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Dog(
    @DrawableRes val imageId: Int,
    @StringRes val nameId: Int,
    val ageId: Int,
    @StringRes val descriptionId: Int
)
