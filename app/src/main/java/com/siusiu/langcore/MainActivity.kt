package com.siusiu.langcore

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {

    // 디버그 모드 활성 여부
    private val DEBUG_MODE = true

    // API 결과를 표시할 TextView
    private lateinit var textViewResult: TextView
    // 디버그 로그를 표시할 ScrollView 내의 TextView
    private lateinit var textViewDebug: TextView
    // 디버그 로그 누적 리스트
    private val debugLogs = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        textViewResult = findViewById(R.id.textViewResult)
        textViewDebug = findViewById(R.id.textViewDebug)

        // 디버그 모드일 경우 로그 UI를 보이도록 설정
        textViewDebug.visibility = if (DEBUG_MODE) View.VISIBLE else View.GONE

        testOllamaApi()
    }


    /**
     * OllamaApiService를 활용하여 generateCompletion API를 호출하고, 결과를 TextView에 표시합니다.
     */
    private fun testOllamaApi() {
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val response = OllamaApiService.generateCompletion(
                    model = "llama3:latest",
                    prompt = "Why is the sky blue?",
                    stream = false
                )
                Log.d("MainActivity", "Ollama generateCompletion response: $response")
                appendDebugLog("Ollama generateCompletion response: $response")
                withContext(Dispatchers.Main) {
                    textViewResult.text = "Ollama API Result:\n$response"
                    Toast.makeText(this@MainActivity, "Ollama API 호출 성공", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Log.e("MainActivity", "Ollama API error", e)
                appendDebugLog("Ollama API error: ${e.message}")
                withContext(Dispatchers.Main) {
                    textViewResult.text = "Ollama API Error:\n${e.message}"
                    Toast.makeText(this@MainActivity, "Ollama API error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    /**
     * 디버그 로그 메시지를 누적하여 debug TextView에 표시합니다.
     */
    private suspend fun appendDebugLog(message: String) {
        if (DEBUG_MODE) {
            debugLogs.add(message)
            withContext(Dispatchers.Main) {
                textViewDebug.text = debugLogs.joinToString(separator = "\n")
                // 스크롤뷰의 경우, 자동 스크롤을 원하면 아래 코드를 추가할 수 있습니다.
                (textViewDebug.parent as? ScrollView)?.fullScroll(View.FOCUS_DOWN)
            }
        }
    }
}
