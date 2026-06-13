package com.example.teknodongu.ui;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.teknodongu.R;
import com.example.teknodongu.network.SensorServisi;
import java.util.Locale;

public class DashboardFragment extends Fragment {


    private EditText edtPlanOdaNo, edtAtikMiktari;
    private CheckBox cbGorevBesleme, cbGorevHasat;
    private Button btnGorevAta, btnHesaplaKutle, btnSimuleNormal, btnSimuleKritik;
    private LinearLayout layoutVardiyaAlert, room1;
    private TextView txtVardiyaStatusTitle, txtVardiyaStatusDesc, txtOutLarva, txtOutGubre, txtOda1Veri;
    private View ledOda1;

    private SensorServisi sensorServisi;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);


        edtPlanOdaNo = view.findViewById(R.id.edtPlanOdaNo);
        edtAtikMiktari = view.findViewById(R.id.edtAtikMiktari);
        cbGorevBesleme = view.findViewById(R.id.cbGorevBesleme);
        cbGorevHasat = view.findViewById(R.id.cbGorevHasat);
        btnGorevAta = view.findViewById(R.id.btnGorevAta);
        btnHesaplaKutle = view.findViewById(R.id.btnHesaplaKutle);
        btnSimuleNormal = view.findViewById(R.id.btnSimuleNormal);
        btnSimuleKritik = view.findViewById(R.id.btnSimuleKritik);
        layoutVardiyaAlert = view.findViewById(R.id.layoutVardiyaAlert);
        room1 = view.findViewById(R.id.room1);
        txtVardiyaStatusTitle = view.findViewById(R.id.txtVardiyaStatusTitle);
        txtVardiyaStatusDesc = view.findViewById(R.id.txtVardiyaStatusDesc);
        txtOutLarva = view.findViewById(R.id.txtOutLarva);
        txtOutGubre = view.findViewById(R.id.txtOutGubre);
        txtOda1Veri = view.findViewById(R.id.txtOda1Veri);
        ledOda1 = view.findViewById(R.id.ledOda1);

        sensorServisi = new SensorServisi();


        btnGorevAta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String odaNo = edtPlanOdaNo.getText().toString().trim();
                if(odaNo.isEmpty()){
                    Toast.makeText(getContext(), "Lütfen geçerli bir hat girin!", Toast.LENGTH_SHORT).show();
                    return;
                }


                if(cbGorevBesleme.isChecked() && cbGorevHasat.isChecked()){
                    layoutVardiyaAlert.setBackgroundColor(Color.parseColor("#FFEBEE"));
                    txtVardiyaStatusTitle.setText("⚠️ VARDİYA ÇAKIŞMA RİSKİ: BLOKE EDİLDİ");
                    txtVardiyaStatusTitle.setTextColor(Color.parseColor("#C62828"));
                    txtVardiyaStatusDesc.setText("Hata! Oda " + odaNo + " için aynı vardiyaya hem besleme hem hasat atanamaz. İş gücü akış testi reddedildi.");
                    txtVardiyaStatusDesc.setTextColor(Color.parseColor("#C62828"));
                } else {
                    layoutVardiyaAlert.setBackgroundColor(Color.parseColor("#E8F5E9"));
                    txtVardiyaStatusTitle.setText("✓ VARDİYA AKIŞI ONAYLANDI");
                    txtVardiyaStatusTitle.setTextColor(Color.parseColor("#2E7D32"));
                    txtVardiyaStatusDesc.setText("Oda " + odaNo + " için görev optimizasyonu sağlandı. Sorumlu personel paneline işlendi.");
                    txtVardiyaStatusDesc.setTextColor(Color.parseColor("#2E7D32"));
                }
            }
        });


        btnHesaplaKutle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String inputStr = edtAtikMiktari.getText().toString().trim();
                if(!inputStr.isEmpty()){
                    double girenAtik = Double.parseDouble(inputStr);
                    txtOutLarva.setText(String.format(Locale.getDefault(), "%,.0f kg", girenAtik * 0.25));
                    txtOutGubre.setText(String.format(Locale.getDefault(), "%,.0f kg", girenAtik * 0.40));
                    Toast.makeText(getContext(), "Kütle Dengesi Güncellendi!", Toast.LENGTH_SHORT).show();
                }
            }
        });


        btnSimuleKritik.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double anomali = sensorServisi.getAnomaliSicaklik();
                txtOda1Veri.setText(String.format(Locale.getDefault(), "%.1f °C (TEHLİKE) | %%52 Nem\nHasat: RİSK ALTINDA", anomali));
                room1.setBackgroundColor(Color.parseColor("#FFEBEE"));
                ledOda1.setBackgroundColor(Color.parseColor("#F44336"));
                Toast.makeText(getContext(), "Sıcaklık Sapma Uyarısı! Otonom Fan Kademesi Arttırıldı.", Toast.LENGTH_LONG).show();
            }
        });

        btnSimuleNormal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtOda1Veri.setText(String.format(Locale.getDefault(), "%.1f °C | %%65 Nem\nHasat: 4 Gün Kaldı", sensorServisi.getIdealSicaklik()));
                room1.setBackgroundColor(Color.WHITE);
                ledOda1.setBackgroundColor(Color.parseColor("#4CAF50"));
            }
        });

        return view;
    }
}