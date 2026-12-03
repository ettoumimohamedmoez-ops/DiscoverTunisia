package itinerary;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.discove_tunisia.R;

import model.Site;

import java.util.List;

public class ItinerarySitesAdapter extends RecyclerView.Adapter<ItinerarySitesAdapter.SiteViewHolder> {

    private List<Site> sites;
    private OnSiteActionListener listener;

    public interface OnSiteActionListener {
        void onDelete(Site site);
        void onMoveUp(int position);
        void onMoveDown(int position);
    }

    public ItinerarySitesAdapter(
            List<Site> sites,
            OnSiteActionListener listener
    ) {
        this.sites = sites;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SiteViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_site_itinerary, parent, false);

        return new SiteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull SiteViewHolder holder,
            int position
    ) {

        Site site = sites.get(position);

        holder.nom.setText(site.getNom());
        holder.gouvernorat.setText(site.getGouvernorat());
        holder.categorie.setText(site.getCategorie());

        if (site.getImageResId() != 0) {
            holder.image.setImageResource(site.getImageResId());
        } else {
            holder.image.setImageResource(
                    android.R.drawable.ic_menu_gallery
            );
        }

        holder.btnSupprimer.setOnClickListener(v -> {
            if (listener != null) {
                listener.onDelete(site);
            }
        });

        holder.btnMonter.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMoveUp(holder.getAdapterPosition());
            }
        });

        holder.btnDescendre.setOnClickListener(v -> {
            if (listener != null) {
                listener.onMoveDown(holder.getAdapterPosition());
            }
        });
    }

    @Override
    public int getItemCount() {
        return sites.size();
    }

    static class SiteViewHolder extends RecyclerView.ViewHolder {

        ImageView image;
        TextView nom, gouvernorat, categorie;
        Button btnSupprimer, btnMonter, btnDescendre;

        SiteViewHolder(@NonNull View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.imageSiteItinerary);
            nom = itemView.findViewById(R.id.textNomSiteItinerary);
            gouvernorat = itemView.findViewById(R.id.textGouvernoratItinerary);
            categorie = itemView.findViewById(R.id.textCategorieItinerary);

            btnSupprimer = itemView.findViewById(R.id.btnSupprimerSite);
            btnMonter = itemView.findViewById(R.id.btnMonterSite);
            btnDescendre = itemView.findViewById(R.id.btnDescendreSite);
        }
    }
}