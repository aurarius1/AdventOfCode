import kotlin.time.measureTimedValue

abstract class Day<P1, P2>(val number: Int) {
    private val name = number.toString().padStart(2, '0')

    abstract fun part1(input: List<String>): P1
    abstract fun part2(input: List<String>): P2

    open val sampleAnswer1: P1? = null
    open val sampleAnswer2: P2? = null



    /** Runs both parts; a failing part is reported and the other still runs. Returns true if both succeeded. */
    fun run(sample: Boolean = true): Boolean {
        val input = readInput(name, sample = sample)

        // separate vals (not `&&`) so part 2 runs even when part 1 failed
        val ok1: Boolean
        val ok2: Boolean
        if (sample) {
            ok1 = attempt("Example P1") { verify("Example P1", sampleAnswer1) { part1(input) } }
            ok2 = attempt("Example P2") { verify("Example P2", sampleAnswer2) { part2(input) } }
        } else {
            ok1 = attempt("P1") { solve("P1") { part1(input) } }
            ok2 = attempt("P2") { solve("P2") { part2(input) } }
        }
        return ok1 && ok2
    }

    private fun attempt(label: String, block: () -> Unit): Boolean =
        try {
            block()
            true
        } catch (e: Throwable) {
            println("Day $name $label FAILED: ${e.message ?: e}")
            false
        }

    private fun <T> verify(label: String, expected: T?, block: () -> T) {
        if (expected == null) {
            println("Day $name $label: skipped (no sample answer)")
            return
        }
        val actual = block()
        check(actual == expected) {
            "expected $expected, got $actual"
        }
        println("Day $name $label: ok ($actual)")
    }

    private fun <T> solve(label: String, block: () -> T) {
        val (result, time) = measureTimedValue(block)
        println("Day $name $label: $result  ($time)")
    }
}