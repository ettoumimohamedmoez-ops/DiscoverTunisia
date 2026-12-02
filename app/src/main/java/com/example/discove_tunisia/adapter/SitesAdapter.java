package com.example.discove_tunisia.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.discove_tunisia.R;
import com.example.discove_tunisia.favorites.FavoritesManager;

import model.Site;
import java.util.List;

public class SitesAdapter extends RecyclerView.Adapter<SitesAdapter.SiteViewHolder> {

    public interface OnSiteClickListener {
        void onSiteClick(Site site);
    }

    private final List<Site> sites;
    private final OnSiteClickListener listener;

    public SitesAdapter(List<Site> sites, OnSiteClickListener listener) {
        this.sites = sites;
        this.listener = listener;
    }

    @NonNull
    @Override
    public SiteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_site, parent, false);

        return new SiteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SiteViewHolder holder, int position) {

        Site site = sites.get(position);

        holder.nom.setText(site.getNom());
        holder.gouvernorat.setText(site.getGouvernorat());
        holder.categorie.setText(site.getCategorie());

        if (site.getImageResId() != 0) {
            holder.image.setImageResource(site.getImageResId());
        } else {
            holder.image.setImageResource(android.R.drawable.ic_menu_gallery);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onSiteClick(site);
            }
        });

        boolean favorite = FavoritesManager.isFavorite(
                holder.itemView.getContext(), site.getId());

        holder.btnFavori.setImageResource(
                favorite
                        ? android.R.drawable.btn_star_big_on
                        : android.R.drawable.btn_star_big_off
        );

        holder.btnFavori.setOnClickListener(v -> {

            if (FavoritesManager.isFavorite(
                    holder.itemView.getContext(), site.getId())) {

                FavoritesManager.removeFavorite(
                        holder.itemView.getContext(), site.getId());

                holder.btnFavori.setImageResource(
                        android.R.drawable.btn_star_big_off);

            } else {

                FavoritesManager.addFavorite(
                        holder.itemView.getContext(), site);

                holder.btnFavori.setImageResource(
                        android.R.drawable.btn_star_big_on);
            }
        });
    }

    @Override
    public int getItemCount() {
        return sites.size();
    }

    static class SiteViewHolder extends RecyclerView.ViewHolder {

        ImageView image;
        ImageButton btnFavori;
        TextView nom, gouvernorat, categorie;

        SiteViewHolder(@NonNull View itemView) {
            super(itemView);

            image = itemView.findViewById(R.id.imageSite);
            nom = itemView.findViewById(R.id.textNomSite);
            gouvernorat = itemView.findViewById(R.id.textGouvernorat);
            categorie = itemView.findViewById(R.id.textCategorie);
            btnFavori = itemView.findViewById(R.id.btnFavori);
        }
    }
}