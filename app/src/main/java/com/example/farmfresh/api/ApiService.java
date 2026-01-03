package com.example.farmfresh.api;

import com.example.farmfresh.model.ApiResponse;
import com.example.farmfresh.model.ProductResponse;
import com.example.farmfresh.model.FarmProfileResponse;

import java.util.List;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;

public interface ApiService {

    /* ================= AUTH ================= */

    @FormUrlEncoded
    @POST("login.php")
    Call<ApiResponse> loginUser(
            @Field("email") String email,
            @Field("password") String password,
            @Field("role") String role
    );

    @FormUrlEncoded
    @POST("register.php")
    Call<ApiResponse> registerUser(
            @Field("name") String name,
            @Field("email") String email,
            @Field("password") String password,
            @Field("role") String role
    );

    @FormUrlEncoded
    @POST("send_otp.php")
    Call<ApiResponse> sendOtp(
            @Field("email") String email
    );

    @FormUrlEncoded
    @POST("verify_otp.php")
    Call<ApiResponse> verifyOtp(
            @Field("email") String email,
            @Field("otp") String otp
    );

    @FormUrlEncoded
    @POST("reset_password.php")
    Call<ApiResponse> resetPassword(
            @Field("email") String email,
            @Field("new_password") String newPassword
    );

    /* ================= FARM PROFILE ================= */

    // 🔥 Save farm details (FarmDetailsActivity)
    @FormUrlEncoded
    @POST("save_farm_profile.php")
    Call<ApiResponse> saveFarmProfile(
            @Field("user_id") int userId,
            @Field("farm_name") String farmName,
            @Field("location") String location,
            @Field("description") String description
    );

    // 🔥 Get farm details (EditProfile + FarmerDashboard)
    @GET("get_farm_profile.php")
    Call<FarmProfileResponse> getFarmProfile(
            @Query("user_id") int userId
    );

    @FormUrlEncoded
    @POST("add_farm_specialities.php")
    Call<ApiResponse> addFarmSpecialities(
            @Field("user_id") int userId,
            @Field("specialities") String specialities
    );

    @Multipart
    @POST("upload_farm_photos.php")
    Call<ApiResponse> uploadFarmPhotos(
            @Part("user_id") RequestBody userId,
            @Part List<MultipartBody.Part> images
    );

    /* ================= FARMER PRODUCTS ================= */

    @FormUrlEncoded
    @POST("farmer_add_product.php")
    Call<ProductResponse> createProduct(
            @Field("farmer_id") int farmerId,
            @Field("name") String name,
            @Field("description") String description,
            @Field("price") String price,
            @Field("unit") String unit,
            @Field("quantity") String quantity,
            @Field("category") String category
    );

    @Multipart
    @POST("upload_product_images.php")
    Call<ApiResponse> uploadProductImages(
            @Part("product_id") RequestBody productId,
            @Part List<MultipartBody.Part> images
    );

    @GET("get_farmer_products.php")
    Call<ProductResponse> getFarmerProducts(
            @Query("farmer_id") int farmerId
    );

    /* ================= CONSUMER PRODUCTS ================= */

    // 🔥 Show all products on consumer dashboard
    @GET("get_products.php")
    Call<ProductResponse> getConsumerProducts();
}
