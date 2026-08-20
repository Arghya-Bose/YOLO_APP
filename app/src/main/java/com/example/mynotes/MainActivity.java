package com.example.mynotes;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import android.os.Bundle;
import com.example.myapplication16.CoursesFragment;
import com.example.myapplication16.HomeFragment;
import com.example.myapplication16.JobFragment;
import com.example.myapplication16.ProfileFragment;
import com.example.myapplication16.R;
import com.example.myapplication16.ReadingFragment;
import com.example.myapplication16.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    public ActivityMainBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        replaceFragment(new HomeFragment());


        binding.btmNv.setOnItemSelectedListener(item -> {
            switch (item.getItemId()) {
                case R.id.goToHome:
                    replaceFragment(new HomeFragment());
                    break;

                case R.id.goToProfile:
                    replaceFragment(new ProfileFragment());
                    break;

                case R.id.goToReading:
                    replaceFragment(new ReadingFragment());
                    break;

                case R.id.goToJob:
                    replaceFragment(new JobFragment());
                    break;

                case R.id.goToVideo:
                    replaceFragment(new CoursesFragment());
                    break;
            }

            return true;
        });


    }

    public void replaceFragment(Fragment fragment){
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.frameLayout, fragment);
        fragmentTransaction.commit();
    }
}