# Solutions for [Advent of Code 2026](https://adventofcode.com/2026)

This year's solutions are written in [Kotlin](https://kotlinlang.org/).

## Setup

Everything runs inside a `gradle:8.14-jdk21` container, so nothing besides a container runtime is needed locally.

- `./aoc <day>` starts the container (if needed) and runs the solution for that day, e.g. `./aoc 1`.
- `./aoc stop` stops the container. The Gradle cache survives in the `aoc-gradle-cache` volume.

Alternatively, open the workspace in VS Code with the Dev Containers extension, which uses [devcontainer.json](./.devcontainer/devcontainer.json), and run `gradle run -Pday=<day>`.

## Adding a day

1. Create `src/main/kotlin/DayNN.kt` with a `main()` function (e.g. `Day01.kt`).
2. Put the sample input in `inputs/dayNN_sample.txt` and your puzzle input in `inputs/dayNN.txt`.
3. Use `readInput(day)` / `readInput(day, "_sample")` and `check(actual, expected)` from [Utils.kt](./src/main/kotlin/Utils.kt).

Puzzle inputs are git-ignored, as the Advent of Code author asks; only sample inputs are committed.
