plugins {
    kotlin("jvm") version "2.4.21"
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.9.3"
    }

    register("newDay") {
        group = "advent of code"
        description = "Crea DayNN.kt e i file di input. Uso: ./gradlew newDay [-Pday=N]"

        val dayProperty = providers.gradleProperty("day")
        val srcDir = layout.projectDirectory.dir("src").asFile

        doLast {
            val day = dayProperty.orNull
                ?.let { it.toIntOrNull() ?: throw GradleException("'$it' non è un numero di giorno valido") }
                ?: ((srcDir.listFiles().orEmpty()
                    .mapNotNull { Regex("""Day(\d+)\.kt""").matchEntire(it.name)?.groupValues?.get(1)?.toInt() }
                    .maxOrNull() ?: 0) + 1)

            val name = "Day%02d".format(day)
            val source = srcDir.resolve("$name.kt")
            if (source.exists()) throw GradleException("${source.name} esiste già")

            source.writeText(
                """
                    
                fun main() {
                    fun part1(input: List<String>): Int = 0

                    fun part2(input: List<String>): Int = 0

                    val testInput = readInput("${name}_test")
                    checkResult("part1 test", part1(testInput), 0)
                    checkResult("part2 test", part2(testInput), 0)

                    val input = readInput("$name")
                    part1(input).println()
                    part2(input).println()
                }

                """.trimIndent()
            )
            listOf("$name.txt", "${name}_test.txt")
                .map(srcDir::resolve)
                .filterNot { it.exists() }
                .forEach { it.createNewFile() }

            println("Creati src/$name.kt, src/$name.txt, src/${name}_test.txt")
        }
    }
}
