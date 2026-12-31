package com.example.v2rayng.data

import android.util.Base64
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL
import android.net.Uri

class SubscriptionRepository {
    suspend fun fetchSubscription(host: String, username: String, token: String, personalUrl: String?): Result<String> = withContext(Dispatchers.IO) {
        try {
            val cleanHost = host.trimEnd('/')
            require(cleanHost == SecretObfuscator.getFixedHost())
            val base = "$cleanHost/sub/"
            val personal = personalUrl?.takeIf {
                it.startsWith(base) && it.removePrefix(base).matches(Regex("[a-zA-Z0-9_-]{8,128}"))
            }
            val url = URL(personal ?: base + Uri.encode(username))
            val connection = (url.openConnection() as HttpURLConnection).apply {
                useCaches = false
                instanceFollowRedirects = false
                if (personal == null && token.isNotBlank()) setRequestProperty("Authorization", "Bearer $token")
                requestMethod = "GET"
                connectTimeout = 15000
                readTimeout = 15000
                setRequestProperty("User-Agent", "Aether-Android")
            }

            try {
            val responseCode = connection.responseCode
            if (responseCode == HttpURLConnection.HTTP_OK) {
                val userInfoHeader = connection.getHeaderField("Subscription-Userinfo")
                    ?: connection.getHeaderField("subscription-userinfo")
                val aetherUser = connection.getHeaderField("X-Aether-Username")?.trim().orEmpty()
                val aetherEmail = connection.getHeaderField("X-Aether-Email")?.trim().orEmpty()

                val responseBody = connection.inputStream.bufferedReader().use { it.readText() }
                val decoded = try {
                    val bytes = Base64.decode(responseBody.trim(), Base64.DEFAULT)
                    String(bytes, Charsets.UTF_8)
                } catch (e: Exception) {
                    responseBody
                }

                var resultText = decoded
                if (!userInfoHeader.isNullOrBlank()) {
                    resultText = "#subscription-userinfo: $userInfoHeader\n$resultText"
                }
                if (aetherUser.isNotBlank() || aetherEmail.isNotBlank()) {
                    resultText = "#aether-meta: username=$aetherUser&email=$aetherEmail\n$resultText"
                }

                Result.success(resultText)
            } else {
                Result.failure(Exception(if (responseCode == 401) "Войдите в аккаунт повторно" else "HTTP $responseCode"))
            }
            } finally { connection.disconnect() }
        } catch (e: Exception) {
            Result.failure(Exception("${e.javaClass.simpleName}: ${e.localizedMessage ?: "Network error"}"))
        }
    }
}
