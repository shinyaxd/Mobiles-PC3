package com.SicchaHV.pc3mobiles

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

// Modelos de datos
data class BookResponse(val items: List<BookItem>)
data class BookItem(val id: String, val volumeInfo: VolumeInfo)
data class VolumeInfo(val title: String, val imageLinks: ImageLinks?)
data class ImageLinks(val thumbnail: String)

// Interfaz del Servicio
interface BooksApiService {
    @GET("volumes")
    suspend fun getBooks(@Query("q") query: String): BookResponse
}

// Objeto de Retrofit
object BooksApi {
    private const val BASE_URL = "https://www.googleapis.com/books/v1/"

    private val retrofit = Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create())
        .baseUrl(BASE_URL)
        .build()

    val retrofitService: BooksApiService by lazy {
        retrofit.create(BooksApiService::class.java)
    }
}