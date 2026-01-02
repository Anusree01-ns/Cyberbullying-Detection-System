package com.example.myapp;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.squareup.picasso.Picasso;

public class CustomOtherPost extends ArrayAdapter<String> {

    private Activity context;
    SharedPreferences sh;
    private String[] post, path, img, fname, post_id, date;

    // Constructor to receive data
    public CustomOtherPost(Activity context, String[] post, String[] path, String[] post_id, String[] date,String[] img,String[] fname) {
        super(context, R.layout.activity_custom_other_post, post); // Assuming activity_custom_other_post is the layout for the post
        this.context = context;
        this.post = post;
        this.img = img;
        this.path=path;
        this.post_id = post_id;
        this.date = date;
        this.fname = fname;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Inflate the custom layout for each list item
        LayoutInflater inflater = context.getLayoutInflater();
        View gridViewItem = inflater.inflate(R.layout.activity_custom_other_post, parent, false);

        // Bind the layout elements
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) ImageView postView = gridViewItem.findViewById(R.id.imageViewOther);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView postTextView = gridViewItem.findViewById(R.id.postothers);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView dateTextView = gridViewItem.findViewById(R.id.dateothers);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) ImageView userImg = gridViewItem.findViewById(R.id.userImg);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) TextView userName = gridViewItem.findViewById(R.id.user_name);

        // Set the values for the post
        postTextView.setText(post[position]); // Using path as description or post text
        dateTextView.setText("Date: " + date[position]);
        userName.setText("User:"+fname[position]);

        // Get the image path (we're assuming 'post' holds the image file name here)
        sh = PreferenceManager.getDefaultSharedPreferences(getContext());
        String imagePath = "http://" + sh.getString("ip", "") + "/" + path[position];
        imagePath = imagePath.replace("~", ""); // Clean up the image path

        // Load the image using Picasso
        Picasso.with(context)
                .load(imagePath)
                .placeholder(R.drawable.ic_launcher_background) // Placeholder image
                .error(R.drawable.ic_launcher_background) // Error image
                .into(postView);

        sh = PreferenceManager.getDefaultSharedPreferences(getContext());
        String imagePath1 = "http://" + sh.getString("ip", "") + "/" + img[position];
        imagePath1 = imagePath1.replace("~", ""); // Clean up the image path

        // Load the image using Picasso
        Picasso.with(context)
                .load(imagePath1)
                .placeholder(R.drawable.ic_launcher_background) // Placeholder image
                .error(R.drawable.ic_launcher_background) // Error image
                .into(userImg);

        return gridViewItem;
    }
}
