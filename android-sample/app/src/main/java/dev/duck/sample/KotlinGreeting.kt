package dev.duck.sample

import dev.duck.model.BaseGreeting

class KotlinGreeting : BaseGreeting() {
    override fun text(value: Int): String = if (value > 0) "Hello from Kotlin" else "Kotlin fallback"
    fun number(value: Int): Long = 98765432123456789L + (value xor 123456789)
}
