package com.example.lab02_35_gridviewspinner.Enum;

import com.example.lab02_35_gridviewspinner.R;

public enum Thumbnail {
    THUMBNAIL_BANHMI("Banh mi", R.drawable.thumbnail_banhmi),
    THUMBNAIL_FRUIT_SANDWICH("Fruit Sandwich", R.drawable.thumbnail_fruit_sandwich),
    THUMBNAIL_PANCAKE("Pancake", R.drawable.thumbnail_pancake),
    THUMBNAIL_PIZZA("Pizza", R.drawable.thumbnail_pizza),
    THUMBNAIL_RASPBERRY_CAKE("Raspberry Cake", R.drawable.thumbnail_raspberry_cake),
    THUMBNAIL_RAVIOLI("Ravioli", R.drawable.thumbnail_ravioli),
    THUMBNAIL_SALAD("Salad", R.drawable.thumbnail_salad),
    THUMBNAIL_SALAD_JUICE("Salad & Juice", R.drawable.thumbnail_salad_juice),
    THUMBNAIL_SALMON("Salmon", R.drawable.thumbnail_salmon),
    THUMBNAIL_SAUSAGE("Sausage", R.drawable.thumbnail_sausage);

    private final String name;
    private final int img;

    Thumbnail(String name, int img) {
        this.name = name;
        this.img = img;
    }

    @Override
    public String toString() {
        return name;
    }

    public String getName() { return name; }
    public int getImg() {
        return img;
    }
}
