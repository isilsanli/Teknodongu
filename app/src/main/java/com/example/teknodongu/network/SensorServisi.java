package com.example.teknodongu.network;

import java.util.Random;

public class SensorServisi {

    private Random random;

    public SensorServisi() {
        this.random = new Random();
    }


    public double getIdealSicaklik() {
        return 27.0 + (random.nextDouble() * 3.0);
    }


    public double getAnomaliSicaklik() {
        return 36.0 + (random.nextDouble() * 3.0);
    }


    public double getNemOrani() {
        return 60.0 + (random.nextDouble() * 10.0);
    }
}