
package com.bydmate.app.data.remote

import okhttp3.HttpUrl.Companion.toHttpUrlOrNull

object YandexCloud {

    private const val HOST_SUFFIX = ".api.cloud.yandex.net"
    private const val MODEL_SCHEME = "gpt://"
    const val PROJECT_HEADER = "OpenAI-Project"
    const val DEFAULT_BASE_URL = "https://llm.api.cloud.yandex.net/v1"

    fun isYandexBaseUrl(baseUrl: String): Boolean {
        val host = baseUrl.trim().toHttpUrlOrNull()?.host ?: return false
        return host.endsWith(HOST_SUFFIX)
    }

    fun folderFromModel(model: String): String? {
        val m = model.trim()
        if (!m.startsWith(MODEL_SCHEME)) return null
        return m.removePrefix(MODEL_SCHEME).substringBefore('/').takeIf { it.isNotBlank() }
    }

    fun headers(baseUrl: String, model: String): Map<String, String> {
        if (!isYandexBaseUrl(baseUrl)) return emptyMap()
        val folder = folderFromModel(model) ?: return emptyMap()
        return mapOf(PROJECT_HEADER to folder)
    }
}
