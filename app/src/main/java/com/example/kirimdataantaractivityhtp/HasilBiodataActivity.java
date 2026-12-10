package com.example.kirimdataantaractivityhtp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class HasilBiodataActivity extends AppCompatActivity {

    EditText edHasilNama, edHasilAlamat, edHasilUmur, edHasilJk, edHasilAgama, edHasilHobi;
    Button btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil_biodata);

        edHasilNama = findViewById(R.id.ed_hasil_nama);
        edHasilAlamat = findViewById(R.id.ed_hasil_alamat);
        edHasilUmur = findViewById(R.id.ed_hasil_umur);
        edHasilJk = findViewById(R.id.ed_hasil_jk);
        edHasilAgama = findViewById(R.id.ed_hasil_agama);
        edHasilHobi = findViewById(R.id.ed_hasil_hobi);
        btnKembali = findViewById(R.id.btn_kembali);

        // Mengambil data yang dikirim dari MainActivity menggunakan getIntent()
        Intent x = getIntent();
        String vNama = x.getStringExtra("nama");
        String vAlamat = x.getStringExtra("alamat");
        float vUmur = x.getFloatExtra("umur", 0f);
        String vJk = x.getStringExtra("jk");
        String vAgama = x.getStringExtra("agama");
        String vHobi = x.getStringExtra("hobi");

        // Menampilkan nilai ke masing-masing EditText
        edHasilNama.setText(vNama);
        edHasilAlamat.setText(vAlamat);
        edHasilUmur.setText(String.valueOf(vUmur) + " Tahun");
        edHasilJk.setText(vJk);
        edHasilAgama.setText(vAgama);
        edHasilHobi.setText(vHobi);

        btnKembali.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
