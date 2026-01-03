package com.example.myapp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.Calendar;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class AddPost extends AppCompatActivity implements JsonResponse {
    EditText e1;
    Button b1;
    ImageView imgbtn;

    private String path = "";
    private Uri mImageCaptureUri;
    private byte[] byteArray;
    String post;
    private File imageFile;
    TextView t1;

    final int CAMERA_PIC_REQUEST = 0, GALLERY_CODE = 201;

    @SuppressLint({"MissingInflatedId", "WrongViewCast"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_manage_post);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        b1 = findViewById(R.id.post_btn);

        e1=findViewById(R.id.post);
        imgbtn=findViewById(R.id.imageView);


//        e2.setOnClickListener(v -> {
//            final Calendar calendar = Calendar.getInstance();
//            int year = calendar.get(Calendar.YEAR);
//            int month = calendar.get(Calendar.MONTH);
//            int day = calendar.get(Calendar.DAY_OF_MONTH);
//
//            DatePickerDialog datePickerDialog = new DatePickerDialog(v.getContext(),
//                    (view, selectedYear, selectedMonth, selectedDay) ->
//                            e2.setText(selectedDay + "/" + (selectedMonth + 1) + "/" + selectedYear),
//                    year, month, day);
//            datePickerDialog.show();
//        });

        t1 = findViewById(R.id.user_view_post);

        t1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), viewpost.class));
            }
        });

        imgbtn.setOnClickListener(v -> selectImageOption());

        b1.setOnClickListener(v -> {
            post = e1.getText().toString();
//            date = e2.getText().toString();
//            description = e3.getText().toString();

            if (post.isEmpty() || imageFile == null) {
                Toast.makeText(this, "Please fill all fields and select an image.", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Uploading...", Toast.LENGTH_SHORT).show();
                sendAttach();
            }
        });

        if (Build.VERSION.SDK_INT > 9) {
            StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
            StrictMode.setThreadPolicy(policy);
        }
    }

    private void selectImageOption() {
        final CharSequence[] items = {"Capture Photo", "Choose from Gallery", "Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(AddPost.this);
        builder.setTitle("Take Photo!");
        builder.setItems(items, (dialog, item) -> {
            if (items[item].equals("Capture Photo")) {
                Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                startActivityForResult(intent, CAMERA_PIC_REQUEST);
            } else if (items[item].equals("Choose from Gallery")) {
                Intent i = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                startActivityForResult(i, GALLERY_CODE);
            } else if (items[item].equals("Cancel")) {
                dialog.dismiss();
            }
        });
        builder.show();
    }

    private void sendAttach() {
        try {
            String url = "http://" + IpSetting.text + "/add_post";

            // Create multipart request body
            MultipartBody.Builder builder = new MultipartBody.Builder()
                    .setType(MultipartBody.FORM)
                    .addFormDataPart("user_id",Login.user_id) // Replace with actual user_id
                    .addFormDataPart("post", post)
//                    .addFormDataPart("date", date)
//                    .addFormDataPart("description", description)
//                    .addFormDataPart("event_team_id", CustomViewEventTeams.team_id)
//                    .addFormDataPart("cat_id", CustomViewCategory.category_id_label)
                    .addFormDataPart("image", "image.jpg",
                            RequestBody.create(MediaType.parse("image/jpeg"), imageFile));

            RequestBody requestBody = builder.build();

            Request request = new Request.Builder()
                    .url(url)
                    .post(requestBody)
                    .build();

            new Thread(() -> {
                try {
                    OkHttpClient client = new OkHttpClient();
                    Response response = client.newCall(request).execute();

                    if (response.isSuccessful()) {
                        String responseData = response.body().string();
                        JSONObject jsonResponse = new JSONObject(responseData);

                        runOnUiThread(() -> {
                            Toast.makeText(getApplicationContext(),
                                    "Post uploaded successfully!",
                                    Toast.LENGTH_SHORT).show();
                            finish();
                        });
                    } else {
                        runOnUiThread(() -> {
                            Toast.makeText(getApplicationContext(),
                                    "Upload failed: " + response.code(),
                                    Toast.LENGTH_SHORT).show();
                        });
                    }
                } catch (Exception e) {
                    runOnUiThread(() -> {
                        Toast.makeText(getApplicationContext(),
                                "Exception during upload: " + e.getMessage(),
                                Toast.LENGTH_SHORT).show();
                    });
                }
            }).start();

        } catch (Exception e) {
            Toast.makeText(getApplicationContext(),
                    "Error preparing upload: " + e.getMessage(),
                    Toast.LENGTH_SHORT).show();
        }
    }

    private File createImageFile(byte[] imageData) {
        try {
            File file = new File(getCacheDir(), "temp_image.jpg");
            FileOutputStream fos = new FileOutputStream(file);
            fos.write(imageData);
            fos.close();
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == GALLERY_CODE && resultCode == RESULT_OK && data != null) {
            mImageCaptureUri = data.getData();
            try {
                path = FileUtils.getPath(this, mImageCaptureUri);
                Bitmap bitmap = null;

                if (path != null) {
                    File file = new File(path);
                    bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
                } else {
                    InputStream inputStream = getContentResolver().openInputStream(mImageCaptureUri);
                    bitmap = BitmapFactory.decodeStream(inputStream);
                    inputStream.close();
                }

                if (bitmap != null) {
                    // Scale down bitmap if it's too large
                    int maxSize = 1024;
                    int outWidth;
                    int outHeight;
                    int inWidth = bitmap.getWidth();
                    int inHeight = bitmap.getHeight();

                    if (inWidth > inHeight) {
                        outWidth = maxSize;
                        outHeight = (inHeight * maxSize) / inWidth;
                    } else {
                        outHeight = maxSize;
                        outWidth = (inWidth * maxSize) / inHeight;
                    }

                    Bitmap resizedBitmap = Bitmap.createScaledBitmap(bitmap, outWidth, outHeight, true);

                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    resizedBitmap.compress(Bitmap.CompressFormat.JPEG, 70, baos);
                    byteArray = baos.toByteArray();

                    imgbtn.setImageBitmap(resizedBitmap);
                    imageFile = createImageFile(byteArray);
                }
            } catch (Exception e) {
                Toast.makeText(getApplicationContext(),
                        "Error processing image: " + e.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        } else if (requestCode == CAMERA_PIC_REQUEST && resultCode == Activity.RESULT_OK) {
            try {
                Bitmap thumbnail = (Bitmap) data.getExtras().get("data");

                // Scale down bitmap if needed
                int maxSize = 1024;
                int outWidth;
                int outHeight;
                int inWidth = thumbnail.getWidth();
                int inHeight = thumbnail.getHeight();

                if (inWidth > inHeight) {
                    outWidth = maxSize;
                    outHeight = (inHeight * maxSize) / inWidth;
                } else {
                    outHeight = maxSize;
                    outWidth = (inWidth * maxSize) / inHeight;
                }

                Bitmap resizedBitmap = Bitmap.createScaledBitmap(thumbnail, outWidth, outHeight, true);

                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                resizedBitmap.compress(Bitmap.CompressFormat.JPEG, 70, baos);
                byteArray = baos.toByteArray();

                imgbtn.setImageBitmap(resizedBitmap);
                imageFile = createImageFile(byteArray);
            } catch (Exception e) {
                Toast.makeText(getApplicationContext(),
                        "Error processing camera image: " + e.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        }
    }

    @Override
    public void response(JSONObject jo) {
        try {
            String status = jo.getString("status");
            if (status.equalsIgnoreCase("success")) {
                Toast.makeText(getApplicationContext(), "Post uploaded successfully!", Toast.LENGTH_LONG).show();
                finish();
            } else {
                Toast.makeText(getApplicationContext(), "Upload failed!", Toast.LENGTH_LONG).show();
            }
        } catch (Exception e) {
            Toast.makeText(getApplicationContext(),
                    "Response Exception: " + e.getMessage(),
                    Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
        // Implementation for AdapterView.OnItemClickListener
    }
}