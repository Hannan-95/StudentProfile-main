package com.example.studentprofile;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    private Button btnHome, btnProfile, btnAbout;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }

        Button btnHome = findViewById(R.id.btnHome);
        Button btnProfile = findViewById(R.id.btnProfile);
        Button btnAbout   = findViewById(R.id.btnAbout);

        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadFragment(new HomeFragment());
            }
        });

        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadFragment(new ProfileFragment());
            }
        });

        btnAbout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadFragment(new AboutFragment());
            }
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmantContainer, fragment)
                .addToBackStack(null)
                .commit();
    }

    private void highlightButton(Button active) {
        btnHome.setBackgroundColor(getResources().getColor(R.color.nav_bg));
        btnProfile.setBackgroundColor(getResources().getColor(R.color.nav_bg));
        btnAbout.setBackgroundColor(getResources().getColor(R.color.nav_bg));

        // Highlight the active button
        active.setBackgroundColor(getResources().getColor(R.color.primary));
        active.setTextColor(getResources().getColor(R.color.white));

        btnHome.setOnClickListener(v -> {
            loadFragment(new HomeFragment());
            highlightButton(btnHome);
        });
    }




}
