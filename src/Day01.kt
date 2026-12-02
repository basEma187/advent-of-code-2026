private fun List<Long>.frequencies(): Map<Long, Int> = groupingBy { it }.eachCount()

private fun List<Long>.sortedByFrequency(): List<Long> =
    frequencies().entries.sortedBy { it.value }.map { it.key }

private fun List<Long>.product(): Long = fold(1L, Long::times)

fun main() {
    fun part1(input: List<Long>): Long = input.sortedByFrequency().takeLast(3).product()

    fun part2(input: List<Long>): Long = input.sortedByFrequency().take(3).product()

    val testInput = readInputAsLongs("Day01_test")
    checkResult("part1 test", part1(testInput), 186276L)
    checkResult("part2 test", part2(testInput), 193050L)

    val input = readInputAsLongs("Day01")
    part1(input).println()
    part2(input).println()
}
