package id.ac.itera.laporkampus.latihan

import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlin.random.Random
import kotlin.time.measureTime

suspend fun fetchUserProfile(userId: String): String {
    delay(1000)
    return "User: John Doe"
}

suspend fun fetchUserPosts(userId: String): List<String> {
    delay(800)
    return listOf("Post 1", "Post 2", "Post 3")
}

/** Target: sekitar 1000 ms, bukan 1800 ms. */
suspend fun handsOn1() = coroutineScope {
    val waktu = measureTime {
        val profile = async { fetchUserProfile("u1") }
        val posts = async { fetchUserPosts("u1") }
        println(profile.await())
        println(posts.await())
    }
    println("Waktu: ${waktu.inWholeMilliseconds}ms")
}

fun temperatureSensor(): Flow<Int> = flow {
    repeat(10) {
        delay(500)
        val temp = Random.nextInt(20, 40)
        emit(temp)
    }
}

/** Saring suhu di atas 30 derajat, ubah jadi pesan peringatan, tampilkan. */
suspend fun handsOn2() {
    temperatureSensor()
        .filter { it > 30 }
        .map { "WARNING: Suhu tinggi terdeteksi: ${it}°C" }
        .collect { println(it) }
}

class CounterManager {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    fun increment() {
        _count.value++
    }

    fun decrement() {
        if (_count.value > 0) _count.value--
    }

    fun reset() {
        _count.value = 0
    }
}

suspend fun handsOn3() = coroutineScope {
    val counter = CounterManager()
    val job = launch {
        counter.count.collect { println("Count: $it") }
    }
    delay(100); counter.increment()
    delay(100); counter.increment()
    delay(100); counter.decrement()
    delay(100); counter.reset()
    delay(100); counter.decrement()
    delay(100); counter.reset()
    delay(100)
    job.cancel()
}