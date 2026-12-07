package search

import org.mohamed.dev.ui.algorithms.utils.getMid
import utils.unsortedLists

fun List<Int>.binarySort(value: Int): Int {
    var low = 0
    var high = size - 1

    while (low <= high) {
        val midIndex = getMid(low, high)
        val mid = this[midIndex]

        if (value == mid) return midIndex
        else if (value > mid) low = midIndex + 1
        else high = midIndex - 1
    }

    return -1
}

fun main() {
    val searchedNum = 5
    unsortedLists.forEach {
        it.sort()
        println("List: $it, Index of($searchedNum) = ${it.binarySort(searchedNum)}")
    }
}