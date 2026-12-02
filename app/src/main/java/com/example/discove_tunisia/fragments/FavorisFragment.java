package com.example.discove_tunisia.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.discove_tunisia.R;
import com.example.discove_tunisia.adapter.SitesAdapter;
import com.example.discove_tunisia.favorites.FavoritesManager;

import model.Site;

import java.util.List;

public class FavorisFragment extends Fragment {

    private SitesAdapter adapter;
    private List<Site> favorites;
    private TextView textFavorisVide;

    public FavorisFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_favoris, container, false);

        RecyclerView recycler = view.findViewById(R.id.recyclerFavoris);
        textFavorisVide = view.findViewById(R.id.textFavorisVide);

        recycler.setLayoutManager(new LinearLayoutManager(requireContext()));

        favorites = FavoritesManager.getFavorites(requireContext());

        adapter = new SitesAdapter(favorites, site -> {
        });

        recycler.setAdapter(adapter);
        afficherEtatVide();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        if (getView() != null) {
            favorites.clear();
            favorites.addAll(FavoritesManager.getFavorites(requireContext()));
            adapter.notifyDataSetChanged();
            afficherEtatVide();
        }
    }

    private void afficherEtatVide() {
        textFavorisVide.setVisibility(
                favorites.isEmpty() ? View.VISIBLE : View.GONE
        );
    }
}