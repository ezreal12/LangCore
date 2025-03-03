package com.siusiu.langcore

/**
 * Ollama API 호출을 담당하는 서비스 객체입니다.
 * /api/generate, /api/chat, /api/create 등 각 엔드포인트별 함수를 제공합니다.
 */
object OllamaApiService {

    private const val BASE_URL = "http://125.246.247.248:11434"
    /**
     * /api/generate 엔드포인트를 호출하여 텍스트 생성을 수행합니다.
     *
     * 필수 매개변수:
     * @param model 사용할 모델 이름 (예: "llama3.2")
     *
     * 선택 매개변수:
     * @param prompt 모델에 전달할 프롬프트
     * @param suffix 모델 응답 후 붙일 텍스트
     * @param images Base64 인코딩된 이미지 리스트(멀티모달 모델용)
     * @param format 출력 형식 (예: "json" 또는 JSON Schema)
     * @param options 추가 모델 파라미터
     * @param system 시스템 메시지
     * @param template 프롬프트 템플릿
     * @param stream 스트리밍 여부
     * @param raw 프롬프트를 있는 그대로 사용할지 여부
     * @param keepAlive 모델 유지 시간 (예: "5m", 0이면 언로드)
     * @param context (deprecated) 이전 대화 컨텍스트
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun generateCompletion(
        model: String,
        prompt: String? = null,
        suffix: String? = null,
        images: List<String>? = null,
        format: Any? = null,
        options: Map<String, Any>? = null,
        system: String? = null,
        template: String? = null,
        stream: Boolean? = null,
        raw: Boolean? = null,
        keepAlive: String? = null,
        context: Any? = null
    ): String? {
        val url = "$BASE_URL/api/generate"
        val requestBody = mutableMapOf<String, Any>("model" to model)
        prompt?.let { requestBody["prompt"] = it }
        suffix?.let { requestBody["suffix"] = it }
        images?.let { requestBody["images"] = it }
        format?.let { requestBody["format"] = it }
        options?.let { requestBody["options"] = it }
        system?.let { requestBody["system"] = it }
        template?.let { requestBody["template"] = it }
        stream?.let { requestBody["stream"] = it }
        raw?.let { requestBody["raw"] = it }
        keepAlive?.let { requestBody["keep_alive"] = it }
        context?.let { requestBody["context"] = it }
        val jsonBody = mapToJson(requestBody)
        return NetworkClient.post(url, jsonBody)
    }

    /**
     * /api/chat 엔드포인트를 호출하여 채팅 응답을 생성합니다.
     *
     * 필수 매개변수:
     * @param model 사용할 모델 이름
     *
     * 선택 매개변수:
     * @param messages 채팅 메시지 리스트 (role, content 등 포함)
     * @param tools 모델이 사용할 도구 정의 리스트
     * @param format 출력 형식 (예: "json" 또는 JSON Schema)
     * @param options 추가 모델 파라미터
     * @param stream 스트리밍 여부
     * @param keepAlive 모델 유지 시간 (예: "5m")
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun generateChatCompletion(
        model: String,
        messages: List<Map<String, Any>>? = null,
        tools: List<Map<String, Any>>? = null,
        format: Any? = null,
        options: Map<String, Any>? = null,
        stream: Boolean? = null,
        keepAlive: String? = null
    ): String? {
        val url = "$BASE_URL/api/chat"
        val requestBody = mutableMapOf<String, Any>("model" to model)
        messages?.let { requestBody["messages"] = it }
        tools?.let { requestBody["tools"] = it }
        format?.let { requestBody["format"] = it }
        options?.let { requestBody["options"] = it }
        stream?.let { requestBody["stream"] = it }
        keepAlive?.let { requestBody["keep_alive"] = it }
        val jsonBody = mapToJson(requestBody)
        return NetworkClient.post(url, jsonBody)
    }

    /**
     * /api/create 엔드포인트를 호출하여 새 모델을 생성합니다.
     *
     * 필수 매개변수:
     * @param model 새로 생성할 모델 이름
     *
     * 선택 매개변수:
     * @param from 기존 모델 이름 (복사 혹은 기반 모델)
     * @param files 파일 목록({ "filename": "sha256:..." })
     * @param adapters LORA 어댑터 파일 목록
     * @param template 프롬프트 템플릿
     * @param license 모델 라이선스 (문자열 혹은 문자열 리스트)
     * @param system 시스템 프롬프트
     * @param parameters 추가 모델 파라미터
     * @param messages 대화형 모델 생성 시 초기 메시지 리스트
     * @param stream 스트리밍 여부
     * @param quantize 퀀타이즈 방식 (예: "q4_K_M")
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun createModel(
        model: String,
        from: String? = null,
        files: Map<String, String>? = null,
        adapters: Map<String, String>? = null,
        template: String? = null,
        license: Any? = null,
        system: String? = null,
        parameters: Map<String, Any>? = null,
        messages: List<Map<String, Any>>? = null,
        stream: Boolean? = null,
        quantize: String? = null
    ): String? {
        val url = "$BASE_URL/api/create"
        val requestBody = mutableMapOf<String, Any>("model" to model)
        from?.let { requestBody["from"] = it }
        files?.let { requestBody["files"] = it }
        adapters?.let { requestBody["adapters"] = it }
        template?.let { requestBody["template"] = it }
        license?.let { requestBody["license"] = it }
        system?.let { requestBody["system"] = it }
        parameters?.let { requestBody["parameters"] = it }
        messages?.let { requestBody["messages"] = it }
        stream?.let { requestBody["stream"] = it }
        quantize?.let { requestBody["quantize"] = it }
        val jsonBody = mapToJson(requestBody)
        return NetworkClient.post(url, jsonBody)
    }

    /**
     * /api/tags 엔드포인트를 호출하여 로컬에 존재하는 모델 목록을 가져옵니다.
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun listLocalModels(): String? {
        val url = "$BASE_URL/api/tags"
        return NetworkClient.get(url)
    }

    /**
     * /api/show 엔드포인트를 호출하여 특정 모델의 정보를 조회합니다.
     *
     * 필수 매개변수:
     * @param model 조회할 모델 이름
     *
     * 선택 매개변수:
     * @param verbose 상세 정보 포함 여부 (기본 false)
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun showModelInfo(model: String, verbose: Boolean? = null): String? {
        val url = "$BASE_URL/api/show"
        val requestBody = mutableMapOf<String, Any>("model" to model)
        verbose?.let { requestBody["verbose"] = it }
        val jsonBody = mapToJson(requestBody)
        return NetworkClient.post(url, jsonBody)
    }

    /**
     * /api/copy 엔드포인트를 호출하여 기존 모델을 다른 이름으로 복사합니다.
     *
     * 필수 매개변수:
     * @param source      복사할 원본 모델 이름
     * @param destination 새 모델 이름
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun copyModel(source: String, destination: String): String? {
        val url = "$BASE_URL/api/copy"
        val requestBody = mapOf("source" to source, "destination" to destination)
        val jsonBody = mapToJson(requestBody)
        return NetworkClient.post(url, jsonBody)
    }

    /**
     * /api/delete 엔드포인트를 호출하여 모델을 삭제합니다.
     *
     * 필수 매개변수:
     * @param model 삭제할 모델 이름
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun deleteModel(model: String): String? {
        val url = "$BASE_URL/api/delete"
        val requestBody = mapOf("model" to model)
        val jsonBody = mapToJson(requestBody)
        return NetworkClient.post(url, jsonBody)
    }

    /**
     * /api/pull 엔드포인트를 호출하여 모델을 다운로드합니다.
     *
     * 필수 매개변수:
     * @param model 다운로드할 모델 이름
     *
     * 선택 매개변수:
     * @param insecure insecure 연결 허용 여부
     * @param stream 스트리밍 여부
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun pullModel(model: String, insecure: Boolean? = null, stream: Boolean? = null): String? {
        val url = "$BASE_URL/api/pull"
        val requestBody = mutableMapOf<String, Any>("model" to model)
        insecure?.let { requestBody["insecure"] = it }
        stream?.let { requestBody["stream"] = it }
        val jsonBody = mapToJson(requestBody)
        return NetworkClient.post(url, jsonBody)
    }

    /**
     * /api/push 엔드포인트를 호출하여 모델을 업로드합니다.
     *
     * 필수 매개변수:
     * @param model 업로드할 모델 이름 (예: "namespace/모델명:tag")
     *
     * 선택 매개변수:
     * @param insecure insecure 연결 허용 여부
     * @param stream 스트리밍 여부
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun pushModel(model: String, insecure: Boolean? = null, stream: Boolean? = null): String? {
        val url = "$BASE_URL/api/push"
        val requestBody = mutableMapOf<String, Any>("model" to model)
        insecure?.let { requestBody["insecure"] = it }
        stream?.let { requestBody["stream"] = it }
        val jsonBody = mapToJson(requestBody)
        return NetworkClient.post(url, jsonBody)
    }

    /**
     * /api/embed 엔드포인트를 호출하여 문장 임베딩을 생성합니다.
     *
     * 필수 매개변수:
     * @param model 사용할 모델 이름 (예: "all-minilm")
     * @param input 텍스트(문자열) 또는 텍스트 배열
     *
     * 선택 매개변수:
     * @param truncate context 길이 초과 시 텍스트 잘라내기 여부 (기본 true)
     * @param options 추가 모델 파라미터
     * @param keepAlive 모델 유지 시간 (예: "5m")
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun generateEmbeddings(
        model: String,
        input: Any,
        truncate: Boolean? = null,
        options: Map<String, Any>? = null,
        keepAlive: String? = null
    ): String? {
        val url = "$BASE_URL/api/embed"
        val requestBody = mutableMapOf<String, Any>("model" to model, "input" to input)
        truncate?.let { requestBody["truncate"] = it }
        options?.let { requestBody["options"] = it }
        keepAlive?.let { requestBody["keep_alive"] = it }
        val jsonBody = mapToJson(requestBody)
        return NetworkClient.post(url, jsonBody)
    }

    /**
     * /api/ps 엔드포인트를 호출하여 현재 메모리에 로드된 모델 목록을 조회합니다.
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun listRunningModels(): String? {
        val url = "$BASE_URL/api/ps"
        return NetworkClient.get(url)
    }

    /**
     * /api/version 엔드포인트를 호출하여 Ollama 버전 정보를 조회합니다.
     *
     * @return 서버 응답 문자열 또는 null
     */
    fun getVersion(): String? {
        val url = "$BASE_URL/api/version"
        return NetworkClient.get(url)
    }

    // ========================================================================
    // JSON 직렬화 유틸리티 함수 (간단 예제; 실제로는 Gson/Jackson 권장)
    // ========================================================================

    private fun mapToJson(map: Map<String, Any>): String {
        return buildString {
            append("{")
            val entries = map.entries.toList()
            entries.forEachIndexed { i, entry ->
                append("\"${entry.key}\":")
                when (val value = entry.value) {
                    is String -> append("\"$value\"")
                    is Number, is Boolean -> append("$value")
                    is Map<*, *> -> append(mapToJson(value as Map<String, Any>))
                    is List<*> -> append(listToJson(value))
                    else -> append("\"$value\"")
                }
                if (i < entries.size - 1) append(",")
            }
            append("}")
        }
    }

    private fun listToJson(list: List<*>): String {
        return buildString {
            append("[")
            list.forEachIndexed { i, item ->
                when (item) {
                    is String -> append("\"$item\"")
                    is Number, is Boolean -> append("$item")
                    is Map<*, *> -> append(mapToJson(item as Map<String, Any>))
                    is List<*> -> append(listToJson(item))
                    else -> append("\"$item\"")
                }
                if (i < list.size - 1) append(",")
            }
            append("]")
        }
    }
}
