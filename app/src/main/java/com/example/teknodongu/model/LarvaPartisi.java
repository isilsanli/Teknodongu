package com.example.teknodongu.model;

public class LarvaPartisi {
    private String partiId;
    private int odaNo;
    private String guncelDurum;

    public LarvaPartisi(String partiId, int odaNo, String guncelDurum) {
        this.partiId = partiId;
        this.odaNo = odaNo;
        this.guncelDurum = guncelDurum;
    }

    public String getPartiId() { return partiId; }
    public int getOdaNo() { return odaNo; }
    public String getGuncelDurum() { return guncelDurum; }
    public void setGuncelDurum(String guncelDurum) { this.guncelDurum = guncelDurum; }
}