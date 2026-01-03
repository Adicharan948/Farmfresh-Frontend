package com.example.farmfresh;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.example.farmfresh.api.ApiClient;
import com.example.farmfresh.api.ApiService;
import com.example.farmfresh.model.ApiResponse;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class FarmPhotosActivity extends AppCompatActivity {

    private static final int REQUEST_CAMERA = 1;
    private static final int REQUEST_GALLERY = 2;
    private static final int PERMISSION_REQUEST_CODE = 100;

    private LinearLayout uploadPhotosContainer, photosContainer;
    private TextView photosAddedText;
    private Button backButton, completeSetupButton;

    private final ArrayList<Uri> selectedPhotoUris = new ArrayList<>();
    private int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farm_photos);

        uploadPhotosContainer = findViewById(R.id.upload_photos_container);
        photosContainer = findViewById(R.id.photos_container);
        photosAddedText = findViewById(R.id.photos_added_text);
        backButton = findViewById(R.id.back_button);
        completeSetupButton = findViewById(R.id.complete_setup_button);

        SharedPreferences prefs =
                getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE);
        userId = prefs.getInt("user_id", 0);

        if (userId == 0) {
            toast("Session expired. Please login again.");
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        uploadPhotosContainer.setOnClickListener(v -> {
            if (selectedPhotoUris.size() >= 5) {
                toast("Maximum 5 photos allowed");
                return;
            }
            if (checkPermissions()) {
                showPhotoSourceDialog();
            } else {
                requestPermissions();
            }
        });

        backButton.setOnClickListener(v -> finish());
        completeSetupButton.setOnClickListener(v -> uploadPhotos());
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode != RESULT_OK) return;

        Uri imageUri = null;
        if (requestCode == REQUEST_CAMERA && data != null) {
            Bitmap photo = (Bitmap) data.getExtras().get("data");
            imageUri = getImageUri(photo);
        } else if (requestCode == REQUEST_GALLERY && data != null) {
            imageUri = data.getData();
        }

        if (imageUri != null) {
            selectedPhotoUris.add(imageUri);
            addPhotoToContainer(imageUri);
            updatePhotoCountText();
        }
    }

    /* ================= UPLOAD ================= */
    private void uploadPhotos() {

        if (selectedPhotoUris.isEmpty()) {
            toast("Add at least one photo");
            return;
        }

        ApiService api = ApiClient.getClient();

        RequestBody userIdBody =
                RequestBody.create(
                        MediaType.parse("text/plain"),
                        String.valueOf(userId)
                );

        ArrayList<MultipartBody.Part> parts = new ArrayList<>();

        try {
            for (Uri uri : selectedPhotoUris) {
                InputStream is = getContentResolver().openInputStream(uri);
                byte[] bytes = getBytes(is);
                if (is != null) is.close();

                RequestBody fileBody =
                        RequestBody.create(
                                MediaType.parse("image/*"),
                                bytes
                        );

                MultipartBody.Part part =
                        MultipartBody.Part.createFormData(
                                "images[]",
                                "photo_" + System.currentTimeMillis() + ".jpg",
                                fileBody
                        );

                parts.add(part);
            }
        } catch (Exception e) {
            Log.e("FarmPhotos", "Image processing failed", e);
            toast("Image processing failed. Please try again.");
            return;
        }

        api.uploadFarmPhotos(userIdBody, parts)
                .enqueue(new Callback<ApiResponse>() {
                    @Override
                    public void onResponse(
                            @NonNull Call<ApiResponse> call,
                            @NonNull Response<ApiResponse> response
                    ) {
                        if (response.isSuccessful()
                                && response.body() != null
                                && response.body().isSuccess()) {

                            // ✅ MARK FARM SETUP COMPLETE
                            getSharedPreferences("FarmFreshPrefs", MODE_PRIVATE)
                                .edit()
                                .putBoolean("isFarmerSetupComplete", true)
                                .apply();

                            toast("Photos uploaded successfully");
                            startActivity(new Intent(FarmPhotosActivity.this, FarmerDashboardActivity.class)
                                .setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK));
                            finish();
                            Log.i("FarmPhotos", "Photos uploaded successfully");

                        } else {
                            toast("Upload failed. Please try again.");
                            Log.e("FarmPhotos", "Upload failed. Response: " + response.message());
                        }
                    }

                    @Override
                    public void onFailure(@NonNull Call<ApiResponse> call, @NonNull Throwable t) {
                        toast("Network error. Please try again.");
                        Log.e("FarmPhotos", "Network error", t);
                    }
                });
    }

    /* ================= HELPERS ================= */
    private void addPhotoToContainer(Uri uri) {
        LayoutInflater inflater = LayoutInflater.from(this);
        View photoView = inflater.inflate(R.layout.item_farm_photo, photosContainer, false);
        ImageView imageView = photoView.findViewById(R.id.farm_photo);
        imageView.setImageURI(uri);
        photosContainer.addView(photoView);
    }

    private void updatePhotoCountText() {
        photosAddedText.setText(selectedPhotoUris.size() + "/5 Photos Added");
    }

    private Uri getImageUri(Bitmap bitmap) {
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, bytes);
        String path = MediaStore.Images.Media.insertImage(getContentResolver(), bitmap, "Title", null);
        return Uri.parse(path);
    }


    private byte[] getBytes(InputStream is) throws IOException {
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        byte[] data = new byte[4096];
        int n;
        while ((n = is.read(data)) != -1) {
            buffer.write(data, 0, n);
        }
        return buffer.toByteArray();
    }

    private boolean checkPermissions() {
        boolean cameraGranted =
                ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                        == PackageManager.PERMISSION_GRANTED;

        boolean galleryGranted;
        if (Build.VERSION.SDK_INT >= 33) {
            galleryGranted =
                    ContextCompat.checkSelfPermission(
                            this,
                            Manifest.permission.READ_MEDIA_IMAGES
                    ) == PackageManager.PERMISSION_GRANTED;
        } else {
            galleryGranted =
                    ContextCompat.checkSelfPermission(
                            this,
                            Manifest.permission.READ_EXTERNAL_STORAGE
                    ) == PackageManager.PERMISSION_GRANTED;
        }
        return cameraGranted && galleryGranted;
    }

    private void requestPermissions() {
        if (Build.VERSION.SDK_INT >= 33) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.CAMERA,
                            Manifest.permission.READ_MEDIA_IMAGES
                    },
                    PERMISSION_REQUEST_CODE
            );
        } else {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.CAMERA,
                            Manifest.permission.READ_EXTERNAL_STORAGE
                    },
                    PERMISSION_REQUEST_CODE
            );
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            if (checkPermissions()) {
                showPhotoSourceDialog();
            } else {
                toast("Permissions not granted.");
            }
        }
    }

    private void showPhotoSourceDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Upload Photo")
                .setItems(
                        new CharSequence[]{"Take Photo", "Choose from Gallery"},
                        (dialog, which) -> {
                            if (which == 0) {
                                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                                if (intent.resolveActivity(getPackageManager()) != null) {
                                    startActivityForResult(intent, REQUEST_CAMERA);
                                } else {
                                    toast("No camera app found.");
                                }
                            } else {
                                Intent intent = new Intent(
                                        Intent.ACTION_PICK,
                                        MediaStore.Images.Media.EXTERNAL_CONTENT_URI
                                );
                                startActivityForResult(intent, REQUEST_GALLERY);
                            }
                        }
                )
                .show();
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
