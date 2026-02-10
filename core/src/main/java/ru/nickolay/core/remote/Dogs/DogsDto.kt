package ru.nickolay.core.remote.Dogs

data class DogsResponse(
    val dogs: List<DogsDto>
)

data class DogsDto(
    val id: Int,
    val text: String,
    val type: String
)
