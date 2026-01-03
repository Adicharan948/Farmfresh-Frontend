package com.example.farmfresh.api;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    // 🔹 REAL DEVICE (Laptop IP – same Wi-Fi)
    private static final String BASE_URL_REAL_DEVICE =
            "http://10.171.229.154/farmfresh_api/";


    // 🔹 ANDROID EMULATOR ONLY
    // private static final String BASE_URL_EMULATOR =
    //         "http://10.0.2.2/farmfresh_api/";

    // ✅ SELECT ENVIRONMENT
    private static final String BASE_URL = BASE_URL_REAL_DEVICE;

    private static ApiService apiService;

    private ApiClient() {}

    public static ApiService getClient() {

        if (apiService == null) {

            // 🔍 LOG FULL REQUEST / RESPONSE (VERY IMPORTANT FOR DEBUG)
            HttpLoggingInterceptor logging =
                    new HttpLoggingInterceptor();
            logging.setLevel(HttpLoggingInterceptor.Level.BODY);

            OkHttpClient client = new OkHttpClient.Builder()
                    .addInterceptor(logging)
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .writeTimeout(30, TimeUnit.SECONDS)
                    .build();

            Gson gson = new GsonBuilder()
                    .setLenient()
                    .create();

            Retrofit retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)   // ✅ CORRECT
                    .client(client)
                    .addConverterFactory(
                            GsonConverterFactory.create(gson)
                    )
                    .build();

            apiService = retrofit.create(ApiService.class);
        }

        return apiService;
    }
}
