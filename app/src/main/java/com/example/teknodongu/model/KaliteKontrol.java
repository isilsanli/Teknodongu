package com.example.teknodongu.model;

public class KaliteKontrol {
    private String partiId;
    private double nemOrani;
    private double phDegeri;
    private String agirMetalTesti;
    private String onayDurumu;

    public KaliteKontrol(String partiId, double nemOrani, double phDegeri, String agirMetalTesti, String onayDurumu) {
        this.partiId = partiId;
        this.nemOrani = nemOrani;
        this.phDegeri = phDegeri;
        this.agirMetalTesti = agirMetalTesti;
        this.onayDurumu = onayDurumu;
    }

    public String getAgirMetalTesti() { return agirMetalTesti; }
    public String getOnayDurumu() { return onayDurumu; }
}