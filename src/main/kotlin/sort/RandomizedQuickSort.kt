package sort

import utils.unsortedLists
import org.mohamed.dev.ui.algorithms.utils.swap

fun MutableList<Int>.randomizedQuickSort(
    low: Int = 0,
    high: Int = lastIndex
) {
    if (low >= high) return

    val pivotIndex = randomPartition(low, high)
    randomizedQuickSort(low, pivotIndex - 1)
    randomizedQuickSort(pivotIndex + 1, high)
}

private fun MutableList<Int>.randomPartition(
    low: Int,
    high: Int
): Int {
    swap((low..high).random(), high)

    val pivot = this[high]
    var i = low - 1

    for (j in low until high)
        if (this[j] <= pivot)
            swap(++i, j)

    swap(++i, high)

    return i
}

fun main() {
    println("Before: $unsortedLists")

    unsortedLists.forEach { it.randomizedQuickSort() }

    println("After:  $unsortedLists")
}