package com.example.myapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.example.myapp.R;
import java.util.List;

public class NotificationAdapter extends ArrayAdapter<String> {
    private Context context;
    private List<String> notifications;

    public NotificationAdapter(Context context, List<String> notifications) {
        super(context, 0, notifications);
        this.context = context;
        this.notifications = notifications;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View listItem = convertView;
        if (listItem == null) {
            listItem = LayoutInflater.from(context).inflate(R.layout.activity_notification_adapter, parent, false);
        }

        String currentNotification = notifications.get(position);
        String[] parts = currentNotification.split("\n");

        TextView titleTextView = listItem.findViewById(R.id.notification_title);
        TextView descriptionTextView = listItem.findViewById(R.id.notification_description);
        TextView dateTextView = listItem.findViewById(R.id.notification_date);

        titleTextView.setText(parts[0].replace("Title : ", ""));
        descriptionTextView.setText(parts[1].replace("Description : ", ""));
        dateTextView.setText(parts[2].replace("Date : ", ""));

        return listItem;
    }
}