package dev.duck.sample

import android.app.Activity
import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.compose.runtime.*
import dev.duck.model.BaseGreeting
import kotlinx.coroutines.*
import kotlinx.serialization.json.Json

class MainActivity : Activity() {
    private val scope = MainScope()

    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        val label = TextView(this)
        setContentView(label)
        val runId = intent.getStringExtra("runId").orEmpty()
        scope.launch {
            val message = withContext(Dispatchers.Default) {
                val value = (System.nanoTime() and 1).toInt() + 1
                check(BaseGreeting.describe(value > 0) == "Model ready")
                check(JavaGreeting().text(value) == "Hello from Java")
                check(JavaGreeting.render(0) == "Java fallback")
                check(KotlinGreeting().text(-1) == "Kotlin fallback")
                val result = JavaGreeting.render(value)
                check(result == "Hello from Kotlin")
                val number = KotlinGreeting().number(value)
                check(number == 98765432123456789L + (value xor 123456789))
                val data = Message(result, number)
                Json.decodeFromString(Message.serializer(), Json.encodeToString(Message.serializer(), data)).also { check(it == data) }
            }
            val recomposer = Recomposer(coroutineContext)
            val composition = Composition(TextApplier(label), recomposer)
            try {
                composition.setContent { RenderMessage(message, label) }
                check(label.text.toString() == message.result)
                Log.i("DuckSample", "PASS $runId java kotlin coroutine compose serialization")
            } finally {
                composition.dispose()
                recomposer.cancel()
            }
        }
    }

    override fun onDestroy() {
        scope.cancel()
        super.onDestroy()
    }
}

@Composable
private fun RenderMessage(message: Message, label: TextView) {
    SideEffect { label.text = message.result }
}

private class TextApplier(view: TextView) : AbstractApplier<TextView>(view) {
    override fun insertBottomUp(index: Int, instance: TextView) = Unit
    override fun insertTopDown(index: Int, instance: TextView) = Unit
    override fun move(from: Int, to: Int, count: Int) = Unit
    override fun remove(index: Int, count: Int) = Unit
    override fun onClear() = Unit
}
