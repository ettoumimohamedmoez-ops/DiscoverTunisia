package itinerary;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.discove_tunisia.R;

public class ItineraryDetailActivity extends AppCompatActivity {

    private TextView txtNomItineraire;
    private TextView txtNombreSites;
    private TextView txtAucunSite;
    private RecyclerView recyclerSites;

    private ItineraryManager itineraryManager;
    private Itinerary itineraire;
    private ItinerarySitesAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_itinerary_detail);

        txtNomItineraire = findViewById(R.id.txtNomItineraireDetail);
        txtNombreSites = findViewById(R.id.txtNombreSitesItineraire);
        txtAucunSite = findViewById(R.id.txtAucunSiteItineraire);
        recyclerSites = findViewById(R.id.recyclerSitesItineraire);

        itineraryManager = new ItineraryManager(this);

        int id = getIntent().getIntExtra("idItineraire", -1);

        itineraire = itineraryManager.getItineraryById(id);

        if (itineraire == null) {
            Toast.makeText(this,
                    "Itinéraire introuvable",
                    Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        txtNomItineraire.setText(itineraire.getNom());

        recyclerSites.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new ItinerarySitesAdapter(
                itineraire.getSites(),

                new ItinerarySitesAdapter.OnSiteActionListener() {

                    @Override
                    public void onDelete(model.Site site) {
                        itineraryManager.supprimerSite(itineraire, site);
                        adapter.notifyDataSetChanged();
                        actualiserAffichage();
                    }

                    @Override
                    public void onMoveUp(int position) {
                        if (position > 0) {
                            itineraryManager.deplacerSite(
                                    itineraire,
                                    position,
                                    position - 1
                            );

                            adapter.notifyItemMoved(position, position - 1);
                            actualiserAffichage();
                        }
                    }

                    @Override
                    public void onMoveDown(int position) {
                        if (position < itineraire.getSites().size() - 1) {
                            itineraryManager.deplacerSite(
                                    itineraire,
                                    position,
                                    position + 1
                            );

                            adapter.notifyItemMoved(position, position + 1);
                            actualiserAffichage();
                        }
                    }
                }
        );

        recyclerSites.setAdapter(adapter);

        actualiserAffichage();
    }

    private void actualiserAffichage() {

        int nombre = itineraire.getSites().size();

        txtNombreSites.setText(
                nombre + " site(s) touristique(s)"
        );

        txtAucunSite.setVisibility(
                nombre == 0 ? View.VISIBLE : View.GONE
        );

        recyclerSites.setVisibility(
                nombre == 0 ? View.GONE : View.VISIBLE
        );
    }
}