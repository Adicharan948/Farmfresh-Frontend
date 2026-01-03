package com.example.farmfresh.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.OpenableColumns;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class FileUtils {

    public static File getFile(Context context, Uri uri) {

        File file = new File(
                context.getCacheDir(),
                getFileName(context, uri)
        );

        try {
            InputStream inputStream =
                    context.getContentResolver().openInputStream(uri);

            FileOutputStream outputStream =
                    new FileOutputStream(file);

            byte[] buffer = new byte[1024];
            int length;

            while ((length = inputStream.read(buffer)) > 0) {
                outputStream.write(buffer, 0, length);
            }

            outputStream.close();
            inputStream.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return file;
    }

    private static String getFileName(Context context, Uri uri) {

        String result = "image_" + System.currentTimeMillis();

        Cursor cursor = context.getContentResolver()
                .query(uri, null, null, null, null);

        if (cursor != null) {
            int nameIndex =
                    cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
            if (cursor.moveToFirst()) {
                result = cursor.getString(nameIndex);
            }
            cursor.close();
        }

        return result;
    }
}
