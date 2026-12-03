package fragments;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.discove_tunisia.R;
import com.example.discove_tunisia.adapter.SitesAdapter;
import com.example.discove_tunisia.detail.SiteDetailActivity;

import model.Site;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class SitesFragment extends Fragment {

    private SitesAdapter adapter;
    private List<Site> sites;
    private List<Site> filteredSites;

    private String categorieSelectionnee = "Tous";
    private String texteRecherche = "";
    private String gouvernoratSelectionne = "Tous";

    private LinearLayout layoutCategories;
    private Spinner spinnerGouvernorat;

    public SitesFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_sites, container, false
        );

        RecyclerView recyclerSites =
                view.findViewById(R.id.recyclerSites);

        EditText edtRechercheSite =
                view.findViewById(R.id.edtRechercheSite);

        layoutCategories =
                view.findViewById(R.id.layoutCategories);

        spinnerGouvernorat =
                view.findViewById(R.id.spinnerGouvernorat);

        recyclerSites.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        sites = new ArrayList<>();
        filteredSites = new ArrayList<>();

        sites.add(new Site(
                1,
                "Amphithéâtre d'El Jem",
                "Monument romain célèbre en Tunisie",
                R.drawable.eljam,
                "Mahdia",
                "Historique",
                35.2964,
                10.7069
        ));

        sites.add(new Site(
                2,
                "Sidi Bou Saïd",
                "Village connu pour ses maisons blanches et bleues",
                R.drawable.said,
                "Tunis",
                "Culturel",
                36.8700,
                10.3417
        ));

        sites.add(new Site(
                3,
                "Tozeur",
                "Ville connue pour ses oasis et son architecture",
                R.drawable.touzeur,
                "Tozeur",
                "Nature",
                33.9197,
                8.1335
        ));

        sites.add(new Site(
                4,
                "Île de Djerba",
                "Île célèbre pour ses plages et son patrimoine",
                R.drawable.jerba,
                "Médenine",
                "Nature",
                33.8076,
                10.8451
        ));
        sites.add(new Site(
                5,
                "Dougga",
                "Site archéologique romain célèbre classé au patrimoine mondial",
                R.drawable.dougga,
                "Béja",
                "Historique",
                36.4220,
                9.2200
        ));

        sites.add(new Site(
                6,
                "Bulla Regia",
                "Ancienne cité romaine connue pour ses maisons souterraines",
                R.drawable.bulla_regia,
                "Jendouba",
                "Historique",
                36.5580,
                8.7520
        ));

        sites.add(new Site(
                7,
                "Carthage",
                "Ancienne cité punique et romaine riche en monuments historiques",
                R.drawable.carthage,
                "Tunis",
                "Historique",
                36.8528,
                10.3233
        ));

        sites.add(new Site(
                8,
                "Parc national de l'Ichkeul",
                "Parc naturel célèbre pour son lac et ses oiseaux migrateurs",
                R.drawable.ichkeul,
                "Bizerte",
                "Nature",
                37.1630,
                9.6700
        ));
        filteredSites.addAll(sites);

        adapter = new SitesAdapter(
                filteredSites,
                site -> ouvrirDetails(site)
        );

        recyclerSites.setAdapter(adapter);

        String[] gouvernorats = {
                "Tous",
                "Mahdia",
                "Tunis",
                "Tozeur",
                "Médenine",
                "Béja",
                "Jendouba",
                "Bizerte"
        };
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                gouvernorats
        );

        spinnerAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerGouvernorat.setAdapter(spinnerAdapter);
        spinnerGouvernorat.setSelection(0);

        spinnerGouvernorat.setOnItemSelectedListener(
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(AdapterView<?> parent,
                                               View view,
                                               int position,
                                               long id) {

                        gouvernoratSelectionne =
                                parent.getItemAtPosition(position).toString();

                        filtrerSites(texteRecherche);
                    }

                    @Override
                    public void onNothingSelected(AdapterView<?> parent) {
                    }
                });

        creerBoutonsCategories();

        edtRechercheSite.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s,
                                          int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s,
                                      int start, int before, int count) {

                texteRecherche = s.toString();
                filtrerSites(texteRecherche);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        filtrerSites("");

        return view;
    }

    private void creerBoutonsCategories() {

        String[] categories = {
                "Tous",
                "Historique",
                "Culturel",
                "Nature"
        };

        layoutCategories.removeAllViews();

        for (String categorie : categories) {

            TextView bouton = new TextView(requireContext());

            bouton.setText(categorie);
            bouton.setTextSize(14);
            bouton.setPadding(20, 12, 20, 12);
            bouton.setGravity(Gravity.CENTER);

            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            LinearLayout.LayoutParams.WRAP_CONTENT
                    );

            params.setMargins(0, 0, 12, 0);
            bouton.setLayoutParams(params);

            bouton.setOnClickListener(v -> {

                categorieSelectionnee = categorie;

                filtrerSites(texteRecherche);

                actualiserBoutonsCategories();
            });

            layoutCategories.addView(bouton);
        }

        actualiserBoutonsCategories();
    }

    private void actualiserBoutonsCategories() {

        for (int i = 0; i < layoutCategories.getChildCount(); i++) {

            TextView bouton =
                    (TextView) layoutCategories.getChildAt(i);

            if (bouton.getText().toString()
                    .equals(categorieSelectionnee)) {

                bouton.setBackgroundColor(
                        Color.parseColor("#2E7D32")
                );

                bouton.setTextColor(Color.WHITE);

            } else {

                bouton.setBackgroundColor(
                        Color.parseColor("#E8F5E9")
                );

                bouton.setTextColor(
                        Color.parseColor("#2E7D32")
                );
            }
        }
    }

    private void filtrerSites(String recherche) {

        filteredSites.clear();

        String texte = recherche.trim().toLowerCase(Locale.ROOT);

        for (Site site : sites) {

            boolean correspondRecherche =
                    site.getNom().toLowerCase(Locale.ROOT).contains(texte)
                            || site.getGouvernorat().toLowerCase(Locale.ROOT).contains(texte)
                            || site.getCategorie().toLowerCase(Locale.ROOT).contains(texte);

            boolean correspondCategorie =
                    categorieSelectionnee.equals("Tous")
                            || site.getCategorie().equals(categorieSelectionnee);

            boolean correspondGouvernorat =
                    gouvernoratSelectionne.equals("Tous")
                            || site.getGouvernorat().equals(gouvernoratSelectionne);

            if (correspondRecherche
                    && correspondCategorie
                    && correspondGouvernorat) {

                filteredSites.add(site);
            }
        }

        adapter.notifyDataSetChanged();
    }

    private void ouvrirDetails(Site site) {

        Intent intent = new Intent(
                requireContext(),
                SiteDetailActivity.class
        );

        intent.putExtra("nom", site.getNom());
        intent.putExtra("description", site.getDescription());
        intent.putExtra("gouvernorat", site.getGouvernorat());
        intent.putExtra("categorie", site.getCategorie());
        intent.putExtra("imageResId", site.getImageResId());
        intent.putExtra("latitude", site.getLatitude());
        intent.putExtra("longitude", site.getLongitude());
        intent.putExtra("id",site.getId());

        startActivity(intent);
    }
}