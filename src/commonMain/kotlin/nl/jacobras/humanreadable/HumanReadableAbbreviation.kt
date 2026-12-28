package nl.jacobras.humanreadable

import kotlin.math.absoluteValue

/**
 * Returns the given [number] in a short human-readable format.
 *
 * Supported abbreviations: K (1,000), M (1,000,000), B (1,000,000,000) and T (1,000,000,000,000).
 *
 * For example: 10394 returns "10K" and "4234321" returns "4M".
 */
internal fun formatAbbreviation(number: Double, decimals: Int): String {
    var current = number
    var index = 0

    while (current.absoluteValue >= 1000 && index < prefixes.size - 1) {
        current /= 1000
        index++
    }

    return "${current.formatNumber(decimals)}${prefixes[index]}"
}

private val prefixes = arrayOf("", "K", "M", "B", "T")