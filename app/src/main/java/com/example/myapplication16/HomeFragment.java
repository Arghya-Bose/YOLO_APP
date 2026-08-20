package com.example.myapplication16;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mynotes.Login;
import com.example.mynotes.MainActivity;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class HomeFragment extends Fragment {

    RecyclerView recyclerView1, recyclerView2, recyclerView3, recyclerViewAuto;
    MainMainAdapter adapter1, adapter2, adapter3;
    ImageAdapter adapterAuto;
    ImageView menuBtn, profileIcon;
    TextView homeNameText, stdCountText;

    ShimmerFrameLayout shimmer1, shimmer2, shimmer3, shimmerAuto;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // UI refs
        menuBtn = view.findViewById(R.id.menu_btn);
        profileIcon = view.findViewById(R.id.home_profile_icon);
        homeNameText = view.findViewById(R.id.home_Name_text);
        stdCountText = view.findViewById(R.id.stdcount_1);

        recyclerView1 = view.findViewById(R.id.rv_courses_1);
        recyclerView2 = view.findViewById(R.id.rv_courses_2);
        recyclerView3 = view.findViewById(R.id.rv_courses_3);
        recyclerViewAuto = view.findViewById(R.id.one_byOneItem);

        shimmer1 = view.findViewById(R.id.shimmer_courses_1);
        shimmer2 = view.findViewById(R.id.shimmer_courses_2);
        shimmer3 = view.findViewById(R.id.shimmer_courses_4);
        shimmerAuto = view.findViewById(R.id.shimmer_auto_scroll);

        recyclerView1.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        recyclerView3.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        recyclerViewAuto.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));

        setupUserInfo();
        setupClickListeners();
        fetchUserCount();

        return view;
    }

    @Override
    public void onStart() {
        super.onStart();

        // RecommendedForYou
        Query query1 = FirebaseDatabase.getInstance().getReference("RecommendedForYou");
        FirebaseRecyclerOptions<MainMainModel> options1 =
                new FirebaseRecyclerOptions.Builder<MainMainModel>()
                        .setQuery(query1, MainMainModel.class)
                        .build();
        adapter1 = new MainMainAdapter(options1);
        recyclerView1.setAdapter(adapter1);
        setupShimmer(recyclerView1, shimmer1, adapter1);
        adapter1.startListening();

        // IT & Engineering
        Query query2 = FirebaseDatabase.getInstance().getReference("citem");
        FirebaseRecyclerOptions<MainMainModel> options2 =
                new FirebaseRecyclerOptions.Builder<MainMainModel>()
                        .setQuery(query2, MainMainModel.class)
                        .build();
        adapter2 = new MainMainAdapter(options2);
        recyclerView2.setAdapter(adapter2);
        setupShimmer(recyclerView2, shimmer2, adapter2);
        adapter2.startListening();

        Query query3 = FirebaseDatabase.getInstance().getReference("LearnWithAi");
        FirebaseRecyclerOptions<MainMainModel> options3 =
                new FirebaseRecyclerOptions.Builder<MainMainModel>()
                        .setQuery(query3, MainMainModel.class)
                        .build();
        adapter3 = new MainMainAdapter(options3);
        recyclerView3.setAdapter(adapter3);
        setupShimmer(recyclerView3, shimmer3, adapter3);
        adapter3.startListening();

        // Auto scroll banners
        Query queryAuto = FirebaseDatabase.getInstance().getReference("autoImg");
        FirebaseRecyclerOptions<ImageModel> optionsAuto =
                new FirebaseRecyclerOptions.Builder<ImageModel>()
                        .setQuery(queryAuto, ImageModel.class)
                        .build();
        adapterAuto = new ImageAdapter(optionsAuto);
        recyclerViewAuto.setAdapter(adapterAuto);
        setupShimmer(recyclerViewAuto, shimmerAuto, adapterAuto);
        adapterAuto.startListening();
    }

    @Override
    public void onStop() {
        super.onStop();
        if (adapter1 != null) adapter1.stopListening();
        if (adapter2 != null) adapter2.stopListening();
        if (adapter3 != null) adapter3.stopListening();
        if (adapterAuto != null) adapterAuto.stopListening();
    }

    private void setupUserInfo() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            String name = user.getDisplayName();
            if (name == null || name.isEmpty()) {
                homeNameText.setText("Welcome");
            } else {
                String welcomeText = "<font color='#333333'><i>Dream Do Grow</i></font><br>" +
                        "<font color='#6A1B9A'><b><big>" + name + "</big></b></font>";
                homeNameText.setText(Html.fromHtml(welcomeText));
            }

            // also update Firestore user profile
            Map<String, Object> userMap = new HashMap<>();
            userMap.put("uid", user.getUid());
            userMap.put("name", name != null ? name : "New User");

            FirebaseFirestore.getInstance().collection("users")
                    .document(user.getUid())
                    .set(userMap)
                    .addOnSuccessListener(aVoid -> Log.d("Firestore", "User saved"))
                    .addOnFailureListener(e -> Log.w("Firestore", "Error saving user", e));
        } else {
            homeNameText.setText("Welcome");
        }
    }

    private void setupClickListeners() {
        menuBtn.setOnClickListener(v -> showMenu());

        View.OnClickListener goToProfile = v -> {
            if (getActivity() instanceof MainActivity) {
                MainActivity activity = (MainActivity) getActivity();
                activity.replaceFragment(new ProfileFragment());
                activity.binding.btmNv.setSelectedItemId(R.id.goToProfile);
            }
        };

        profileIcon.setOnClickListener(goToProfile);
        homeNameText.setOnClickListener(goToProfile);
    }

    private void fetchUserCount() {
        FirebaseFirestore.getInstance().collection("users")
                .get()
                .addOnSuccessListener(query -> {
                    if (stdCountText != null) {
                        stdCountText.setText(String.valueOf(query.size()));
                    }
                })
                .addOnFailureListener(e -> Log.e("UserCount", "Error: ", e));
    }

    private void setupShimmer(RecyclerView rv, ShimmerFrameLayout shimmer, RecyclerView.Adapter adapter) {
        shimmer.startShimmer();
        rv.setVisibility(View.GONE);

        adapter.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() {
            @Override
            public void onItemRangeInserted(int positionStart, int itemCount) {
                shimmer.stopShimmer();
                shimmer.setVisibility(View.GONE);
                rv.setVisibility(View.VISIBLE);
                adapter.unregisterAdapterDataObserver(this);
            }
        });
    }

    private void showMenu() {
        PopupMenu popupMenu = new PopupMenu(getActivity(), menuBtn);
        popupMenu.getMenu().add("Logout");
        popupMenu.show();
        popupMenu.setOnMenuItemClickListener(menuItem -> {
            if ("Logout".equals(menuItem.getTitle())) {
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(getActivity(), Login.class));
                if (getActivity() != null) getActivity().finish();
                return true;
            }
            return false;
        });
    }
}
