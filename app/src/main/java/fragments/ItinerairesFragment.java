package fragments;

import itinerary.Itinerary;
import itinerary.ItineraryManager;
import itinerary.ItineraryAdapter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.EditText;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.discove_tunisia.R;

public class ItinerairesFragment extends Fragment {

    private RecyclerView recyclerItineraires;
    private ItineraryAdapter adapter;
    private ItineraryManager itineraryManager;
    private TextView txtAucunItineraires;
    private int prochainId = 1;

    public ItinerairesFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {

        View view = inflater.inflate(
                R.layout.fragment_itineraires,
                container,
                false
        );

        itineraryManager = new ItineraryManager(requireContext());

        recyclerItineraires = view.findViewById(R.id.recyclerItineraires);
        txtAucunItineraires = view.findViewById(R.id.txtAucunItineraire);

        recyclerItineraires.setLayoutManager(
                new LinearLayoutManager(getContext())
        );

        adapter = new ItineraryAdapter(
                itineraryManager.getItineraries(),

                itineraire -> {
                    itineraryManager.supprimerItineraire(itineraire);
                    adapter.notifyDataSetChanged();

                    txtAucunItineraires.setVisibility(
                            itineraryManager.getItineraries().isEmpty()
                                    ? View.VISIBLE : View.GONE
                    );
                },

                itineraire -> {
                    Intent intent = new Intent(
                            requireContext(),
                            itinerary.ItineraryDetailActivity.class
                    );

                    intent.putExtra("idItineraire", itineraire.getId());

                    startActivity(intent);
                }
        );

        recyclerItineraires.setAdapter(adapter);

        txtAucunItineraires.setVisibility(
                itineraryManager.getItineraries().isEmpty()
                        ? View.VISIBLE : View.GONE
        );

        Button btnAjouter = view.findViewById(
                R.id.btnAjouterItineraire
        );

        btnAjouter.setOnClickListener(v -> afficherDialogueCreation());

        return view;
    }

    private void afficherDialogueCreation() {

        EditText input = new EditText(requireContext());
        input.setHint("Nom de l'itinéraire");

        new AlertDialog.Builder(requireContext())
                .setTitle("Nouvel itinéraire")
                .setView(input)
                .setPositiveButton("Créer", (dialog, which) -> {

                    String nom = input.getText().toString().trim();

                    if (!nom.isEmpty()) {

                        Itinerary itineraire =
                                new Itinerary(prochainId++, nom);

                        itineraryManager.ajouterItineraire(itineraire);

                        adapter.notifyDataSetChanged();

                        txtAucunItineraires.setVisibility(View.GONE);

                        Toast.makeText(
                                requireContext(),
                                "Itinéraire créé !",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                })
                .setNegativeButton("Annuler", null)
                .show();
    }
}