package calculator

class DelimiterSum {
    fun splitAndSum(input: String): Int {
        if (input.isEmpty()) {
            return 0
        }
        val numbers = input.split(",", ":").map { it.toInt() }
        var sum = 0
        for (num in numbers) {
            sum += num
        }
        return sum
    }
}