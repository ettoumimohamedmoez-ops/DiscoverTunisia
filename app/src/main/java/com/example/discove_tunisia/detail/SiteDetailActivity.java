
package com.example.discove_tunisia.detail;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.discove_tunisia.R;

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

        String siteNom = getIntent().getStringExtra("nom");
        String siteDescription = getIntent().getStringExtra("description");
        String siteGouvernorat = getIntent().getStringExtra("gouvernorat");
        String siteCategorie = getIntent().getStringExtra("categorie");
        int imageResId = getIntent().getIntExtra("imageResId", 0);

        nom.setText(siteNom);
        description.setText(siteDescription);
        gouvernorat.setText("Gouvernorat : " + siteGouvernorat);
        categorie.setText("Catégorie : " + siteCategorie);

        if (imageResId != 0) {
            image.setImageResource(imageResId);
        } else {
            image.setImageResource(android.R.drawable.ic_menu_gallery);
        }
    }
}
