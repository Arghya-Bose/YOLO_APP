package com.example.myapplication16;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import com.example.mynotes.WebViewActivity;

public class JobFragment extends Fragment {

    private ImageView img1, img2, img3;
    LinearLayout intern;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_job, container, false);

        DatabaseReference ref = FirebaseDatabase.getInstance().getReference("examImg");

        img1 = view.findViewById(R.id.examImage_1);
        img2 = view.findViewById(R.id.examImage_2);
        img3 = view.findViewById(R.id.examImage_3);

        intern = view.findViewById(R.id.intern_btn);

        ref.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                // If fragment is not attached, stop execution
                if (!isAdded()) return;

                if (snapshot.exists()) {
                    loadImageAndSetClick(snapshot.child("img1"), img1);
                    loadImageAndSetClick(snapshot.child("img2"), img2);
                    loadImageAndSetClick(snapshot.child("img3"), img3);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) { }
        });

        intern.setOnClickListener(v ->
                Toast.makeText(requireContext(), "Keep checking back – internships launching soon!", Toast.LENGTH_SHORT).show()
        );

        return view;
    }

    private void loadImageAndSetClick(DataSnapshot snap, ImageView imageView) {
        // If fragment is not attached, skip
        if (!isAdded()) return;

        String imageUrl = snap.child("imageUrl").getValue(String.class);
        String linkUrl = snap.child("linkUrl").getValue(String.class);

        if (imageUrl != null && getContext() != null) {
            Glide.with(getContext()).load(imageUrl).into(imageView);
        }

        if (linkUrl != null) {
            imageView.setOnClickListener(v -> {
                if (isAdded()) { // Ensure still attached before starting activity
                    Intent intent = new Intent(requireContext(), WebViewActivity.class);
                    intent.putExtra(WebViewActivity.EXTRA_URL, linkUrl);
                    startActivity(intent);
                }
            });
        }
    }
}
