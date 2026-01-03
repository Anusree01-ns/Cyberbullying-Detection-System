package com.example.myapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

public class CustomComplaintAdapter extends BaseAdapter {
    private Context context;
    private String[] complaints;
    private String[] dates;
    private String[] replies;
    private LayoutInflater inflater;

    public CustomComplaintAdapter(Context context, String[] complaints, String[] dates, String[] replies) {
        this.context = context;
        this.complaints = complaints;
        this.dates = dates;
        this.replies = replies;
        this.inflater = LayoutInflater.from(context);
    }

    @Override
    public int getCount() {
        return complaints.length;
    }

    @Override
    public Object getItem(int position) {
        return complaints[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = inflater.inflate(R.layout.activity_custom_complaint_adapter, parent, false);
            holder = new ViewHolder();
            holder.complaintText = convertView.findViewById(R.id.complaint_text);
            holder.dateText = convertView.findViewById(R.id.date_text);
            holder.replyText = convertView.findViewById(R.id.reply_text);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        // Set complaint details
        holder.complaintText.setText(complaints[position]);
        holder.dateText.setText("Date: " + dates[position]);
        holder.replyText.setText("Reply: " + replies[position]);

        return convertView;
    }

    static class ViewHolder {
        TextView complaintText;
        TextView dateText;
        TextView replyText;
    }
}