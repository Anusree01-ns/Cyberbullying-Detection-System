package com.example.myapp;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.Arrays;

public class notifications extends AppCompatActivity implements JsonResponse {

    ListView l1;


    String [] title,description,date,val,time;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_notifications);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        l1=findViewById(R.id.notification);

        JsonReq jr = new JsonReq();
        jr.json_response = notifications.this;
        String q = "/user_notification";
        jr.execute(q);




    }

    @Override
    public void response(JSONObject jo) throws JSONException {
        try {
            String status = jo.getString("status");
//            Toast.makeText(this, "////", Toast.LENGTH_SHORT).show();

            if (status.equalsIgnoreCase("success")) {
                JSONArray ja=jo.getJSONArray("view");


                title=new String[ja.length()];
                description=new String[ja.length()];
                date=new String[ja.length()];
                time=new String[ja.length()];

                val=new String[ja.length()];



                for(int i=0;i<ja.length();i++){
                    title[i]=ja.getJSONObject(i).getString("title");
                    description[i]=ja.getJSONObject(i).getString("description");
                    date[i]=ja.getJSONObject(i).getString("date");
                    time[i]=ja.getJSONObject(i).getString("time");


                    val[i]="Title : "+title[i]+"\nDescription : "+description[i]+"\nDate : "+date[i];
                }

//                ArrayAdapter<String> ar=new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,val);
//                l1.setAdapter(ar);
//
                NotificationAdapter adapter = new NotificationAdapter(this, Arrays.asList(val));
                l1.setAdapter(adapter);

                Toast.makeText(this, " send", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Not send", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
    }
}