
package com.example.discove_tunisia.detail;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.discove_tunisia.R;
import android.content.Intent;
import android.net.Uri;
import android.widget.Button;
public class SiteDetailActivity extends AppCompatActivity {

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

        String siteNom = getIntent().getStringExtra("nom");
        String siteDescription = getIntent().getStringExtra("description");
        String siteGouvernorat = getIntent().getStringExtra("gouvernorat");
        String siteCategorie = getIntent().getStringExtra("categorie");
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
        btnVoirMaps.setOnClickListener(v -> {

            Uri location = Uri.parse(
                    "geo:" + latitude + "," + longitude
                            + "?q=" + latitude + "," + longitude
                            + "(" + Uri.encode(siteNom) + ")"
            );

            Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);

            startActivity(mapIntent);
        });
    }

}
