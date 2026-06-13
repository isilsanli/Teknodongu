package com.example.teknodongu.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import com.example.teknodongu.R;
import com.example.teknodongu.model.LarvaPartisi;

public class UretimFragment extends Fragment {

    private EditText edtLotId, edtOdaNo;
    private Button btnLotEkle;
    private CardView cardDinamikLot;
    private TextView txtDinamikLotId, txtDinamikOdaNo;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_uretim, container, false);

        edtLotId = view.findViewById(R.id.edtLotId);
        edtOdaNo = view.findViewById(R.id.edtOdaNo);
        btnLotEkle = view.findViewById(R.id.btnLotEkle);
        cardDinamikLot = view.findViewById(R.id.cardDinamikLot);
        txtDinamikLotId = view.findViewById(R.id.txtDinamikLotId);
        txtDinamikOdaNo = view.findViewById(R.id.txtDinamikOdaNo);


        if (!MainActivity.uretilenLotlar.isEmpty()) {
            // En son eklenen lotu hafızadan çekip ekrana basıyoruz
            LarvaPartisi sonParti = MainActivity.uretilenLotlar.get(MainActivity.uretilenLotlar.size() - 1);
            txtDinamikLotId.setText(sonParti.getPartiId());
            txtDinamikOdaNo.setText("Lokasyon: Oda " + sonParti.getOdaNo() + " | Durum: Otonom Takipte");
            cardDinamikLot.setVisibility(View.VISIBLE);
        }


        btnLotEkle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String lotId = edtLotId.getText().toString().trim();
                String odaStr = edtOdaNo.getText().toString().trim();

                if (lotId.isEmpty() || odaStr.isEmpty()) {
                    Toast.makeText(getContext(), "Lütfen tüm endüstriyel alanları doldurun!", Toast.LENGTH_SHORT).show();
                } else {
                    int odaNo = Integer.parseInt(odaStr);


                    LarvaPartisi yeniParti = new LarvaPartisi(lotId, odaNo, "Ön İşlem");


                    MainActivity.uretilenLotlar.add(yeniParti);


                    txtDinamikLotId.setText(yeniParti.getPartiId());
                    txtDinamikOdaNo.setText("Lokasyon: Oda " + yeniParti.getOdaNo() + " | Durum: Otonom Takipte");
                    cardDinamikLot.setVisibility(View.VISIBLE);


                    edtLotId.setText("");
                    edtOdaNo.setText("");

                    Toast.makeText(getContext(), lotId + " Tesis Veritabanına Sabitlendi!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        return view;
    }
}