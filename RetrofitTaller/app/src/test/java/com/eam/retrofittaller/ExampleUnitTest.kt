package com.eam.retrofittaller

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.eam.retrofittaller.data.network.CatApi
import kotlinx.coroutines.runBlocking
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.*

class CatApiTest {
    private lateinit var mockWebServer: MockWebServer
    private lateinit var api: CatApi

    @Before fun setup() {
        mockWebServer = MockWebServer()
        mockWebServer.start()
        api = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CatApi::class.java)
    }

    @After fun tearDown() {
        mockWebServer.shutdown()
    }

    @Test fun testGetRandomCat_parsesResponse() = runBlocking {
        val body = """[{"url": "https://test.com/cat.jpg"}]"""
        mockWebServer.enqueue(MockResponse().setBody(body))
        val result = api.getRandomCat()
        Assert.assertEquals("https://test.com/cat.jpg", result[0].url)
    }
}