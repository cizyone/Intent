package com.example.profilmahasiswa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Deklarasi komponen
    private EditText edtNama, edtNim;
    private Button btnKirimData;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Menghubungkan variabel dengan ID di XML
        edtNama = findViewById(R.id.edtNama);
        edtNim = findViewById(R.id.edtNim);
        btnKirimData = findViewById(R.id.btnKirimData);

        // Memberikan aksi saat tombol diklik
        btnKirimData.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Mengambil nilai dari EditText
                String nama = edtNama.getText().toString();
                String nim = edtNim.getText().toString();

                // Validasi jika inputan kosong
                if (nama.isEmpty()) {
                    edtNama.setError("Nama tidak boleh kosong!");
                    return;
                }
                if (nim.isEmpty()) {
                    edtNim.setError("NIM tidak boleh kosong!");
                    return;
                }

                // Explicit Intent untuk pindah Activity dan mengirim data
                Intent intent = new Intent(MainActivity.this, DetailActivity.class);
                intent.putExtra("EXTRA_NAMA", nama);
                intent.putExtra("EXTRA_NIM", nim);
                startActivity(intent);
            }
        });
    }
}