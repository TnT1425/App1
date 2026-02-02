package com.example.app1

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import android.widget.Button
import android.widget.EditText
import androidx.activity.ComponentActivity
import com.example.app1.API.ApiService
import com.example.app1.API.NameSearchReponse
import okhttp3.OkHttpClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : ComponentActivity() {

    private lateinit var btnSearch: Button
    private lateinit var edtSearch: EditText
    private lateinit var apiService: ApiService
    private lateinit var rcvList: RecyclerView
    private lateinit var txtResult: TextView
    private lateinit var btnSearchFeature: Button
    private var BASE_URL = "https://untentered-adalynn-wickedly.ngrok-free.dev/"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnSearch = findViewById(R.id.btn_Search)
        edtSearch = findViewById(R.id.edtSearch)
        rcvList = findViewById(R.id.rcvList)
        txtResult = findViewById(R.id.txtResult)
        btnSearchFeature = findViewById(R.id.btn_SearchFeature)



        rcvList.layoutManager = LinearLayoutManager(this)

        val client = OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .addHeader("ngrok-skip-browser-warning", "true")
                    .build()
                chain.proceed(request)
            }
            .build()
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        apiService = retrofit.create(ApiService::class.java)

        btnSearch.setOnClickListener {
            val  query = edtSearch.text.toString().trim()
            fetchImages(query,isFeatureSearch = false)

        }
        btnSearchFeature.setOnClickListener {
            val query = edtSearch.text.toString().trim()
            if (query.isEmpty()) {
                txtResult.text = "Hãy nhập đặc điểm (vd: tóc xanh)"
                return@setOnClickListener
            }
            fetchImages(query, isFeatureSearch = true)
        }
        fetchImages("", false)
    }

    private fun fetchImages(query: String, isFeatureSearch: Boolean) {
        txtResult.text = if (isFeatureSearch) "Đang phân tích..." else "Đang tìm..."

        val call = if (isFeatureSearch) {
            apiService.searchByFeature(query)
        } else {
            apiService.searchByName(query)
        }

        call.enqueue(object : Callback<NameSearchReponse> {
            override fun onResponse(call: Call<NameSearchReponse>, response: Response<NameSearchReponse>) {
                val list = response.body()?.data

                if (!list.isNullOrEmpty()) {
                    txtResult.text = "✅ Tìm thấy ${list.size} kết quả"
                    // Đổ vào RecyclerView
                    rcvList.adapter = CharacterAdapter(list)
                } else {
                    txtResult.text = "❌ Không tìm thấy kết quả nào"
                    rcvList.adapter = null
                }
            }

            override fun onFailure(call: Call<NameSearchReponse>, t: Throwable) {
                txtResult.text = "Lỗi: ${t.message}"
            }
        })
    }

}



