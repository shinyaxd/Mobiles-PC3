package com.SicchaHV.pc3mobiles

class BooksRepository {
    suspend fun getJazzBooks(): List<BookItem> {
        // Llama al servicio de Retrofit buscando "jazz history"
        return BooksApi.retrofitService.getBooks("jazz history").items
    }
}