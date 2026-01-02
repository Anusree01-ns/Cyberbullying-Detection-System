package com.example.myapp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class register extends AppCompatActivity  implements JsonResponse{

    EditText e1,e2,e3,e4,e5,e6,e7;
    RadioButton b1,b2,b3;
    Button b4;

    private String path = "";
    private Uri mImageCaptureUri;
    private byte[] byteArray;


    ImageView imgbtn;

    public static String login_id;

    private File imageFile;

    final int CAMERA_PIC_REQUEST = 0, GALLERY_CODE = 201;

    String fname,lname,place,phone,email,username,password,gender,post;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        e1=findViewById(R.id.first_name);
        e2=findViewById(R.id.last_name);
        e3=findViewById(R.id.place);
        e4=findViewById(R.id.phone);
        e5=findViewById(R.id.email);
        e6=findViewById(R.id.username);
        e7=findViewById(R.id.password);

        b1=findViewById(R.id.male);
        b2=findViewById(R.id.female);
        b3=findViewById(R.id.others);

        b4=findViewById(R.id.register_btn);

        imgbtn=findViewById(R.id.user_img);




        b4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fname = e1.getText().toString();
                lname = e2.getText().toString();
                place = e3.getText().toString();
                phone = e4.getText().toString();
                email = e5.getText().toString();
                username = e6.getText().toString();
                password = e7.getText().toString();

                // Field validations
                if (fname.isEmpty() || fname.length() < 2 || !fname.matches("[a-zA-Z ]+")) {
                    e1.setError("Invalid first name. It should be at least 2 characters, contain only letters and spaces.");
                    e1.requestFocus();
                    return;
                }

                if (lname.isEmpty() || !lname.matches("[a-zA-Z]+") || lname.length() < 2) {
                    e2.setError("Invalid last name");
                    e2.requestFocus();
                    return;
                }

                if (place.isEmpty() || place.length() < 2 || !place.matches("[a-zA-Z\\s'-]+")) {
                    e3.setError("Invalid place. It should be at least 2 characters and contain only letters, spaces, hyphens, or apostrophes.");
                    e3.requestFocus();
                    return;
                }

                if (phone.isEmpty() || !phone.matches("^[0-9]{10}$")) {
                    e4.setError("Invalid phone number. It must be exactly 10 digits.");
                    e4.requestFocus();
                    return;
                }


                if (email.isEmpty() || !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
                    e5.setError("Invalid email address.");
                    e5.requestFocus();
                    return;
                }

                if (username.isEmpty() || username.length() < 4 || username.length() > 15 || !username.matches("^[a-zA-Z][a-zA-Z0-9_]{3,14}$")) {
                    e6.setError("Invalid username. It must start with a letter, be 4-15 characters long, and contain only letters, numbers, and underscores.");
                    e6.requestFocus();
                    return;
                }


                if (password.isEmpty() || password.length() < 8 || !password.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$")) {
                    e7.setError("Invalid password. It must be at least 8 characters long, include an uppercase letter, a lowercase letter, a number, and a special character.");
                    e7.requestFocus();
                    return;
                }


                // Gender validation
                if (!b1.isChecked() && !b2.isChecked() && !b3.isChecked()) {
                    Toast.makeText(getApplicationContext(), "Please select a gender", Toast.LENGTH_SHORT).show();
                    return; // stop further execution
                }

                // Set gender based on the selection
                if (b1.isChecked()) {
                    gender = "Male";
                } else if (b2.isChecked()) {
                    gender = "Female";
                } else if (b3.isChecked()) {
                    gender = "Others";
                }

                // Image validation
                if (imageFile == null) {
                    Toast.makeText(register.this, "Please select an image.", Toast.LENGTH_SHORT).show();
                    return;
                }

                // If all fields are valid, proceed with registration
                Toast.makeText(register.this, "Uploading...", Toast.LENGTH_SHORT).show();
                sendAttach();
            }
        });


        imgbtn.setOnClickListener(v -> selectImageOption());

    }

    private void selectImageOption() {
        final CharSequence[] items = {"Capture Photo", "Choose from Gallery", "Cancel"};

        AlertDialog.Builder builder = new AlertDialog.Builder(register.this);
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
            String url = "http://" + IpSetting.text + "/user_register";

            // Create multipart request body
            MultipartBody.Builder builder = new MultipartBody.Builder()
                    .setType(MultipartBody.FORM)
                    .addFormDataPart("first_name",fname) // Replace with actual user_id
                    .addFormDataPart("last_name", lname)
                    .addFormDataPart("place", place)
                    .addFormDataPart("phone", phone)
                    .addFormDataPart("email", email)
                    .addFormDataPart("username", username)
                    .addFormDataPart("pass", password)
                    .addFormDataPart("gender", gender)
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
                                    "User Registered successfully!",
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
    public void response(JSONObject jo) throws JSONException {
        try {
            String status = jo.getString("status");
            if (status.equalsIgnoreCase("success")) {
                Toast.makeText(getApplicationContext(), "User Registered successfully!", Toast.LENGTH_LONG).show();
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

    }
}