package itinerary;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.discove_tunisia.R;

import java.util.List;

public class ItineraryAdapter extends RecyclerView.Adapter<ItineraryAdapter.ItineraryViewHolder> {

    private List<Itinerary> itineraires;
    private OnDeleteClickListener listener;
    private OnItineraryClickListener clickListener;

    public ItineraryAdapter(
            List<Itinerary> itineraires,
            OnDeleteClickListener listener,
            OnItineraryClickListener clickListener
    ) {
        this.itineraires = itineraires;
        this.listener = listener;
        this.clickListener = clickListener;
    }

    public interface OnDeleteClickListener {
        void onDeleteClick(Itinerary itineraire);
    }

    public interface OnItineraryClickListener {
        void onItineraryClick(Itinerary itineraire);
    }

    @NonNull
    @Override
    public ItineraryViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_itinerary, parent, false);

        return new ItineraryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ItineraryViewHolder holder,
            int position
    ) {

        Itinerary itineraire = itineraires.get(position);

        holder.nom.setText(itineraire.getNom());

        int nombre = itineraire.getSites().size();

        holder.nombreSites.setText(
                nombre + " site(s) touristique(s)"
        );

        holder.btnSupprimer.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDeleteClick(itineraire);
            }
        });

        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onItineraryClick(itineraire);
            }
        });
    }

    @Override
    public int getItemCount() {
        return itineraires.size();
    }

    static class ItineraryViewHolder extends RecyclerView.ViewHolder {

        TextView nom;
        TextView nombreSites;
        Button btnSupprimer;

        public ItineraryViewHolder(@NonNull View itemView) {
            super(itemView);

            nom = itemView.findViewById(R.id.textNomItineraire);
            nombreSites = itemView.findViewById(R.id.textNombreSites);
            btnSupprimer = itemView.findViewById(R.id.btnSupprimerItineraire);
        }
    }
}