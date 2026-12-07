package search

import utils.unsortedLists
import kotlin.collections.forEachIndexed

fun <T> Collection<T>.linearSearch(value: T): Int {
    forEachIndexed { index, currentValue ->
        if (currentValue == value) return index
    }
    return -1
}

fun main() {
    val searchedNum = 5
    unsortedLists.forEach {
        println("List: $it, Index of($searchedNum) = ${it.linearSearch(searchedNum)}")
    }
}