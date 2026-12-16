package com.axe.guardiao.network
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit
fun secureHttpClient(): OkHttpClient = OkHttpClient.Builder()
    .connectTimeout(5, TimeUnit.SECONDS)
    .readTimeout(15, TimeUnit.SECONDS)
    .followRedirects(false).followSslRedirects(false)
    .retryOnConnectionFailure(false)
    .addInterceptor { chain ->
        require(chain.request().url.isHttps) { "HTTPS required" }
        chain.proceed(chain.request())
    }.build()
