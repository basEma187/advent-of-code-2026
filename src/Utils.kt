import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readText

fun readInput(name: String) = Path("src/$name.txt").readText().trim().lines()

fun readInputAsInts(name: String) = readInput(name).map { it.trim().toInt() }

fun readInputAsLongs(name: String) = readInput(name).map { it.trim().toLong() }

fun <T> checkResult(label: String, actual: T, expected: T) =
    println(if (actual == expected) "[OK]   $label: $actual" else "[FAIL] $label: atteso $expected, ottenuto $actual")

fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

fun Any?.println() = println(this)
