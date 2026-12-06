package com.example.myapplication16;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;

import com.facebook.shimmer.Shimmer;
import com.facebook.shimmer.ShimmerDrawable;
import com.example.mynotes.WebViewActivity;

public class MainMainAdapter extends FirebaseRecyclerAdapter<MainMainModel, MainMainAdapter.myViewHolder> {

    public MainMainAdapter(@NonNull FirebaseRecyclerOptions<MainMainModel> options) {
        super(options);
    }

    private ShimmerDrawable getAnimatedShadowDrawable() {
        Shimmer shimmer = new Shimmer.ColorHighlightBuilder()
                .setBaseColor(0xFFE2E4E9)
                .setHighlightColor(0xFFF5F6F9)
                .setDuration(1200)
                .setDirection(Shimmer.Direction.LEFT_TO_RIGHT)
                .setAutoStart(true)
                .build();

        ShimmerDrawable shimmerDrawable = new ShimmerDrawable();
        shimmerDrawable.setShimmer(shimmer);
        return shimmerDrawable;
    }

    @Override
    protected void onBindViewHolder(@NonNull myViewHolder holder, int position, @NonNull MainMainModel model) {
        holder.itemName.setText(model.getTextView());

        holder.progressBar.setVisibility(View.VISIBLE); // show before loading
        if (holder.tvErrorMsg != null) {
            holder.tvErrorMsg.setVisibility(View.GONE);
        }

        ShimmerDrawable animatedShadow = getAnimatedShadowDrawable();

        String imageUrl = model.getImage();
        if (imageUrl == null || imageUrl.trim().isEmpty()) {
            holder.progressBar.setVisibility(View.GONE);
            if (holder.tvErrorMsg != null) {
                holder.tvErrorMsg.setVisibility(View.VISIBLE);
            }
            holder.itemImage.setImageResource(R.drawable.autoscrolimage_shadow_bg);
        } else {
            Glide.with(holder.itemView.getContext())
                    .load(imageUrl)
                    .placeholder(animatedShadow)
                    .error(R.drawable.autoscrolimage_shadow_bg)
                    .fallback(R.drawable.autoscrolimage_shadow_bg)
                    .listener(new RequestListener<android.graphics.drawable.Drawable>() {
                        @Override
                        public boolean onLoadFailed(@androidx.annotation.Nullable GlideException e, Object model, Target<android.graphics.drawable.Drawable> target, boolean isFirstResource) {
                            holder.progressBar.setVisibility(View.GONE); // hide if failed
                            if (holder.tvErrorMsg != null) {
                                holder.tvErrorMsg.setVisibility(View.VISIBLE); // show error msg
                            }
                            return false;
                        }

                        @Override
                        public boolean onResourceReady(android.graphics.drawable.Drawable resource, Object model, Target<android.graphics.drawable.Drawable> target, DataSource dataSource, boolean isFirstResource) {
                            holder.progressBar.setVisibility(View.GONE); // hide when done
                            if (holder.tvErrorMsg != null) {
                                holder.tvErrorMsg.setVisibility(View.GONE);
                            }
                            return false;
                        }
                    })
                    .into(holder.itemImage);
        }

        // Open URL on item click inside WebViewActivity
        holder.itemView.setOnClickListener(v -> {
            String url = model.getAutoUrl();
            if (url != null && !url.isEmpty()) {
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "http://" + url;
                }
                Intent intent = new Intent(v.getContext(), WebViewActivity.class);
                intent.putExtra(WebViewActivity.EXTRA_URL, url);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                v.getContext().startActivity(intent);
            }
        });
    }

    @NonNull
    @Override
    public myViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recycler, parent, false);
        return new myViewHolder(view);
    }

    static class myViewHolder extends RecyclerView.ViewHolder {
        ImageView itemImage;
        TextView itemName;
        ProgressBar progressBar;
        TextView tvErrorMsg;

        public myViewHolder(@NonNull View itemView) {
            super(itemView);
            itemImage = itemView.findViewById(R.id.autoscrolimage);
            itemName = itemView.findViewById(R.id.itemName);
            progressBar = itemView.findViewById(R.id.progress_1);
            tvErrorMsg = itemView.findViewById(R.id.tvErrorMsg);
        }
    }
}
