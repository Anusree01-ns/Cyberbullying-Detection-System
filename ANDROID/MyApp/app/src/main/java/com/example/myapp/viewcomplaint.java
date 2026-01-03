package com.example.myapp;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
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

public class viewcomplaint extends AppCompatActivity implements JsonResponse {

    ListView l1;
    String [] complaint,reply,date,val;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_viewcomplaint);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        l1=findViewById(R.id.viewcomplaint);

            JsonReq jr = new JsonReq();
            jr.json_response = viewcomplaint.this;
            String q = "/user_view_compliant?id="+Login.login_id;
            jr.execute(q);
    }
    @Override
    public void response(JSONObject jo) throws JSONException {
        {
            try{
                String status=jo.getString("status");
                Log.d("pearl",status);
                if(status.equalsIgnoreCase("success"));{
                    JSONArray ja1=(JSONArray) jo.getJSONArray("data");

                    int length=ja1.length();


                    complaint=new String[length];
                    date=new String[length];
                    reply=new String[length];

                    val=new String[length];

                    for(int i=0;i<length;i++)
                    {

                        complaint[i]=ja1.getJSONObject(i).getString("complaint");
                        date[i]=ja1.getJSONObject(i).getString("date");
                        reply[i]=ja1.getJSONObject(i).getString("reply");

                        val[i]="Complaint:"+complaint[i]+"\nComplaint Send Date:"+date[i]+"\nReply:"+reply[i];
                    }
//                    ArrayAdapter<String> ar=new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1,val);
//                    l1.setAdapter(ar);
                    CustomComplaintAdapter adapter = new CustomComplaintAdapter(this, complaint, date, reply);
                    l1.setAdapter(adapter);
                }

            }catch (Exception e){
//                Toast.makeText(this, "error", Toast.LENGTH_SHORT).show();
//                Toast.makeText(getApplicationContext(),e.toString(),Toast.LENGTH_LONG).show();
            }

        }

    }


@Override
public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
}
}