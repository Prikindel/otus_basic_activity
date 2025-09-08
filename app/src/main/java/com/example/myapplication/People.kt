package com.example.myapplication

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.io.Serializable

@Parcelize
data class People(
    val name: String,
    val age: Int,
    val address: Address,
    val list: List<Name> = listOf(Name("1"), Name("2"))
) : Parcelable//Serializable

@Parcelize
data class Address(
    val city: String,
    val country: String
) : Parcelable

@Parcelize
data class Name(val name: String) : Parcelable