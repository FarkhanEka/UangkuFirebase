package com.example.uangku.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class UangKuItem(
    val id: String ?= null,
    val desc: String ="",
    val nominal: Int = 0
): Parcelable
