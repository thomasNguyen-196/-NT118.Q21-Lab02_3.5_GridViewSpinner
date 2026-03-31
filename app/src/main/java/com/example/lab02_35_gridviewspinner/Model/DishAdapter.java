package com.example.lab02_35_gridviewspinner.Model;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.lab02_35_gridviewspinner.Enum.Thumbnail;
import com.example.lab02_35_gridviewspinner.R;

import java.util.List;

public class DishAdapter extends ArrayAdapter<Dish> {
    private final Activity context;
    public DishAdapter(Activity context, int layoutID, List<Dish> objs) {
        super(context, layoutID, objs);
        this.context = context;
    }

    @NonNull
    @Override
    public View getView(final int position, View convertView, ViewGroup parent)
    {
        if (convertView == null) {
            convertView = LayoutInflater
                    .from(context)
                    .inflate(R.layout.item_dish,
                            parent,
                            false);
        }

        // Get item
        Dish item = getItem(position);
        // Get view
        ImageView iv_dish = convertView.findViewById(R.id.iv_dish);
        TextView tv_dish_name = convertView.findViewById(R.id.tv_dish_name);
        ImageView iv_star = convertView.findViewById(R.id.iv_star);

        // Set name
        if (item.getName() != null) {
            tv_dish_name.setText(item.getName());
        }
        else tv_dish_name.setText("");

        // Set image
        if (item.getImg() != 0) {
            iv_dish.setImageResource(item.getImg());
        }
        else iv_dish.setImageResource(R.drawable.thumbnail_banhmi); // Fallback

        // Set star
        if (item.isPromotion()) {
            iv_star.setVisibility(View.VISIBLE);
        }
        else iv_star.setVisibility(View.GONE);

        // Set padding
        if (position % 2 == 0) {
            convertView.setPadding(0, 0, 6, 6);
        }
        else convertView.setPadding(6, 0, 0, 6);

        return convertView;
    }
}
