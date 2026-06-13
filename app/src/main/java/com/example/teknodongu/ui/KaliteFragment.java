package com.example.teknodongu.ui;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.teknodongu.R;
import com.example.teknodongu.control.OtomasyonMotoru;
import com.example.teknodongu.model.KaliteKontrol;
import com.example.teknodongu.model.LarvaPartisi;

public class KaliteFragment extends Fragment {

    private SeekBar sbPh, sbNem;
    private TextView lblPh, lblNem, txtKaliteBaslik, txtKaliteDetay, txtSeciliLot;
    private CheckBox cbAgirMetal;
    private Button btnPokaYokeRun;
    private LinearLayout layoutKaliteSonuc;

    private LarvaPartisi guncelIncelenenParti = null;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_kalite, container, false);

        // Bağlantılar
        sbPh = view.findViewById(R.id.sbPh);
        sbNem = view.findViewById(R.id.sbNem);
        lblPh = view.findViewById(R.id.lblPh);
        lblNem = view.findViewById(R.id.lblNem);
        cbAgirMetal = view.findViewById(R.id.cbAgirMetal);
        btnPokaYokeRun = view.findViewById(R.id.btnPokaYokeRun);
        txtKaliteBaslik = view.findViewById(R.id.txtKaliteBaslik);
        txtKaliteDetay = view.findViewById(R.id.txtKaliteDetay);
        layoutKaliteSonuc = view.findViewById(R.id.layoutKaliteSonuc);
        txtSeciliLot = view.findViewById(R.id.txtSeciliLot);

        // 💾 MERKEZİ VERİ ENTEGRASYONU (Zorunlu Kayıt Kontrolü)
        if (!MainActivity.uretilenLotlar.isEmpty()) {
            guncelIncelenenParti = MainActivity.uretilenLotlar.get(MainActivity.uretilenLotlar.size() - 1);
            txtSeciliLot.setText("İNCELENEN AKTİF BATCH: " + guncelIncelenenParti.getPartiId());
        } else {
            txtSeciliLot.setText("⚠️ UYARI: ÜRETİM SEKMESİNDEN BİR LOT BAŞLATILMALI!");
            btnPokaYokeRun.setEnabled(false);
        }

        // Dinamik Değişim Dinleyicileri
        sbPh.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                lblPh.setText("Substrat pH Seviyesi: " + progress);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        sbNem.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                lblNem.setText("Besi Ortamı Nem Oranı: %" + progress);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        // 🧠 KARAR DESTEK MOTORU VE POKA-YOKE BARİYER TETİKLEMESİ
        btnPokaYokeRun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (guncelIncelenenParti == null) return;

                int progressPh = sbPh.getProgress();
                int progressNem = sbNem.getProgress();
                boolean hiyarsikMetal = cbAgirMetal.isChecked();

                // 🟥 SENARYO 1: PDF SAYFA 105 - TOKSİK AĞIR METAL VE KESİN POKA-YOKE REDDİ
                if (hiyarsikMetal || progressPh < 5 || progressPh > 9) {
                    guncelIncelenenParti.setGuncelDurum("İptal (Zayiat)");

                    layoutKaliteSonuc.setBackgroundColor(Color.parseColor("#FFEBEE"));
                    txtKaliteBaslik.setText("❌ POKA-YOKE BARİYERİ: HAT HIZLI KİLİTLENDİ");
                    txtKaliteBaslik.setTextColor(Color.parseColor("#C62828"));
                    txtKaliteDetay.setText("Kritik Risk! " + guncelIncelenenParti.getPartiId() + " lotunda ağır metal kontaminasyonu veya ekstrem pH sapması saptandı. Besin tüketimi durduruldu, parti imha havuzuna sevk edildi.");
                    txtKaliteDetay.setTextColor(Color.parseColor("#C62828"));

                    Toast.makeText(getContext(), "Kritik Zayiat Koruması Aktif!", Toast.LENGTH_SHORT).show();
                }
                // 🟨 SENARYO 2: PDF SAYFA 104 - BESİ ORTAMI NEM DÜŞÜŞÜ VE OTONOM REFRESH MÜDAHALESİ
                else if (progressNem < 60) {
                    layoutKaliteSonuc.setBackgroundColor(Color.parseColor("#FFF3E0"));
                    txtKaliteBaslik.setText("⚠️ KRİTİK ALARM: DÜŞÜK RASYON NEMİ");
                    txtKaliteBaslik.setTextColor(Color.parseColor("#E65100"));
                    txtKaliteDetay.setText("Otomasyon Müdahalesi: " + guncelIncelenenParti.getPartiId() + " lotunun nem oranı %" + progressNem + " değerine düştü. Nemlendirme solenoid valfleri %100 yükte açıldı. Besi ortamı hedef aralığa dönene kadar su püskürtme aktiftir.");
                    txtKaliteDetay.setTextColor(Color.parseColor("#E65100"));

                    Toast.makeText(getContext(), "Nemlendirme Valfleri Açıldı!", Toast.LENGTH_SHORT).show();
                }
                // 🟩 SENARYO 3: TAM STABİL ENDÜSTRİYEL AKIŞ
                else {
                    layoutKaliteSonuc.setBackgroundColor(Color.parseColor("#E8F5E9"));
                    txtKaliteBaslik.setText("✓ OTONOM SÜREÇ SÜZGECİ: GÜVENLİ");
                    txtKaliteBaslik.setTextColor(Color.parseColor("#2E7D32"));
                    txtKaliteDetay.setText("Mükemmel! Tüm kimyasal ve biyolojik rasyon parametreleri (" + guncelIncelenenParti.getPartiId() + ") ideal sınırlar içinde. Herhangi bir zayiat veya valf müdahalesine gerek duyulmadı.");
                    txtKaliteDetay.setTextColor(Color.parseColor("#2E7D32"));

                    Toast.makeText(getContext(), "Kalite Süreç Onayı Verildi", Toast.LENGTH_SHORT).show();
                }
            }
        });

        return view;
    }
}