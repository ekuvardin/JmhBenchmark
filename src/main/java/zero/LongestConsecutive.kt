package httpServer.zero


fun longestConsecutiveFast(nums: IntArray): Int {
    var longestSequence = 0
    val numsSet = nums.toSet()

    nums.forEach { num ->
        if(num - 1 !in numsSet) {
            var length = 0
            while(num + length in numsSet) {
                length++
            }
            longestSequence = Math.max(length, longestSequence)
        }
    }
    return longestSequence
}

// O(nlogn)
fun longestConsecutiveSlow(nums: IntArray): Int {
    if(nums.isEmpty()) {
        return 0
    }
    val numsSorted = nums.toSet().toList().sorted()
    var longestSequence = 0
    var currentSequence = 1
    for(i in numsSorted.indices) {
        val nextNumber = numsSorted.getOrNull(i+1)
        if(nextNumber != null && nextNumber - numsSorted[i] == 1) {
            currentSequence++
        } else {
            currentSequence = 1
        }
        longestSequence = Math.max(currentSequence, longestSequence)
    }
    return longestSequence
}
