package com.consentwise.app.ui;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.consentwise.app.R;
import com.consentwise.app.viewmodel.PrivacyViewModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private PrivacyViewModel viewModel;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewModel = new ViewModelProvider(this).get(PrivacyViewModel.class);
        bottomNav = findViewById(R.id.bottom_navigation);

        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_dashboard) {
                return loadFragment(new DashboardFragment());
            } else if (id == R.id.nav_details) {
                return loadFragment(new AppDetailsFragment());
            } else if (id == R.id.nav_graph) {
                return loadFragment(new GraphFragment());
            } else if (id == R.id.nav_history) {
                return loadFragment(new HistoryFragment());
            }
            return false;
        });

        if (savedInstanceState == null) {
            loadFragment(new DashboardFragment());
            // Auto-load initial synthetic fixture so all 4 screens render independently right away
            viewModel.runDemoScan();
        }
    }

    public void navigateToTab(int menuItemId) {
        if (bottomNav != null) {
            bottomNav.setSelectedItemId(menuItemId);
        }
    }

    private boolean loadFragment(@NonNull Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
        return true;
    }
}
