package com.example.myapplication16;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;

public class ImageAdapter extends FirebaseRecyclerAdapter<ImageModel, ImageAdapter.ImageViewHolder> {

    public ImageAdapter(@NonNull FirebaseRecyclerOptions<ImageModel> option3) {
        super(option3);
    }

    @Override
    protected void onBindViewHolder(@NonNull ImageViewHolder holder, int position, @NonNull ImageModel model) {
        String url = (model != null) ? model.getImageUrl() : null;

        Glide.with(holder.imageView.getContext())
                .load(url)
                .placeholder(R.drawable.main_img)
                .error(R.drawable.main_img)
                .fallback(R.drawable.main_img)
                .into(holder.imageView);
    }

    @NonNull
    @Override
    public ImageViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.auto_scorling_image, parent, false);
        return new ImageViewHolder(view);
    }

    public static class ImageViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;

        public ImageViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.autoscrolimagetop);
        }
    }
}

