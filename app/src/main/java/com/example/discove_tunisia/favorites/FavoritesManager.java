package com.example.discove_tunisia.favorites;

import android.content.Context;
import android.content.SharedPreferences;

import model.Site;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class FavoritesManager {

    private static final String PREF_NAME = "discover_tunisia_favorites";
    private static final String KEY_FAVORITES = "favorites";

    public static void addFavorite(Context context, Site site) {
        List<Site> favorites = getFavorites(context);

        if (!isFavorite(context, site.getId())) {
            favorites.add(site);
            saveFavorites(context, favorites);
        }
    }

    public static void removeFavorite(Context context, int siteId) {
        List<Site> favorites = getFavorites(context);

        for (int i = 0; i < favorites.size(); i++) {
            if (favorites.get(i).getId() == siteId) {
                favorites.remove(i);
                break;
            }
        }

        saveFavorites(context, favorites);
    }

    public static boolean isFavorite(Context context, int siteId) {
        List<Site> favorites = getFavorites(context);

        for (Site site : favorites) {
            if (site.getId() == siteId) {
                return true;
            }
        }

        return false;
    }

    public static List<Site> getFavorites(Context context) {
        List<Site> favorites = new ArrayList<>();

        SharedPreferences preferences =
                context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

        String json = preferences.getString(KEY_FAVORITES, "[]");

        try {
            JSONArray array = new JSONArray(json);

            for (int i = 0; i < array.length(); i++) {
                JSONObject object = array.getJSONObject(i);

                Site site = new Site(
                        object.getInt("id"),
                        object.getString("nom"),
                        object.getString("description"),
                        object.getInt("imageResId"),
                        object.getString("gouvernorat"),
                        object.getString("categorie"),
                        object.getDouble("latitude"),
                        object.getDouble("longitude")
                );

                favorites.add(site);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return favorites;
    }

    private static void saveFavorites(Context context, List<Site> favorites) {
        JSONArray array = new JSONArray();

        try {
            for (Site site : favorites) {
                JSONObject object = new JSONObject();

                object.put("id", site.getId());
                object.put("nom", site.getNom());
                object.put("description", site.getDescription());
                object.put("imageResId", site.getImageResId());
                object.put("gouvernorat", site.getGouvernorat());
                object.put("categorie", site.getCategorie());
                object.put("latitude", site.getLatitude());
                object.put("longitude", site.getLongitude());

                array.put(object);
            }

            SharedPreferences preferences =
                    context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);

            preferences.edit()
                    .putString(KEY_FAVORITES, array.toString())
                    .apply();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}