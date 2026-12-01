package itinerary;

import java.util.ArrayList;
import java.util.List;
import android.content.Context;
import android.content.SharedPreferences;
import org.json.JSONArray;
import org.json.JSONObject;
public class ItineraryManager {
    private List<Itinerary>itineraries;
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
    public List<Itinerary>getItineraries(){
        return itineraries;
    }
    public void supprimerItineraire(Itinerary itineraire) {
        itineraries.remove(itineraire);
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
}
