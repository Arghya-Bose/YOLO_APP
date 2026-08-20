package com.example.myapplication16;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ProfileFragment extends Fragment {

    private FirebaseAuth mAuth;

    public ProfileFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        TextView nameTextView = view.findViewById(R.id.profile_name_text_1);
        TextView emailTextView = view.findViewById(R.id.profile_email_text_1);

        // Initialize Firebase Auth
        mAuth = FirebaseAuth.getInstance();
        FirebaseUser user = mAuth.getCurrentUser();

        if (user != null) {
            // Email from Firebase
            emailTextView.setText(user.getEmail());

            // DisplayName (if you set it during registration or update profile)
            if (user.getDisplayName() != null) {
                nameTextView.setText(user.getDisplayName());
            } else {
                nameTextView.setText("No Name Set");
            }
        } else {
            nameTextView.setText("Guest");
            emailTextView.setText("Not Logged In");
        }

        int[] textViewIds = {
                R.id.view_1,
                R.id.view_2,
                R.id.view_3,
                R.id.view_4,
                R.id.view_5,
                R.id.view_6
        };

        // Set same onClick listener for all
        for (int id : textViewIds) {
            TextView tv = view.findViewById(id);
            tv.setOnClickListener(v ->
                    Toast.makeText(requireContext(), "Available Soon", Toast.LENGTH_SHORT).show()
            );
        }

        return view;
    }
}
