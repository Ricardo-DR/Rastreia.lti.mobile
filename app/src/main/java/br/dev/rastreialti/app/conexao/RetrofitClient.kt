package br.dev.rastreialti.app.conexao

import br.dev.rastreialti.app.models.Carga
import br.dev.rastreialti.app.models.Login
import br.dev.rastreialti.app.models.SolicitacaoCargaRequest
import br.dev.rastreialti.app.models.Token
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

interface ApiRequest{
    @POST("login")
    suspend fun login (@Body resquest: Login): Token

    @POST("logout")
    suspend fun logout(@Header("Authorization") authHeader: String)

    @GET("cargas")
    suspend fun listarCargas(
        @Header("Authorization") authHeader: String,
        @Query("status") status: String? = null
    ): List<Carga>

    @GET("cargas/{id}")
    suspend fun listarCargaPorId(
        @Header("Authorization") authHeader: String,
        @Path("id") id: Long
    ): Carga

    @POST("cargas/solicitar")
    suspend fun solicitarCarga(
        @Header("Authorization") authHeader: String,
        @Body request: SolicitacaoCargaRequest
    ): retrofit2.Response<Unit>
}

object RetrofitClient {

    var token: String = ""
    private val json = Json { ignoreUnknownKeys = true }

    private val contentType = "application/json".toMediaType()


    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor( HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY } )
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://web.rastreialti.com.br/api/")
        .client(okHttpClient)
        .addConverterFactory(json.asConverterFactory(contentType))
        .build()

    val apiService: ApiRequest by lazy { retrofit.create(ApiRequest::class.java) }
}