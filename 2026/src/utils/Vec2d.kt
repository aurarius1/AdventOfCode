package utils

data class Vec2d(val row: Int, val col: Int){
    operator fun plus(other: Vec2d) = Vec2d (row + other.row, col + other.col)
    operator fun minus(other: Vec2d) = Vec2d(row - other.row, col - other.col)

    fun rotateClockwise() = Vec2d(col, -row)
}
