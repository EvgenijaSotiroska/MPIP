package com.example.lab4.data

import android.os.Parcelable
import kotlinx.android.parcel.Parcelize

@Parcelize
data class Quote(
    val id: Int,
    val quote: String,
    val author: String
) : Parcelable

