package itinerary;

import android.content.Context;
import android.content.SharedPreferences;

import model.Site;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ItineraryManager {

    private List<Itinerary> itineraries;
    private SharedPreferences preferences;

    private static final String CLE_ITINERAIRES = "liste_itineraires";

    public ItineraryManager(Context context) {

        itineraries = new ArrayList<>();

        preferences = context.getSharedPreferences(
                "DiscoverTunisiaPrefs",
                Context.MODE_PRIVATE
        );

        chargerItineraires();
    }

    public void ajouterItineraire(Itinerary itineraire) {
        itineraries.add(itineraire);
        sauvegarderItineraires();
    }

    public List<Itinerary> getItineraries() {
        return itineraries;
    }

    public void supprimerItineraire(Itinerary itineraire) {
        itineraries.remove(itineraire);
        sauvegarderItineraires();
    }

    public void ajouterSite(Itinerary itineraire, Site site) {

        if (itineraire == null || site == null) {
            return;
        }

        for (Site s : itineraire.getSites()) {
            if (s.getId() == site.getId()) {
                return;
            }
        }

        itineraire.ajouterSite(site);
        sauvegarderItineraires();
    }

    public void supprimerSite(Itinerary itineraire, Site site) {

        if (itineraire == null || site == null) {
            return;
        }

        itineraire.supprimerSite(site);
        sauvegarderItineraires();
    }

    public void deplacerSite(
            Itinerary itineraire,
            int ancienIndex,
            int nouvelIndex
    ) {

        if (itineraire == null) {
            return;
        }

        List<Site> sites = itineraire.getSites();

        if (ancienIndex < 0 || nouvelIndex < 0
                || ancienIndex >= sites.size()
                || nouvelIndex >= sites.size()) {
            return;
        }

        Collections.swap(sites, ancienIndex, nouvelIndex);

        sauvegarderItineraires();
    }

    private void chargerItineraires() {

        String jsonString = preferences.getString(
                CLE_ITINERAIRES,
                "[]"
        );

        try {
            JSONArray jsonArray = new JSONArray(jsonString);

            for (int i = 0; i < jsonArray.length(); i++) {

                JSONObject json = jsonArray.getJSONObject(i);

                Itinerary itineraire = Itinerary.fromJson(json);

                itineraries.add(itineraire);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sauvegarderItineraires() {

        JSONArray jsonArray = new JSONArray();

        for (Itinerary itineraire : itineraries) {
            jsonArray.put(itineraire.toJson());
        }

        preferences.edit()
                .putString(CLE_ITINERAIRES, jsonArray.toString())
                .apply();
    }
    public Itinerary getItineraryById(int id) {

        for (Itinerary itineraire : itineraries) {
            if (itineraire.getId() == id) {
                return itineraire;
            }
        }

        return null;
    }
}