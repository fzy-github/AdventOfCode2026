import kotlin.time.measureTime


fun main() {
    println("Part 1: ${Day02.part1()}")
    println("Part 2: ${Day02.part2()}")
}


class Day02 {
    companion object Solutions {   
        fun part1(): String {
            val waypoints = arrayOf("r", "o", "y", "g", "b", "v")
            var program = readInput("day_02.txt").reduce { x, y -> y + x }
            // println()
            // println("program: $program")
            var length = 0
            
            var iter = 0
            program
                .split("")
                .drop(1)
                .dropLast(1)
                .forEach { step ->
                // println("waypoint[iter]: ${waypoints[iter]}, step: $step, iter: $iter, length: $length")
                
                if (waypoints[iter] == step) {
                    length += 1
                    iter++
                    iter %= waypoints.size
                }
                
                while (waypoints[iter] != step) {
                    length += 1
                    iter++
                    iter %= waypoints.size
                    // println("\t waypoint[iter]: ${waypoints[iter]}, step: $step, iter: $iter, length: $length")
                }
                
            }
         
            return "$length"   
        }
        
        
        fun part2(): String {
            val waypoints = arrayOf("r", "o", "y", "g", "b", "v")
            var program = readInput("day_02.txt").reduce { x, y -> y + x }
            // println()
            // println("program: $program")
            var length = 0
            
            var lengths = mapOf(
                "r" to arrayOf("r", "v", "b", "g", "y", "o"),
                        "o" to arrayOf("o", "r", "v", "b", "g", "y"),
                        "y" to arrayOf("y", "o", "r", "v", "b", "g"),
                        "g" to arrayOf("g", "y", "o", "r", "v", "b"),
                        "b" to arrayOf("b", "g", "y", "o", "r", "v"),
                        "v" to arrayOf("v", "b", "g", "y", "o", "r"),
                    )
                    
            var optimized = ""
            var curerntStep = waypoints[0]
            var programStrings = program.split("").drop(1).dropLast(1).toMutableList()

           while(programStrings.isNotEmpty()) {
                var possibilities = lengths[curerntStep]
                // println("program: $programStrings, possibilities: ${possibilities!!.reduce { x, y-> x+y}} current: $curerntStep, optimized: $optimized")
                loop@ for (it in possibilities!!) { 
                    val idx = programStrings.indexOf(it)
                    if (idx == -1) {
                        // println("\t$it not found in possibilites") 
                        continue@loop
                    }
                    
                    val step = programStrings[idx]
                    optimized += step
                    programStrings.removeAt(idx)
                    curerntStep = step
                    // println("\tfound, new: $step, optimized: $optimized") 
                    break
                }
                
            }
            
            // println("program: $optimized")
            
            var iter = 0
            optimized
                .split("")
                .drop(1)
                .dropLast(1)
                .forEach { step ->
                // println("waypoint[iter]: ${waypoints[iter]}, step: $step, iter: $iter, length: $length")
                
                if (waypoints[iter] == step) {
                    length += 1
                    iter++
                    iter %= waypoints.size
                }
                
                while (waypoints[iter] != step) {
                    length += 1
                    iter++
                    iter %= waypoints.size
                    // println("\t waypoint[iter]: ${waypoints[iter]}, step: $step, iter: $iter, length: $length")
                }
                
            }
         
            return "$length"   
        }
    }
}