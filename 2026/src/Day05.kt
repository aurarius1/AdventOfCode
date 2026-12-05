import kotlin.Long
import kotlin.text.replace

object Day05 : Day<Long, Long>(5) {
    override val sampleAnswer1: Long = 4268L
    override val sampleAnswer2: Long = 35332647L


    private fun solvePuzzle(input: List<String>, stage: Int = 2): Long{
        val buttons = input[0]
            .replace("[", "")
            .replace("]", "")
            .split(" ")
            .map {
                when {
                    it.length == 1 -> it to { a: Long -> a * 10L + it.toLong() }
                    it[0] == '*' -> it to {a: Long -> a * it.drop(1).toLong() }
                    it[0] == '/' -> it to {a: Long -> a / it.drop(1).toLong()}
                    it == "oct" -> it to {a: Long -> a.toString(8).toLong()}
                    it == "bksp" -> it to {a: Long -> a/10L}
                    else -> it to { a: Long -> it.split("->").let { (from, to) -> a.toString().replace(from, to).toLong() } }
                }
            }
        val reachable = mutableSetOf<Long>()
        var prevReachable = setOf(0L)
        var presses = 0

        while((stage == 1 && presses++ <= 3) || (stage == 2 && !reachable.containsAll(prevReachable))){
            reachable.addAll(prevReachable)
            prevReachable = prevReachable.flatMap { value ->
                buttons.map { (_, operation) ->
                    val newValue = operation(value)
                    if(newValue > 9999) value else newValue
                }
            }.toSet()

        }
        return reachable.sum()
    }

    override fun part1(input: List<String>): Long = solvePuzzle(input, 1)


    override fun part2(input: List<String>): Long = solvePuzzle(input, 2)
}
