package itinerary;

import model.Site;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class Itinerary {
    private int id;
    private String nom;
    private  List<Site> sites;
    public  Itinerary(int id, String nom){
        this.id = id;
        this.nom = nom;
        this.sites = new ArrayList<>();
    }
    public  int getId(){
        return id;
    }
    public String getNom(){
        return nom;
    }
    public List<Site> getSites(){
        return sites;
    }
    public void ajouterSite(Site site){
        sites.add(site);
    }
    public void supprimerSite(Site site){
        sites.remove(site);
    }
    public JSONObject toJson() {
        JSONObject json = new JSONObject();

        try {
            json.put("id", id);
            json.put("nom", nom);

            JSONArray sitesArray = new JSONArray();

            for (Site site : sites) {
                JSONObject siteJson = new JSONObject();

                siteJson.put("id", site.getId());
                siteJson.put("nom", site.getNom());
                siteJson.put("description", site.getDescription());
                siteJson.put("imageResId", site.getImageResId());
                siteJson.put("gouvernorat", site.getGouvernorat());
                siteJson.put("categorie", site.getCategorie());
                siteJson.put("latitude", site.getLatitude());
                siteJson.put("longitude", site.getLongitude());

                sitesArray.put(siteJson);
            }

            json.put("sites", sitesArray);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return json;
    }
    public static Itinerary fromJson(JSONObject json) throws Exception {

        int id = json.getInt("id");
        String nom = json.getString("nom");

        Itinerary itineraire = new Itinerary(id, nom);

        JSONArray sitesArray = json.getJSONArray("sites");

        for (int i = 0; i < sitesArray.length(); i++) {

            JSONObject siteJson = sitesArray.getJSONObject(i);

            Site site = new Site(
                    siteJson.getInt("id"),
                    siteJson.getString("nom"),
                    siteJson.getString("description"),
                    siteJson.getInt("imageResId"),
                    siteJson.getString("gouvernorat"),
                    siteJson.getString("categorie"),
                    siteJson.getDouble("latitude"),
                    siteJson.getDouble("longitude")
            );

            itineraire.ajouterSite(site);
        }

        return itineraire;
    }
}
