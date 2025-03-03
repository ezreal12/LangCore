package com.siusiu.langcore

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response

/**
 * 네트워크 요청을 처리하는 싱글톤 객체입니다.
 * HTTP GET과 POST 요청을 실행하고 응답을 처리하는 기능을 제공합니다.
 */
object NetworkClient {
    /**
     * HTTP 요청을 실행하기 위한 OkHttpClient 인스턴스입니다.
     * 모든 네트워크 호출에 재사용됩니다.
     */
    private val client = OkHttpClient()

    /**
     * 지정된 URL에 HTTP GET 요청을 보내고 응답을 반환합니다.
     * 
     * @param url 요청을 보낼 대상 URL
     * @return 서버로부터 받은 응답 본문 문자열, 실패 시 null
     * @throws Exception 네트워크 오류 발생 시 또는 서버에서 성공적이지 않은 응답을 반환한 경우
     */
    @Throws(Exception::class)
    fun get(url: String): String? {
        val request = Request.Builder()
            .url(url)
            .build()
        client.newCall(request).execute().use { response ->
            return handleResponse(response)
        }
    }

    /**
     * 지정된 URL에 JSON 본문을 포함한 HTTP POST 요청을 보내고 응답을 반환합니다.
     * 
     * @param url 요청을 보낼 대상 URL
     * @param jsonBody 요청에 포함할 JSON 형식의 문자열 본문
     * @return 서버로부터 받은 응답 본문 문자열, 실패 시 null
     * @throws Exception 네트워크 오류 발생 시 또는 서버에서 성공적이지 않은 응답을 반환한 경우
     */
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

    /**
     * HTTP 응답을 처리하는 유틸리티 메서드입니다.
     * 응답이 성공적인지 확인하고, 성공적이지 않은 경우 예외를 발생시킵니다.
     * 
     * @param response 처리할 HTTP 응답 객체
     * @return 응답 본문 문자열, 본문이 없는 경우 null
     * @throws Exception 응답이 성공적이지 않은 경우(HTTP 상태 코드가 200 범위가 아닌 경우)
     */
    private fun handleResponse(response: Response): String? {
        if (!response.isSuccessful) {
            throw Exception("Network Error: ${response.code}")
        }
        return response.body?.string()
    }
}
