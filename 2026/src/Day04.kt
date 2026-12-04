object Day04 : Day<Long, Long>(4) {
    override val sampleAnswer1: Long = 31L
    override val sampleAnswer2: Long = 16L

    private fun oldGetMinimumInstructions(colors: String): Long{
        for(size in 1..colors.length){
               val pattern = colors.take(size).toMutableList()
               var good = true
               for( i in colors.indices step pattern.size){
                   var j = -1
                   while(++j < pattern.size && good && i+j < colors.length){
                       if(pattern[j] == '?'){
                           pattern[j] = colors[i+j]
                       } else if(colors[i+j] != pattern[j] && colors[i+j] != '?'){
                           good = false
                       }
                   }
                   if(!good){
                       break
                   }
           }
           if(good){
               return pattern.size.toLong()
           }
       }
        return 0L
    }

    private fun getMinimumInstructions(colors: String): Long {

        for(size in 1..colors.length){
            val pattern = colors.take(size).toMutableList()
            val good = colors.chunked(size).all{ slice ->
                pattern.indices.take(slice.length).all { j ->
                    when {
                        pattern[j] == '?' -> {
                            pattern[j] = slice[j]
                            true
                        }
                        slice[j] == '?' -> true
                        else -> pattern[j] == slice[j]
                    }
                }
            }
            if(good){
                return size.toLong()
            }
        }
        return 0L
    }

    override fun part1(input: List<String>): Long {
        return input.sumOf (::getMinimumInstructions)
    }


    override fun part2(input: List<String>): Long {
        return getMinimumInstructions(input.joinToString(""))
    }
}
