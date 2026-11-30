
package com.example.discove_tunisia.model;

public class Site {

    private int id;
    private String nom;
    private String description;
    private int imageResId;
    private String gouvernorat;
    private String categorie;
    private double latitude;
    private double longitude;

    public Site(int id, String nom, String description, int imageResId,
                String gouvernorat, String categorie,
                double latitude, double longitude) {

        this.id = id;
        this.nom = nom;
        this.description = description;
        this.imageResId = imageResId;
        this.gouvernorat = gouvernorat;
        this.categorie = categorie;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public int getImageResId() {
        return imageResId;
    }

    public String getGouvernorat() {
        return gouvernorat;
    }

    public String getCategorie() {
        return categorie;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }
}
