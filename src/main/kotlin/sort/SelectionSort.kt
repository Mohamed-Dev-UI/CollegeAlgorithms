package sort

import utils.unsortedLists
import org.mohamed.dev.ui.algorithms.utils.swap

fun MutableList<Int>.selectionSort() {
    for (outerIndex in 0 until lastIndex) {
        var selectedIndex = outerIndex
        for (innerIndex in outerIndex + 1 until size) {
            if (this[innerIndex] < this[selectedIndex]) selectedIndex = innerIndex
        }
        swap(selectedIndex, outerIndex)
    }
}

fun main() {
    println("Before: $unsortedLists")

    unsortedLists.forEach { it.selectionSort() }

    println("After:  $unsortedLists")
}