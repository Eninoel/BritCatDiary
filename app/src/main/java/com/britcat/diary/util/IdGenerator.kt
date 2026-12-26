package com.britcat.diary.util

import java.util.UUID

/**
 * Utility to generate unique IDs.
 */
object IdGenerator {
    fun generate(): String = UUID.randomUUID().toString()
}
