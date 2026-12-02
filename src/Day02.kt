private enum class Color(val symbol: Char) {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v');

    fun stepsTo(target: Color): Int {
        val steps = (target.ordinal - ordinal).mod(entries.size)
        return if (steps == 0) entries.size else steps
    }

    companion object {
        fun fromSymbol(symbol: Char): Color = entries.first { it.symbol == symbol }
    }
}

private data class Robot(val color: Color = Color.RED, val distance: Long = 0) {
    fun moveTo(target: Color): Robot = copy(color = target, distance = distance + color.stepsTo(target))
}

private fun List<String>.toProgram(): List<Color> = single().map(Color::fromSymbol)

private fun List<Color>.travel(): Long = fold(Robot(), Robot::moveTo).distance

private fun List<Color>.rearranged(): List<Color> {
    val remaining = groupingBy { it }.eachCount().toMutableMap()
    var current = Color.RED
    return List(size) {
        current = remaining.keys.maxBy { current.stepsTo(it) }
        remaining.computeIfPresent(current) { _, count -> (count - 1).takeIf { it > 0 } }
        current
    }
}

fun main() {
    fun part1(input: List<String>): Long = input.toProgram().travel()

    fun part2(input: List<String>): Long = input.toProgram().rearranged().travel()

    val testInput = readInput("Day02_test")
    checkResult("part1 test", part1(testInput), 16L)
    checkResult("part1 roygbv", part1(listOf("roygbv")), 11L)
    checkResult("part1 vbgyor", part1(listOf("vbgyor")), 30L)
    checkResult("part1 vvvvvv", part1(listOf("vvvvvv")), 35L)
    checkResult("part2 rybryb", part2(listOf("rybryb")), 32L)
    checkResult("part2 vrvbvg", part2(listOf("vrvbvg")), 33L)
    checkResult("part2 groovyyoyo", part2(listOf("groovyyoyo")), 55L)
    checkResult("part2 roygbv x3", part2(listOf("roygbvroygbvroygbv")), 103L)

    val input = readInput("Day02")
    part1(input).println()
    part2(input).println()
}
