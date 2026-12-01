import java.io.File

fun readInput(day: Int, suffix: String = ""): List<String> =
    File("inputs/day%02d%s.txt".format(day, suffix)).readLines()

fun readInput(file: String, suffix: String = ""): List<String> =
    File("inputs/${file}".format(file, suffix)).readLines()

fun check(actual: Any, expected: Any) =
    require(actual == expected) { "expected $expected, got $actual" }
