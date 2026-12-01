object Day01 : Day<Long, Long>(1) {
    override val sampleAnswer1: Long = 186276
    override val sampleAnswer2: Long = 193050

    private fun processInput(input: List<String>, order: Comparator<Int>): Long =
        input.groupingBy { it }.eachCount().entries
            .sortedWith(compareBy(order) { it.value })
            .take(3)
            .fold(1L) { acc, entry -> acc * entry.key.toLong() }



    override fun part1(input: List<String>) = processInput(input, reverseOrder())


    override fun part2(input: List<String>) = processInput(input, naturalOrder())
}
