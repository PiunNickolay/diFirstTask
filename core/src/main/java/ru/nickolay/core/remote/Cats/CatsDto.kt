package ru.nickolay.core.remote.Cats


data class CatsResponse(
    val cats: List<CatsDto>
)

data class CatsDto(
    val id: Int,
    val text: String,
    val type: String
)
