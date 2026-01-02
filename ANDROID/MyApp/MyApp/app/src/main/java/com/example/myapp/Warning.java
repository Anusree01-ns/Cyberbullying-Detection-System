package com.example.myapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Warning extends AppCompatActivity implements JsonResponse{


    SharedPreferences sh;

    TextView t1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_warning);
        sh= PreferenceManager.getDefaultSharedPreferences(getApplicationContext());

        t1=(TextView) findViewById(R.id.warning);


        JsonReq JR = new JsonReq();
        JR.json_response = (JsonResponse) Warning.this;
        String q = "/warning?user_id=" + Login.user_id;
        q = q.replace(" ", "%20");
        JR.execute(q);
    }

    @Override
    public void response(JSONObject jo) throws JSONException {
        try {
            String status = jo.getString("status");
            Log.d("pearl", status);


//                Toast.makeText(getApplicationContext(), "Registration Succesfull", Toast.LENGTH_LONG).show();
//                startActivity(new Intent(getApplicationContext(),Home.class));
            if (status.equalsIgnoreCase("success")) {
                Toast.makeText(getApplicationContext(), "", Toast.LENGTH_LONG).show();

                    JSONArray ja1 = (JSONArray) jo.getJSONArray("data");


                        if (ja1.getJSONObject(0).getString("cc").equals("1")){
                            t1.setText(" first warning..! hey...user! make sure your comments good ");


                        }

                        else if (ja1.getJSONObject(0).getString("cc").equals("2")){
                            t1.setText(" second warning..! hey...user! make sure your comments good ");


                        }

                        if (ja1.getJSONObject(0).getString("cc").equals("3")){
                            JsonReq JR = new JsonReq();
                            JR.json_response = (JsonResponse) Warning.this;
                            String q = "/blockuser?login_id=" + sh.getString("login_id", "");
                            q = q.replace(" ", "%20");
                            JR.execute(q);

                        }

            } else {
                Toast.makeText(this, "Your account is blocked!!", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(getApplicationContext(),Login.class));
            }




        } catch (Exception e) {
            // TODO: handle exception

            Toast.makeText(getApplicationContext(), e.toString(), Toast.LENGTH_LONG).show();
        }

    }

    @Override
    public void onBackPressed() {
        startActivity(new Intent(getApplicationContext(), otherpost.class));
        super.onBackPressed();
    }

    @Override
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

    }
}