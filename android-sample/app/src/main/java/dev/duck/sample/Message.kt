package dev.duck.sample

import kotlinx.serialization.Serializable

@Serializable
data class Message(val result: String, val number: Long)
