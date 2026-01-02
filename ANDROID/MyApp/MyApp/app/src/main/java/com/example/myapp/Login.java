package com.example.myapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Login extends AppCompatActivity implements JsonResponse {

    TextView t1;
    EditText e1, e2;
    Button b1;
    public static String login_id,user_id,usertype;


    String uname, password;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        e1 = findViewById(R.id.username);
        e2 = findViewById(R.id.password);

        t1 = findViewById(R.id.signup);

        t1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(getApplicationContext(), register.class));
            }
        });

        b1 = findViewById(R.id.login_btn);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                uname=e1.getText().toString();
                password=e2.getText().toString();

                JsonReq jr = new JsonReq();
                jr.json_response = Login.this;
                String q = "/user_login?username="+uname+"&pass="+password;
                jr.execute(q);
            }
        });




    }

    @Override
    public void response(JSONObject jo) throws JSONException {
        try {
            String status = jo.getString("status");
            if (status.equalsIgnoreCase("success")) {
                JSONArray ja = jo.getJSONArray("view");

                login_id=ja.getJSONObject(0).getString("login_id");
                user_id=ja.getJSONObject(0).getString("user_id");
                usertype=ja.getJSONObject(0).getString("usertype");

                if (usertype.equalsIgnoreCase("user")) {
                    startActivity(new Intent(getApplicationContext(), Home.class));
                    Toast.makeText(this, "Login success", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "You are blocked", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(getApplicationContext(), Login.class));
                }

            } else {
                Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

    }
}