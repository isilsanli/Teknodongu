package com.example.teknodongu.ui;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;

import com.example.teknodongu.R;
import com.example.teknodongu.model.LarvaPartisi;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private CardView cardLogin;
    private RelativeLayout layoutMainApp;
    private EditText edtEmail, edtPassword;
    private Button btnLogin, btnRegister;
    private BottomNavigationView bottomNavigation;

    private String kayitliEmail = "admin@teknodongu.com";
    private String kayitliSifre = "123456";


    public static ArrayList<LarvaPartisi> uretilenLotlar = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cardLogin = findViewById(R.id.cardLogin);
        layoutMainApp = findViewById(R.id.layoutMainApp);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        bottomNavigation = findViewById(R.id.bottom_navigation);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = edtEmail.getText().toString().trim();
                String sifre = edtPassword.getText().toString().trim();
                if (email.isEmpty() || sifre.length() < 6) {
                    Toast.makeText(MainActivity.this, "Geçerli bir e-posta ve en az 6 haneli şifre giriniz!", Toast.LENGTH_SHORT).show();
                } else {
                    kayitliEmail = email;
                    kayitliSifre = sifre;
                    Toast.makeText(MainActivity.this, "Yeni Personel Kaydı Başarılı!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = edtEmail.getText().toString().trim();
                String sifre = edtPassword.getText().toString().trim();
                if (email.equals(kayitliEmail) && sifre.equals(kayitliSifre)) {
                    cardLogin.setVisibility(View.GONE);
                    layoutMainApp.setVisibility(View.VISIBLE);
                    loadFragment(new DashboardFragment());
                } else {
                    Toast.makeText(MainActivity.this, "Hatalı Kimlik Bilgisi! Giriş Reddedildi.", Toast.LENGTH_SHORT).show();
                }
            }
        });

        bottomNavigation.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment secilenFragment = null;
                int id = item.getItemId();

                if (id == R.id.nav_dashboard) {
                    secilenFragment = new DashboardFragment();
                } else if (id == R.id.nav_uretim) {
                    secilenFragment = new UretimFragment();
                } else if (id == R.id.nav_kalite) {
                    secilenFragment = new KaliteFragment();
                } else if (id == R.id.nav_network) {
                    secilenFragment = new NetworkFragment();
                }
                return loadFragment(secilenFragment);
            }
        });
    }

    private boolean loadFragment(Fragment fragment) {
        if (fragment != null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
            return true;
        }
        return false;
    }
}