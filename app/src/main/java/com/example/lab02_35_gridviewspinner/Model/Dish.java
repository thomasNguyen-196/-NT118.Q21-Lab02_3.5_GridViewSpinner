package com.example.lab02_35_gridviewspinner.Model;

public class Dish {
    private String name;
    private int img;
    private boolean isPromotion;

    public Dish() {
        this.name = "";
        this.img = 0;
        this.isPromotion = false;
    }

    public Dish(String name, int img, boolean isPromotion) {
        this.name = name;
        this.img = img;
        this.isPromotion = isPromotion;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getImg() {
        return img;
    }

    public void setImg(int img) {
        this.img = img;
    }

    public boolean isPromotion() {
        return isPromotion;
    }

    public void setPromotion(boolean isPromotion) {
        this.isPromotion = isPromotion;
    }
}
