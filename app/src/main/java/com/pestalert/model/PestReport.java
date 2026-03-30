package com.pestalert.model;

public class PestReport {
    private int id;
    private String crop;
    private String pest;
    private int severity;
    private double latitude;
    private double longitude;
    private String locality;
    private String imagePath;
    private long timestamp;

    public PestReport() {}

    public PestReport(String crop, String pest, int severity, double latitude, double longitude, String locality, String imagePath, long timestamp) {
        this.crop = crop;
        this.pest = pest;
        this.severity = severity;
        this.latitude = latitude;
        this.longitude = longitude;
        this.locality = locality;
        this.imagePath = imagePath;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCrop() { return crop; }
    public void setCrop(String crop) { this.crop = crop; }
    public String getPest() { return pest; }
    public void setPest(String pest) { this.pest = pest; }
    public int getSeverity() { return severity; }
    public void setSeverity(int severity) { this.severity = severity; }
    public double getLatitude() { return latitude; }
    public void setLatitude(double latitude) { this.latitude = latitude; }
    public double getLongitude() { return longitude; }
    public void setLongitude(double longitude) { this.longitude = longitude; }
    public String getLocality() { return locality; }
    public void setLocality(String locality) { this.locality = locality; }
    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }
    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}