package sort

import utils.unsortedLists
import org.mohamed.dev.ui.algorithms.utils.swap

fun MutableList<Int>.bubbleSort() {
    for (outerIndex in 0 until lastIndex) {
        var swapped = false
        for (innerIndex in 0 until lastIndex - outerIndex) {
            if (this[innerIndex] >= this[innerIndex + 1]) {
                swap(innerIndex, innerIndex + 1)
                swapped = true
            }
        }
        if (!swapped) break
    }
}

fun main() {
    println("Before: $unsortedLists")

    unsortedLists.forEach { it.bubbleSort() }

    println("After:  $unsortedLists")
}