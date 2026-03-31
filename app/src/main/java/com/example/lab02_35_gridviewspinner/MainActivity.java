package com.example.lab02_35_gridviewspinner;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.lab02_35_gridviewspinner.Enum.Thumbnail;
import com.example.lab02_35_gridviewspinner.Model.Dish;
import com.example.lab02_35_gridviewspinner.Model.DishAdapter;
import com.example.lab02_35_gridviewspinner.Model.ThumbnailAdapter;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {
    // Bài 3.5
    private GridView gv_dishes;
    private Spinner spinner_thumbnail;
    private Button btn_add;
    private EditText et_fill_in_name;
    private CheckBox cb_promotion;
    private ArrayList<Thumbnail> thumbnails;
    private ArrayList<Dish> dishes;
    private ThumbnailAdapter thumbnailAdapter;
    private DishAdapter dishAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        gv_dishes = findViewById(R.id.gv_dishes);
        btn_add = findViewById(R.id.btn_add);
        et_fill_in_name = findViewById(R.id.et_fill_in_name);
        cb_promotion = findViewById(R.id.cb_promotion);
        spinner_thumbnail = findViewById(R.id.spinner_thumbnail);

        thumbnails = new ArrayList<>(Arrays.asList(Thumbnail.values()));
        dishes = new ArrayList<>();

        thumbnailAdapter = new ThumbnailAdapter(this, thumbnails);
        dishAdapter = new DishAdapter(this, 0, dishes);

        initiateListViewContainer();
        initiateFillInContainer();
    }

    private void initiateListViewContainer() {
        gv_dishes.setAdapter(dishAdapter);
    }

    private void initiateFillInContainer() {
        spinner_thumbnail.setAdapter(thumbnailAdapter);

        btn_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = et_fill_in_name.getText().toString();
                Thumbnail thumbnail = (Thumbnail) spinner_thumbnail.getSelectedItem();
                boolean isPromotion = cb_promotion.isChecked();

                dishes.add(new Dish(name, thumbnail.getImg(), isPromotion));

                cb_promotion.setChecked(false);
                et_fill_in_name.setText("");
                spinner_thumbnail.setSelection(0);

                Toast.makeText(getApplicationContext(), "Added successfully", Toast.LENGTH_LONG).show();
                dishAdapter.notifyDataSetChanged();
            }
        });
    }
}