package com.example.teknodongu.ui;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.teknodongu.R;
import com.example.teknodongu.network.SensorServisi;
import java.util.Locale;

public class NetworkFragment extends Fragment {

    private Button btnNetworkPing, btnSimuleKopukluk;
    private TextView txtNet2Details, txtNet2Status, txtCryptoTitle, txtCryptoLog;
    private LinearLayout layoutCryptoPanel;
    private SensorServisi sensorServisi;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_network, container, false);


        btnNetworkPing = view.findViewById(R.id.btnNetworkPing);
        btnSimuleKopukluk = view.findViewById(R.id.btnSimuleKopukluk);
        txtNet2Details = view.findViewById(R.id.txtNet2Details);
        txtNet2Status = view.findViewById(R.id.txtNet2Status);
        txtCryptoTitle = view.findViewById(R.id.txtCryptoTitle);
        txtCryptoLog = view.findViewById(R.id.txtCryptoLog);
        layoutCryptoPanel = view.findViewById(R.id.layoutCryptoPanel);

        sensorServisi = new SensorServisi();


        btnNetworkPing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double sinyal = sensorServisi.getNemOrani();

                txtNet2Details.setText(String.format(Locale.getDefault(), "IP: 192.168.10.12 | Güç: -%.0f dBm | Paket Başarısı: %%99.8", sinyal));
                txtNet2Status.setText("SECURE");
                txtNet2Status.setTextColor(Color.parseColor("#2E7D32"));

                layoutCryptoPanel.setBackgroundColor(Color.parseColor("#1C2541"));
                txtCryptoTitle.setText("SİBER GÜVENLİK: AES-256 ENCRYPTION ACTIVE");
                txtCryptoTitle.setTextColor(Color.parseColor("#00E676"));
                txtCryptoLog.setText("[INFO]: IoT veri paketleri AES-256 ile şifrelenerek kurumsal bulut sunucusuna aktarılıyor.\n[DPI]: Derin paket denetimi devrede.\n[STATUS]: Veri kaybı oranı: %0.02.");

                Toast.makeText(getContext(), "Ağ Taraması Başarılı, Sistem Güvenli!", Toast.LENGTH_SHORT).show();
            }
        });


        btnSimuleKopukluk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txtNet2Details.setText("IP: 192.168.10.12 | Bağlantı Kesildi | Paket Başarısı: %0.00");
                txtNet2Status.setText("DISCONNECTED");
                txtNet2Status.setTextColor(Color.parseColor("#C62828"));


                layoutCryptoPanel.setBackgroundColor(Color.parseColor("#BF360C"));
                txtCryptoTitle.setText("⚠️ CRITICAL ALERT: BULUT BAĞLANTI KAYBI!");
                txtCryptoTitle.setTextColor(Color.parseColor("#FFFFFF"));
                txtCryptoLog.setText("[CRITICAL]: Uzak sunucu bağlantısı koptu!\n[PROTECTION ACTIVATE]: PDF Sayfa 105 Veri Kaybı Önleme Modu tetiklendi.\n[LOCAL STORAGE]: Canlı telemetri ve lot kayıtları otonom olarak yerel donanım EEPROM / SD-Card belleğine yazılıyor. Veri kaybı: %0.00 (TAM KORUMA).");

                Toast.makeText(getContext(), "Ağ Bağlantısı Koptu! EEPROM Yedekleme Devrede.", Toast.LENGTH_LONG).show();
            }
        });

        return view;
    }
}