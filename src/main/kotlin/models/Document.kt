package models

import kotlinx.serialization.Serializable

@Serializable
data class Document(
    val id: Int,
    val name: String
)