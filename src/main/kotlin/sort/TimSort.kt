package sort

import utils.unsortedLists

const val RUN = 32

fun MutableList<Int>.timSort() {
    val n = size

    for (i in 0 until n step RUN) {
        insertionSort(i, minOf(i + RUN - 1, n - 1))
    }

    var size = RUN
    while (size < n) {
        for (left in 0 until n step 2 * size) {
            val mid = left + size - 1
            val right = minOf(left + 2 * size - 1, n - 1)
            if (mid < right) {
                merge(left, mid, right)
            }
        }
        size *= 2
    }
}

fun main() {
    println("Before: $unsortedLists")

    unsortedLists.forEach { it.timSort() }

    println("After:  $unsortedLists")
}
