package com.siusiu.langcore

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        testNetwork()
    }

    private fun testNetwork() {
        // 코루틴을 사용한 비동기 요청
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val getResult = NetworkClient.get("https://api.github.com/")
                Log.d("MainActivity", "GET result: $getResult")
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@MainActivity, "GET 성공", Toast.LENGTH_SHORT).show()
                }

                val postResult = NetworkClient.post(
                    "https://httpbin.org/post",
                    """{"message":"Hello, LangCore!"}"""
                )
                Log.d("MainActivity", "POST result: $postResult")
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@MainActivity, "POST 성공", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Log.e("MainActivity", "Network error", e)
                withContext(Dispatchers.Main) {
                    Toast.makeText(this@MainActivity, "Network error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}