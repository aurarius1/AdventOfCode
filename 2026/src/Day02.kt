object Day02 : Day<Long, Long>(2) {
    override val sampleAnswer1: Long = 16
    override val sampleAnswer2: Long = 32

    val waypoints: List<Char> = listOf('r', 'o', 'y', 'g', 'b', 'v')

    private fun getSteps(currentPosition: Int, nextPosition: Int) =
        (nextPosition - currentPosition - 1).mod(waypoints.size) + 1


    override fun part1(input: List<String>): Long {
        var pos = 0
        var steps = 0L
        for (instruction in input[0].toList()){
            val nextPos = waypoints.indexOf(instruction)
            steps += getSteps(pos, nextPos).toLong()
            pos = nextPos
        }
        return steps
    }


    override fun part2(input: List<String>): Long {
        val instructions = input[0]
            .toList()
            .groupingBy { it }
            .eachCount()
            .toMutableMap()

        var curr = 'r'
        var steps = 0L

        while(instructions.isNotEmpty()){
            var max: Pair<Char, Long> = Pair(' ', -1)
            for (instruction in instructions.keys) {
                val tmp = getSteps(waypoints.indexOf(curr), waypoints.indexOf(instruction)).toLong()
                if(max.second < tmp){
                    max = Pair(instruction, tmp)
                }
            }
            curr = max.first
            steps += max.second
            instructions[curr]?.let { count ->
                if (count > 1) {
                    instructions[curr] = count -1
                } else {
                    instructions -= curr
                }
            }
        }

        return steps
    }
}
