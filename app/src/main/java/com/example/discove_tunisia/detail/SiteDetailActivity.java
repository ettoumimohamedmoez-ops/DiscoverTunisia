package com.example.discove_tunisia.detail;

import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import com.example.discove_tunisia.R;

import model.Site;
import itinerary.Itinerary;
import itinerary.ItineraryManager;

import java.util.List;

public class SiteDetailActivity extends AppCompatActivity {

    private Site site;
    private ItineraryManager itineraryManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_site_detail);

        ImageView image = findViewById(R.id.imageDetailSite);
        TextView nom = findViewById(R.id.textDetailNom);
        TextView description = findViewById(R.id.textDetailDescription);
        TextView gouvernorat = findViewById(R.id.textDetailGouvernorat);
        TextView categorie = findViewById(R.id.textDetailCategorie);

        Button btnVoirMaps = findViewById(R.id.btnVoirMaps);
        Button btnAjouterItineraire = findViewById(R.id.btnAjouterItineraire);

        String siteNom = getIntent().getStringExtra("nom");
        String siteDescription = getIntent().getStringExtra("description");
        String siteGouvernorat = getIntent().getStringExtra("gouvernorat");
        String siteCategorie = getIntent().getStringExtra("categorie");

        int siteId = getIntent().getIntExtra("id", -1);
        int imageResId = getIntent().getIntExtra("imageResId", 0);

        double latitude = getIntent().getDoubleExtra("latitude", 0);
        double longitude = getIntent().getDoubleExtra("longitude", 0);

        nom.setText(siteNom);
        description.setText(siteDescription);
        gouvernorat.setText("Gouvernorat : " + siteGouvernorat);
        categorie.setText("Catégorie : " + siteCategorie);

        if (imageResId != 0) {
            image.setImageResource(imageResId);
        } else {
            image.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        site = new Site(
                siteId,
                siteNom,
                siteDescription,
                imageResId,
                siteGouvernorat,
                siteCategorie,
                latitude,
                longitude
        );

        itineraryManager = new ItineraryManager(this);

        btnVoirMaps.setOnClickListener(v -> {

            Uri location = Uri.parse(
                    "geo:" + latitude + "," + longitude
                            + "?q=" + latitude + "," + longitude
                            + "(" + Uri.encode(siteNom) + ")"
            );

            Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);

            startActivity(mapIntent);
        });

        btnAjouterItineraire.setOnClickListener(v -> afficherItineraires());
    }

    private void afficherItineraires() {

        List<Itinerary> itineraires = itineraryManager.getItineraries();

        if (itineraires.isEmpty()) {
            Toast.makeText(
                    this,
                    "Créez d'abord un itinéraire",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        String[] noms = new String[itineraires.size()];

        for (int i = 0; i < itineraires.size(); i++) {
            noms[i] = itineraires.get(i).getNom();
        }

        new AlertDialog.Builder(this)
                .setTitle("Choisir un itinéraire")
                .setItems(noms, (dialog, which) -> {

                    Itinerary itineraire = itineraires.get(which);

                    int nombreAvant = itineraire.getSites().size();

                    itineraryManager.ajouterSite(itineraire, site);

                    int nombreApres = itineraire.getSites().size();

                    if (nombreApres > nombreAvant) {
                        Toast.makeText(
                                this,
                                "Site ajouté à " + itineraire.getNom(),
                                Toast.LENGTH_SHORT
                        ).show();
                    } else {
                        Toast.makeText(
                                this,
                                "Ce site existe déjà dans cet itinéraire",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("Annuler", null)
                .show();
    }
}