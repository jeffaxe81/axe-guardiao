package com.axe.guardiao.network
import okhttp3.OkHttpClient
import java.util.concurrent.TimeUnit
fun secureHttpClient(): OkHttpClient = OkHttpClient.Builder()
    .connectTimeout(5, TimeUnit.SECONDS)
    .readTimeout(15, TimeUnit.SECONDS)
    .writeTimeout(15, TimeUnit.SECONDS)
    .callTimeout(30, TimeUnit.SECONDS)
    .followRedirects(false).followSslRedirects(false)
    .retryOnConnectionFailure(false)
    .addInterceptor { chain ->
        val url=chain.request().url
        if(!url.isHttps || url.username.isNotEmpty() || url.password.isNotEmpty())throw java.io.IOException("Invalid HTTPS endpoint")
        chain.proceed(chain.request())
    }.build()
