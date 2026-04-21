package com.example.myapplication

import android.os.Parcel
import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import java.io.Serializable

@Parcelize
data class People(
    val name: String,
    val age: Int,
//    val address: Address,
//    val list: List<Name> = listOf(Name("One"), Name("Two"))
) : Parcelable

@Parcelize
data class Name(val name: String) : Parcelable

@Parcelize
data class Address(
    val city: String,
    val country: String
) : Parcelable