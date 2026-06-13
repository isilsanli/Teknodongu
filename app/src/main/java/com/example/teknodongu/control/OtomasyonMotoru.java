package com.example.teknodongu.control;

import android.graphics.Color;
import android.widget.TextView;
import com.example.teknodongu.model.KaliteKontrol;
import com.example.teknodongu.model.LarvaPartisi;

public class OtomasyonMotoru {

    // Sıcaklık 35 dereceyi aşarsa tetiklenecek otonom HVAC uyarısı
    public static void hvacKontrol(int odaNo, double anlikSicaklik, TextView alarmGostergesi) {
        if (anlikSicaklik > 35.0) {
            alarmGostergesi.setText("ODA " + odaNo + " KRİTİK UYARI: Termal Kaçak Riski! Havalandırma Devrede!");
            alarmGostergesi.setBackgroundColor(Color.parseColor("#FFEBEE")); // Hafif kırmızı arka plan
            alarmGostergesi.setTextColor(Color.parseColor("#C62828")); // Koyu kırmızı yazı
        } else {
            alarmGostergesi.setText("Sistem Normal: İdeal Çalışma Rejimi (27-30°C)");
            alarmGostergesi.setBackgroundColor(Color.parseColor("#E8F5E9")); // Hafif yeşil arka plan
            alarmGostergesi.setTextColor(Color.parseColor("#2E7D32")); // Koyu yeşil yazı
        }
    }

    // Ağır metal testinden kalan veya reddedilen partiyi otomatik zayiata (İptal) çekme mantığı (Poka-Yoke)
    public static void pokaYokeTetikle(LarvaPartisi parti, KaliteKontrol kontrol) {
        if (kontrol.getAgirMetalTesti().equals("KALDI") || kontrol.getOnayDurumu().equals("REDDEDİLDİ")) {
            parti.setGuncelDurum("İptal (Zayiat)");
        }
    }
}