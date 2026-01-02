package com.example.myapp;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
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

public class UserAddComment extends AppCompatActivity implements JsonResponse {
    EditText e1;
    LinearLayout ll;
    ListView l1;
    Button b1;
    String comment;

    String[] comments, value,user;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_user_add_comment);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        e1=findViewById(R.id.comment_edit_text);
        e1.requestFocus();
        b1=findViewById(R.id.comment_button);
        l1=findViewById(R.id.comment_list);

        JsonReq JR = new JsonReq();
        JR.json_response = (JsonResponse) UserAddComment.this;
        String q = "/comments?id="+ otherpost.p_id;
        q = q.replace(" ", "%20");
        JR.execute(q);

        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View arg0) {
                comment = e1.getText().toString();
                if(comment.equalsIgnoreCase(""))
                {
                    e1.setError("Empty Message ");
                    e1.setFocusable(true);
                }
                else {
                    JsonReq JR = new JsonReq();
                    JR.json_response = (JsonResponse) UserAddComment.this;
                    String q = "/comment?comment=" + comment + "&id=" + otherpost.p_id + "&userid=" + Login.user_id + "&loginid=" + Login.login_id;
                    q = q.replace(" ", "%20");
                    JR.execute(q);
                }
            }

        });



    }

    @Override
    public void response(JSONObject jo) throws JSONException {
        try {
            String method = jo.getString("method");
            String status = jo.getString("status");
            if (method.equalsIgnoreCase("view")) {


                if (status.equalsIgnoreCase("success")) {

                    JSONArray ja1 = (JSONArray) jo.getJSONArray("data");
                    comments = new String[ja1.length()];
                    user = new String[ja1.length()];


                    value = new String[ja1.length()];


                    for (int i = 0; i < ja1.length(); i++) {
                        comments[i] = ja1.getJSONObject(i).getString("comment");
                        user[i] = ja1.getJSONObject(i).getString("fname");

                        value[i] = user[i] + "\ncomment : " + comments[i];
                    }

                    ArrayAdapter<String> ar = new ArrayAdapter<String>(getApplicationContext(), android.R.layout.simple_list_item_1, value);
                    l1.setAdapter(ar);


//                    Customcommentlist ci = new Customcommentlist(Newcomment.this, user, comments);
//
//                    l1.setAdapter(ci);


//                Toast.makeText(getApplicationContext(), "commented Successfull", Toast.LENGTH_LONG).show();
//                startActivity(new Intent(getApplicationContext(), Newcomment.class));

                } else {
                    Toast.makeText(this, "No comments Yet!!", Toast.LENGTH_SHORT).show();
                }
            }
            if (method.equalsIgnoreCase("comment")) {
//                    String status = jo.getString("status");

                if (status.equalsIgnoreCase("success")) {

                    Toast.makeText(getApplicationContext(), "Comment Send Succesfull", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(getApplicationContext(),UserAddComment.class));

                }
                if(status.equalsIgnoreCase("bullying")){
                    Toast.makeText(getApplicationContext(), "make your comments good", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(getApplicationContext(),Warning.class));



                }
                if(status.equalsIgnoreCase("failed")){
                    Toast.makeText(getApplicationContext(), "ACCOUNT BLOCKED", Toast.LENGTH_LONG).show();
                    startActivity(new Intent(getApplicationContext(), Login.class));



                }
            }

        } catch (Exception e) {
            Toast.makeText(this,e.toString(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

    }
}