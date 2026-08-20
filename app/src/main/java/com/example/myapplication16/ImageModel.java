package com.example.myapplication16;

public class ImageModel {
    private String imageUrl;

    public ImageModel() {} // Firebase needs empty constructor

    public ImageModel(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}

