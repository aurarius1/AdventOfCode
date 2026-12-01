import kotlin.time.measureTimedValue

abstract class Day<P1, P2>(val number: Int) {
    private val name = number.toString().padStart(2, '0')

    abstract fun part1(input: List<String>): P1
    abstract fun part2(input: List<String>): P2

    open val sampleAnswer1: P1? = null
    open val sampleAnswer2: P2? = null



    fun run(sample: Boolean = true) {
        val input = readInput(name, sample = sample)


        if(sample){
            verify("Example P1", sampleAnswer1) { part1(input) }
            verify("Example P2", sampleAnswer2) { part2(input) }
        }
        else {
            solve("P1") { part1(input) }
            solve("P2") { part2(input) }
        }

    }

    private fun <T> verify(label: String, expected: T?, block: () -> T) {
        if (expected == null) {
            println("Day $name $label: skipped (no sample answer)")
            return
        }
        val actual = block()
        check(actual == expected) {
            "$label: expected $expected, got $actual"
        }
        println("Day $name $label: ok ($actual)")
    }

    private fun <T> solve(label: String, block: () -> T) {
        val (result, time) = measureTimedValue(block)
        println("Day $name $label: $result  ($time)")
    }
}