package com.example.perfumeriacarlos.data

data class Perfume(
    val name: String,
    val olfactoryFamily: String,
    val notes: String,
    val price: String,
    val audience: Audience
) {
    enum class Audience { FEMININE, MASCULINE, UNISEX }
}
