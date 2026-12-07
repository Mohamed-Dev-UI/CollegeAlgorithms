package sort

import utils.unsortedLists

fun MutableList<Int>.insertionSort(
    start: Int = 0,
    end: Int = lastIndex
) {
    for (i in start + 1..end) {
        val key = this[i]
        var j = i - 1
        while (j >= start && this[j] > key) {
            this[j + 1] = this[j]
            j = j - 1
        }
        this[j + 1] = key
    }
}

fun main() {
    println("Before: $unsortedLists")

    unsortedLists.forEach { it.insertionSort() }

    println("After:  $unsortedLists")
}