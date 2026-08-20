package com.example.myapplication16;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;

public class ReadingFragment extends Fragment {

    RecyclerView recyclerView1, recyclerView2, recyclerView3;
    MainMainAdapter adapter1, adapter2, adapter3;

    LinearLayout join;

    public ReadingFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_reading, container, false);

        recyclerView1 = view.findViewById(R.id.rv_courses_1);
        recyclerView2 = view.findViewById(R.id.rv_courses_2);
        recyclerView3 = view.findViewById(R.id.rv_3);

        join = view.findViewById(R.id.ai_btn);

        recyclerView1.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        recyclerView3.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));


        join.setOnClickListener(v ->
                Toast.makeText(requireContext(), "AI Study Guide will be available soon!", Toast.LENGTH_SHORT).show()
        );


        return view;
    }

    @Override
    public void onStart() {
        super.onStart();

        //rv1
        Query query1 = FirebaseDatabase.getInstance()
                .getReference("bdNews");

        FirebaseRecyclerOptions<MainMainModel> options1 =
                new  FirebaseRecyclerOptions.Builder<MainMainModel>()
                        .setQuery(query1, MainMainModel.class)
                        .build();

        adapter1 = new MainMainAdapter(options1);
        recyclerView1.setAdapter(adapter1);
        adapter1.startListening();

        //rv2
        Query query2 = FirebaseDatabase.getInstance()
                .getReference("international");

        FirebaseRecyclerOptions<MainMainModel> options2 =
                new  FirebaseRecyclerOptions.Builder<MainMainModel>()
                        .setQuery(query2, MainMainModel.class)
                        .build();

        adapter2 = new MainMainAdapter(options2);
        recyclerView2.setAdapter(adapter2);
        adapter2.startListening();

        //rv3
        Query query3 = FirebaseDatabase.getInstance()
                .getReference("books");

        FirebaseRecyclerOptions<MainMainModel> options3 =
                new  FirebaseRecyclerOptions.Builder<MainMainModel>()
                        .setQuery(query3, MainMainModel.class)
                        .build();

        adapter3 = new MainMainAdapter(options3);
        recyclerView3.setAdapter(adapter3);
        adapter3.startListening();
    }

    @Override
    public void onStop() {
        super.onStop();

        if(adapter1 != null){
            adapter1.stopListening();
        }

        if(adapter2 != null){
            adapter2.stopListening();
        }
        if(adapter3 != null){
            adapter3.stopListening();
        }
    }
}
