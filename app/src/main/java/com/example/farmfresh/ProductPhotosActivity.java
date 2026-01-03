package com.example.farmfresh;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.ApiResponse;
import com.example.farmfresh.utils.FileUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductPhotosActivity extends AppCompatActivity {

    private TextView photoCountText;
    private Button choosePhotosBtn, addProductBtn;

    private final List<Uri> selectedImages = new ArrayList<>();

    private static final int MAX_IMAGES = 5;
    private static final long MAX_IMAGE_SIZE = 2 * 1024 * 1024; // 2MB

    private int productId; // ✅ REQUIRED

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_photos);

        photoCountText = findViewById(R.id.photo_count_text);
        choosePhotosBtn = findViewById(R.id.choose_photos_button);
        addProductBtn = findViewById(R.id.add_product_button);

        // 🔒 Disable button initially
        addProductBtn.setEnabled(false);

        // ✅ RECEIVE PRODUCT ID
        productId = getIntent().getIntExtra("product_id", 0);
        if (productId == 0) {
            showToast("Product ID missing", R.drawable.ic_error);
            finish();
            return;
        }

        choosePhotosBtn.setOnClickListener(v -> openGallery());

        addProductBtn.setOnClickListener(v -> {
            if (selectedImages.isEmpty()) {
                showToast("Please upload at least 1 image", R.drawable.ic_error);
                return;
            }
            uploadImages();
        });
    }

    /* ================= IMAGE PICKER ================= */

    private void openGallery() {
        if (selectedImages.size() >= MAX_IMAGES) {
            showToast("You can upload only 5 images", R.drawable.ic_error);
            return;
        }
        imagePicker.launch("image/*");
    }

    private final ActivityResultLauncher<String> imagePicker =
            registerForActivityResult(
                    new ActivityResultContracts.GetMultipleContents(),
                    uris -> {
                        if (uris == null || uris.isEmpty()) return;

                        for (Uri uri : uris) {
                            if (selectedImages.size() >= MAX_IMAGES) break;
                            if (isValidImage(uri)) {
                                selectedImages.add(uri);
                            }
                        }

                        photoCountText.setText(
                                selectedImages.size() + " of 5 photos added"
                        );

                        // ✅ ENABLE BUTTON AFTER IMAGE SELECTION
                        if (!selectedImages.isEmpty()) {
                            addProductBtn.setEnabled(true);
                        }
                    }
            );

    /* ================= UPLOAD IMAGES ================= */

    private void uploadImages() {

        addProductBtn.setEnabled(false);

        ApiService apiService = ApiClient.getClient();
        List<MultipartBody.Part> imageParts = new ArrayList<>();

        for (Uri uri : selectedImages) {
            File file = FileUtils.getFile(this, uri);

            if (file == null || !file.exists()) {
                showToast("Invalid image file", R.drawable.ic_error);
                addProductBtn.setEnabled(true);
                return;
            }

            RequestBody reqFile =
                    RequestBody.create(file, MediaType.parse("image/*"));

            MultipartBody.Part body =
                    MultipartBody.Part.createFormData(
                            "images[]",
                            file.getName(),
                            reqFile
                    );

            imageParts.add(body);
        }

        RequestBody productIdBody =
                RequestBody.create(
                        String.valueOf(productId),
                        MediaType.parse("text/plain")
                );

        apiService.uploadProductImages(productIdBody, imageParts)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(
                            Call<ApiResponse> call,
                            Response<ApiResponse> response
                    ) {
                        addProductBtn.setEnabled(true);

                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            showToast(
                                    "Product added successfully",
                                    R.drawable.ic_success
                            );

                            startActivity(new Intent(
                                    ProductPhotosActivity.this,
                                    FarmerDashboardActivity.class
                            ));
                            finish();

                        } else {
                            showToast(
                                    response.body() != null
                                            ? response.body().getMessage()
                                            : "Upload failed",
                                    R.drawable.ic_error
                            );
                        }
                    }

                    @Override
                    public void onFailure(Call<ApiResponse> call, Throwable t) {
                        addProductBtn.setEnabled(true);
                        showToast("Network error", R.drawable.ic_error);
                    }
                });
    }

    /* ================= IMAGE VALIDATION ================= */

    private boolean isValidImage(Uri uri) {
        try {
            String type = getContentResolver().getType(uri);
            if (type == null ||
                    !(type.equals("image/jpeg")
                            || type.equals("image/png")
                            || type.equals("image/webp"))) {

                showToast("Only JPG / PNG / WEBP allowed", R.drawable.ic_error);
                return false;
            }

            Cursor cursor = getContentResolver()
                    .query(uri, null, null, null, null);

            if (cursor != null) {
                int sizeIndex = cursor.getColumnIndex(OpenableColumns.SIZE);
                cursor.moveToFirst();
                long size = cursor.getLong(sizeIndex);
                cursor.close();

                if (size > MAX_IMAGE_SIZE) {
                    showToast("Image too large (2MB max)", R.drawable.ic_error);
                    return false;
                }
            }

            return true;

        } catch (Exception e) {
            return false;
        }
    }

    /* ================= CUSTOM TOAST ================= */

    private void showToast(String message, int iconResId) {
        View layout = LayoutInflater.from(this)
                .inflate(R.layout.custom_toast, null);

        ((ImageView) layout.findViewById(R.id.toast_icon))
                .setImageResource(iconResId);

        ((TextView) layout.findViewById(R.id.toast_text))
                .setText(message);

        Toast toast = new Toast(this);
        toast.setView(layout);
        toast.setGravity(Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL, 0, 200);
        toast.setDuration(Toast.LENGTH_LONG);
        toast.show();
    }
}
