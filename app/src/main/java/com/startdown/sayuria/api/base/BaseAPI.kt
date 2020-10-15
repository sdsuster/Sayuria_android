package com.startdown.sayuria.api.base

import com.google.gson.GsonBuilder
import com.google.gson.JsonDeserializer
import com.startdown.sayuria.utils.Configuration
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.*

object BaseAPI {

    private var instance: Retrofit? = null;

    fun getInstance(): Retrofit?{

        if (instance == null) {
            instance =
                buildInstance()
        }
        return instance
    }
    private fun buildInstance(): Retrofit? {
        val clientBuilder = OkHttpClient.Builder()
        val headerAuthorizationInterceptor = Interceptor { chain ->
            var request = chain.request()
//            if (!Session.getToken().equals("")) {
//                val headers = request.headers().newBuilder()
//                    .add("Authorization", Session.getToken())
//                    .build()
//                request = request.newBuilder().headers(headers).build()
//            }
            chain.proceed(request)
        }
        clientBuilder.addInterceptor(headerAuthorizationInterceptor)
        val builder = GsonBuilder()
        builder.registerTypeAdapter(Date::class.java,
            JsonDeserializer { json, typeOfT, context -> Date(json.asJsonPrimitive.asLong) })
        return Retrofit.Builder()
            .baseUrl(Configuration.BaseAPI)
            .client(clientBuilder.build())
            .addConverterFactory(GsonConverterFactory.create(builder.create()))
            .build()
    }
}