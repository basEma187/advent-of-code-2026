import java.math.BigInteger
import java.security.MessageDigest
import kotlin.io.path.Path
import kotlin.io.path.readText

/**
 * Reads lines from the given input txt file.
 */
fun readInput(name: String) = Path("src/$name.txt").readText().trim().lines()

/**
 * Reads the given input txt file as a list of Int, one per line.
 */
fun readInputAsInts(name: String) = readInput(name).map { it.trim().toInt() }

/**
 * Reads the given input txt file as a list of Long, one per line.
 */
fun readInputAsLongs(name: String) = readInput(name).map { it.trim().toLong() }

/**
 * Converts string to md5 hash.
 */
fun String.md5() = BigInteger(1, MessageDigest.getInstance("MD5").digest(toByteArray()))
    .toString(16)
    .padStart(32, '0')

/**
 * The cleaner shorthand for printing output.
 */
fun Any?.println() = println(this)
