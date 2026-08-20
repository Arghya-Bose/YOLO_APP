package com.example.myapplication16;

public class MainMainModel {
    private String image;
    private String textView;
    private String autoUrl;

    public MainMainModel() {}

    public MainMainModel(String image, String textView, String autoUrl) {
        this.image = image;
        this.textView = textView;
        this.autoUrl = autoUrl;
    }

    public String getImage() {
        return image;
    }

    public String getTextView() {
        return textView;
    }

    public String getAutoUrl() {
        return autoUrl;
    }
}
