package com.example.lab02_35_gridviewspinner.Model;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.lab02_35_gridviewspinner.Enum.Thumbnail;
import com.example.lab02_35_gridviewspinner.R;

import java.util.List;

public class ThumbnailAdapter extends ArrayAdapter<Thumbnail> {
    private final Activity context;
    public ThumbnailAdapter(Activity context, List<Thumbnail> objs) {
        super(context, android.R.layout.simple_spinner_item, objs);
        this.context = context;
    }

    @NonNull
    @Override
    public View getDropDownView(final int position, View convertView, ViewGroup parent)
    {
        if (convertView == null) {
            convertView = LayoutInflater
                    .from(context)
                    .inflate(R.layout.item_thumbnail, parent,
                            false);
        }

        // Get item
        Thumbnail thumbnail = getItem(position);
        // Get view
        TextView tvName = convertView.findViewById(R.id.item_thumbnail_name);
        ImageView ivDish = convertView.findViewById(R.id.item_iv_thumbnail_img);

        // Set name
        if (thumbnail.getName() != null) {
            tvName.setText(thumbnail.getName());
        }
        else tvName.setText("");

        // Set image
        if (thumbnail.getImg() != 0) {
            ivDish.setImageResource(thumbnail.getImg());
        }
        else ivDish.setImageResource(R.drawable.thumbnail_banhmi); // Fallback

        return convertView;
    }
}
