package com.example.myapplication

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.io.Serializable

@Parcelize
data class People(
    val name: String,
    val age: Int,
    val address: Address,
    val list: List<Name> = emptyList()//listOf(Name("First"), Name("Second"))
) : Parcelable

@Parcelize
data class Address(
    val city: String,
    val country: String
) : Parcelable

@Parcelize
data class Name(
    val value: String
) : Parcelable
