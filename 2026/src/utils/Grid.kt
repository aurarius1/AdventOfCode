package utils


data class Grid(val grid: List<String>){
    private fun isOob(row: Int, col: Int): Boolean = row !in grid.indices || col !in grid[row].indices
    private fun isOob(p: Vec2d): Boolean = this.isOob(p.row, p.col)

    fun get(p: Vec2d): Char? = if(this.isOob(p)) return null else grid[p.row][p.col]

    fun rows(): IntRange = grid.indices
    fun cols(row: Int): IntRange = grid[row].indices
}

