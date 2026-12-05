package com.example.poketrainer2.data.remote.dto

data class ApiErrorResponse(
    val message: String,
    val errors: Map<String, List<String>>? = null,
)