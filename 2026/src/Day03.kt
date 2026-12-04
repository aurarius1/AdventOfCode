import utils.Grid
import utils.Vec2d

object Day03 : Day<Long, Long>(3) {
    override val sampleAnswer1: Long = 2
    override val sampleAnswer2: Long = 4

    private fun getTrees(input: Grid): Set<Vec2d> {
        val trees = mutableSetOf<Vec2d>()
        for(row in input.rows()){
            for(col in input.cols(row))
            {
                val p = Vec2d(row, col)
                if(input.get(p) == '#'){
                    trees.add(p)
                }
            }
        }
        return trees.toHashSet()
    }

    private fun solvePuzzle(grid: Grid, part: Int): Long {
        val checked = mutableSetOf<Set<Vec2d>>()
        val trees = getTrees(grid)

        for(a in trees){
            for(b in trees){
                if (a == b){
                    continue
                }

                val direction = (b-a).rotateClockwise()
                // not grid aligned
                if(part == 1 && direction.row != 0 && direction.col != 0){
                    continue
                }
                val c = a + direction
                val d = b + direction

                if(c in trees && d in trees){
                    checked.add(setOf(a, b, c, d))
                }
            }
        }
        return checked.size.toLong()
    }

    override fun part1(input: List<String>): Long {
        // TODO PROBABLY PARSE THE INPUT IN A GRID DATACLASS
        return solvePuzzle(Grid(input), 1)

        // initial solution
        /*var squares = 0L
        for (row in input.indices){
            for (col in input[row].indices){
                val p = Vec2d(row, col)

                if (input[p] != '#') {
                    continue
                }

                for(col2 in col+1..<input[row].length){
                    val p2 = Vec2d(row, col2)
                    if(input[p2] == '#'){
                        val dist = col2 - col;

                        val p3 = Vec2d(row + dist, col)
                        val p4 = Vec2d(row + dist, col2)

                        if(input[p3] == '#' && input[p4] == '#')
                        {
                            squares++
                        }

                    }
                }
            }
        }
        return squares*/
    }


    override fun part2(input: List<String>): Long {
        return solvePuzzle(Grid(input), 2)
    }
}
