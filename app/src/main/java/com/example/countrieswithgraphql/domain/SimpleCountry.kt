package com.example.countrieswithgraphql.domain

data class SimpleCountry(
    val code: String,
    val name: String,
    val emoji: String,
    val capital: String,
)