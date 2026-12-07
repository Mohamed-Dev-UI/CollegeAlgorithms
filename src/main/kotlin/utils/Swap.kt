package org.mohamed.dev.ui.algorithms.utils

/**
* A smart swap utility which checks at start before swapping if both values/indices are equal to get rid of unnecessary work.
* */
fun MutableList<Int>.swap(
    firstIndex: Int,
    secondIndex: Int
) {
    if (firstIndex == secondIndex || this[firstIndex] == this[secondIndex]) return

    this[firstIndex] = this[firstIndex] xor this[secondIndex]
    this[secondIndex] = this[firstIndex] xor this[secondIndex]
    this[firstIndex] = this[firstIndex] xor this[secondIndex]
}