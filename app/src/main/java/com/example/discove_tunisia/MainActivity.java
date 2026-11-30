package com.example.discove_tunisia;


import android.os.Bundle;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.drawerlayout.widget.DrawerLayout;
import android.graphics.Color;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

import fragments.AccueilFragment;
import fragments.SitesFragment;
import fragments.ItinerairesFragment;
import com.example.discove_tunisia.fragments.FavorisFragment;



public class MainActivity extends AppCompatActivity {

    DrawerLayout drawerLayout;
    MaterialToolbar toolbar;
    NavigationView navigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerLayout = findViewById(R.id.DrawerLayout);
        toolbar = findViewById(R.id.Toolbar);
        navigationView = findViewById(R.id.NavigationView);

        setSupportActionBar(toolbar);
        toolbar.setTitleTextColor(Color.parseColor("#2E7D32"));
        toolbar.setTitle("Accueil");

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this,
                drawerLayout,
                toolbar,
                R.string.menu_ouvrir,
                R.string.menu_fermer
        );

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
        toolbar.setNavigationIconTint(Color.parseColor("#2E7D32"));
        navigationView.setNavigationItemSelectedListener(item -> {

            Fragment fragment = null;

            int id = item.getItemId();
            if (id == R.id.nav_accueil){
                toolbar.setTitle("Accueil");
            }else if (id == R.id.nav_sites){
                toolbar.setTitle("Sites Touristiques");
            }else if (id == R.id.nav_itineraires){
                toolbar.setTitle("Mes Itinéraires");
            }else if (id == R.id.nav_favoris){
                toolbar.setTitle("Mes Favoris");
            }

            if (id == R.id.nav_accueil) {
                fragment = new AccueilFragment();
            } else if (id == R.id.nav_sites) {
                fragment = new SitesFragment();
            } else if (id == R.id.nav_itineraires) {
                fragment = new ItinerairesFragment();
            } else if (id == R.id.nav_favoris) {
                fragment = new FavorisFragment();
            }

            if (fragment != null) {
                afficherFragment(fragment);
                drawerLayout.closeDrawers();
                return true;
            }

            return false;
        });

        if (savedInstanceState == null) {
            navigationView.setCheckedItem(R.id.nav_accueil);
            afficherFragment(new AccueilFragment());
        }
    }

    private void afficherFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.ConteneurFragment, fragment)
                .commit();
    }
}