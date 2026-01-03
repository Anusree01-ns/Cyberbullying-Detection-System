package com.example.myapp;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class otherpost extends AppCompatActivity implements JsonResponse {

    ListView l1;
    String [] post,path,img,fname,date,val,post_id;
    public static String p_id;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_viewpost);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        l1=findViewById(R.id.view_post);

        l1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

                p_id = post_id[position];

                AlertDialog.Builder builder = new AlertDialog.Builder(otherpost.this);

                builder.setTitle("Choose options");

                String[] options = {"comment"};

                builder.setItems(options, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        if (which == 0) {
                            Toast.makeText(otherpost.this, "comment section selected", Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(getApplicationContext(), UserAddComment.class));
                        }
                    }
                });

                builder.create().show();
            }
        });

        JsonReq jr = new JsonReq();
        jr.json_response = otherpost.this;
        String q = "/view_other_post?id="+Login.login_id;
        jr.execute(q);
    }

    @Override
    public void response(JSONObject jo) throws JSONException {
        {
            try{
                String status=jo.getString("status");
                Log.d("pearl",status);
                if(status.equalsIgnoreCase("success")){
                    JSONArray ja1=(JSONArray) jo.getJSONArray("data");


                    int length=ja1.length();


                    post=new String[length];
                    img=new String[length];
                    date=new String[length];
                    post_id=new String[length];
                    path = new String[length];
                    val=new String[length];
                    fname=new String[length];

                    for(int i=0;i<length;i++)
                    {
                        post_id[i]=ja1.getJSONObject(i).getString("post_id");
                        post[i]=ja1.getJSONObject(i).getString("post");
                        path[i]=ja1.getJSONObject(i).getString("path");
                        img[i]=ja1.getJSONObject(i).getString("img");
                        fname[i]=ja1.getJSONObject(i).getString("fname");
                        date[i]=ja1.getJSONObject(i).getString("date");
//                        val[i]="post:"+post[i]+"path:"+img[i]+"\npost Send Date:"+date[i];
                    }

//                    ArrayAdapter<String> ar=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,val);
//                    l1.setAdapter(ar);

                    CustomOtherPost c1 = new CustomOtherPost(otherpost.this,post,path,post_id,date,img,fname);
                    l1.setAdapter(c1);
                }

            }catch (Exception e){
                Toast.makeText(this, "error", Toast.LENGTH_SHORT).show();
                Toast.makeText(getApplicationContext(),e.toString(),Toast.LENGTH_LONG).show();
            }

        }

    }
    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
    }
}