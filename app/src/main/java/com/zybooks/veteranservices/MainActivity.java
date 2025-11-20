package com.zybooks.veteranservices;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import androidx.appcompat.widget.Toolbar; // ADDED: Required for manual Toolbar setup
import android.os.Bundle;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private NavController mNavController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        Toolbar toolbar = findViewById(R.id.toolbar);


        setSupportActionBar(toolbar);


        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);

        if (navHostFragment != null) {
            mNavController = navHostFragment.getNavController();

            Set<Integer> topLevelDestinations = new HashSet<>(
                    Arrays.asList(R.id.nav_home, R.id.nav_info, R.id.nav_contacts, R.id.nav_Forms, R.id.nav_help));

            AppBarConfiguration appBarConfig = new AppBarConfiguration.Builder(topLevelDestinations).build();

            NavigationUI.setupActionBarWithNavController(this, mNavController, appBarConfig);

            BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
            NavigationUI.setupWithNavController(bottomNav, mNavController);
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        if (mNavController != null) {
            return mNavController.navigateUp() || super.onSupportNavigateUp();
        }
        return super.onSupportNavigateUp();
    }
}
