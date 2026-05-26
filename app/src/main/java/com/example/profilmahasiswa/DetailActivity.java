package com.example.profilmahasiswa;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private TextView tvHasilNama, tvHasilNim;
    private Button btnHubungi, btnLokasiMaps, btnKembali, btnWhatsApp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Menghubungkan ID
        tvHasilNama = findViewById(R.id.tvHasilNama);
        tvHasilNim = findViewById(R.id.tvHasilNim);
        btnHubungi = findViewById(R.id.btnHubungi);
        btnLokasiMaps = findViewById(R.id.btnLokasiMaps);
        btnKembali = findViewById(R.id.btnKembali);

        // Mengambil data Explicit Intent dari MainActivity
        String nama = getIntent().getStringExtra("EXTRA_NAMA");
        String nim = getIntent().getStringExtra("EXTRA_NIM");

        // Menampilkan data ke TextView
        if (nama != null && nim != null) {
            tvHasilNama.setText(nama);
            tvHasilNim.setText(nim);
        }

        // Implicit Intent 1: Membuka Aplikasi Telepon (ACTION_DIAL)
        btnHubungi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intentDial = new Intent(Intent.ACTION_DIAL);
                intentDial.setData(Uri.parse("tel:081234567890")); // Contoh nomor dummy mahasiswa
                startActivity(intentDial);
            }
        });

        // Implicit Intent 2: Membuka Google Maps (ACTION_VIEW)
        btnLokasiMaps.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intentMaps = new Intent(Intent.ACTION_VIEW);
                // Menampilkan koordinat spesifik (contoh: Politeknik Negeri Manado / Area umum)
                intentMaps.setData(Uri.parse("geo:1.5332,124.9080?q=Politeknik+Negeri+Manado"));
                startActivity(intentMaps);
            }
        });

        // Tombol Kembali untuk menutup DetailActivity dan kembali ke MainActivity
        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish(); // Mengakhiri activity saat ini
            }
        });

        btnWhatsApp = findViewById(R.id.btnWhatsApp);

        btnWhatsApp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Ambil nama dari intent sebelumnya untuk pesan otomatis yang personal
                String namaMahasiswa = getIntent().getStringExtra("EXTRA_NAMA");

                // Format: Nomor HP diawali kode negara (62), bukan 0
                String nomorTelepon = "6281234567890";
                String isiPesan = "Halo, saya " + namaMahasiswa + ". Saya ingin menghubungi Anda terkait profil mahasiswa.";

                // Gunakan Uri.parse dengan format link wa.me
                // Uri.encode berfungsi agar spasi dan karakter khusus tidak menyebabkan error
                String urlwa = "https://wa.me/" + nomorTelepon + "?text=" + Uri.encode(isiPesan);

                // Memulai Implicit Intent ACTION_VIEW
                Intent intentWA = new Intent(Intent.ACTION_VIEW);
                intentWA.setData(Uri.parse(urlwa));
                startActivity(intentWA);
            }
        });
    }
}