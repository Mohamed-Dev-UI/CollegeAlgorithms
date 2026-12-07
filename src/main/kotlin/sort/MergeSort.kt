package sort

import utils.unsortedLists
import org.mohamed.dev.ui.algorithms.utils.getMid

private fun MutableList<Int>.mergeSort(
    low: Int = 0,
    high: Int = lastIndex
) {
    if (low >= high) return
    val mid = getMid(low, high)
    mergeSort(low, mid)
    mergeSort(mid + 1, high)
    merge(low, mid, high)
}

internal fun MutableList<Int>.merge(
    low: Int,
    mid: Int,
    high: Int
) {
    val left = this.subList(low, mid + 1).toList()
    val right = this.subList(mid + 1, high + 1).toList()
    var i = 0
    var j = 0
    var k = low
    while (i < left.size && j < right.size) {
        if (left[i] <= right[j]) {
            this[k] = left[i]
            i++
        } else {
            this[k] = right[j]
            j++
        }
        k++
    }
    while (i < left.size) {
        this[k] = left[i]
        i++
        k++
    }
    while (j < right.size) {
        this[k] = right[j]
        j++
        k++
    }
}

fun main() {
    println("Before: $unsortedLists")

    unsortedLists.forEach { it.mergeSort() }

    println("After:  $unsortedLists")
}