package com.siusiu.langcore

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import java.util.concurrent.TimeUnit
/**
 * 네트워크 요청을 처리하는 싱글톤 객체입니다.
 * HTTP GET과 POST 요청을 실행하고 응답을 처리하는 기능을 제공합니다.
 */
object NetworkClient {
    // 타임아웃 설정을 포함한 OkHttpClient 인스턴스
    private val client = OkHttpClient.Builder()
        .connectTimeout(240, TimeUnit.SECONDS) // 연결 타임아웃 30초
        .readTimeout(240, TimeUnit.SECONDS)    // 응답 읽기 타임아웃 30초
        .writeTimeout(240, TimeUnit.SECONDS)   // 요청 쓰기 타임아웃 30초
        .build()

    @Throws(Exception::class)
    fun get(url: String): String? {
        val request = Request.Builder()
            .url(url)
            .build()
        client.newCall(request).execute().use { response ->
            return handleResponse(response)
        }
    }

    @Throws(Exception::class)
    fun post(url: String, jsonBody: String): String? {
        val mediaType = "application/json; charset=utf-8".toMediaType()
        val requestBody = jsonBody.toRequestBody(mediaType)
        val request = Request.Builder()
            .url(url)
            .post(requestBody)
            .build()
        client.newCall(request).execute().use { response ->
            return handleResponse(response)
        }
    }

    private fun handleResponse(response: Response): String? {
        if (!response.isSuccessful) {
            throw Exception("Network Error: ${response.code}")
        }
        return response.body?.string()
    }
}