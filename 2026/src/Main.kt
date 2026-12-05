import kotlin.system.exitProcess

/** Register each new day here. */
private val days: Map<Int, Day<*, *>> = listOf(
    Day01,
    Day02,
    Day03,
    Day04,
    Day05
).associateBy { it.number }

private const val USAGE = """Usage: [all | <day>...] [--sample]
  (no day)   run the latest day
  all        run every registered day
  1 3 12     run the given days
  --sample   verify against sample input (without it: solve the real input)"""

fun main(args: Array<String>) {
    val (flags, targets) = args.partition { it.startsWith("--") }

    if (flags.any { it != "--sample" }) {
        println(USAGE)
        exitProcess(2)
    }
    val sample = "--sample" in flags

    val selected: List<Int> = when {
        targets.isEmpty() -> listOf(days.keys.max())
        targets.any { it.equals("all", ignoreCase = true) } -> days.keys.sorted()
        else -> targets.map {
            it.toIntOrNull() ?: run {
                println("Not a day: '$it'\n$USAGE")
                exitProcess(2)
            }
        }
    }

    var failed = false
    for (number in selected) {
        val day = days[number]
        if (day == null) {
            println("Day ${number.toString().padStart(2, '0')}: not implemented")
            failed = true
            continue
        }
        try {
            if (!day.run(sample)) failed = true
        } catch (e: Throwable) {
            // keep going so one broken day doesn't hide the others
            println("Day ${number.toString().padStart(2, '0')} FAILED: ${e.message ?: e}")
            failed = true
        }
    }
    if (failed) exitProcess(1)
}
