package com.example.kirimdataantaractivityhtp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    ImageView imgLogo;
    EditText edNamaPeserta, edAlamat, edUmur;
    RadioGroup rgJenisKelamin;
    RadioButton rbPria, rbWanita;
    Spinner spinnerAgama;
    CheckBox cbBadminton, cbBerenang;
    Button btKirim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        imgLogo = findViewById(R.id.img_logo);
        edNamaPeserta = findViewById(R.id.ed_nama_peserta);
        edAlamat = findViewById(R.id.ed_alamat);
        edUmur = findViewById(R.id.ed_umur);
        rgJenisKelamin = findViewById(R.id.rg_jenis_kelamin);
        rbPria = findViewById(R.id.rb_pria);
        rbWanita = findViewById(R.id.rb_wanita);
        spinnerAgama = findViewById(R.id.spinner_agama);
        cbBadminton = findViewById(R.id.cb_badminton);
        cbBerenang = findViewById(R.id.cb_berenang);
        btKirim = findViewById(R.id.bt_kirim);

        btKirim.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nama = edNamaPeserta.getText().toString().trim();
                String alamat = edAlamat.getText().toString().trim();
                String umurStr = edUmur.getText().toString().trim();

                if (nama.isEmpty()) {
                    edNamaPeserta.setError("Nama peserta harus diisi");
                    edNamaPeserta.requestFocus();
                    return;
                }

                float umur = 0f;
                if (!umurStr.isEmpty()) {
                    try {
                        umur = Float.parseFloat(umurStr);
                    } catch (NumberFormatException e) {
                        edUmur.setError("Masukkan angka yang valid");
                        edUmur.requestFocus();
                        return;
                    }
                }

                String jk = "-";
                if (rbPria.isChecked()) {
                    jk = "Pria";
                } else if (rbWanita.isChecked()) {
                    jk = "Wanita";
                }

                String agama = spinnerAgama.getSelectedItem().toString();

                StringBuilder hobi = new StringBuilder();
                if (cbBadminton.isChecked()) {
                    hobi.append("Badminton, ");
                }
                if (cbBerenang.isChecked()) {
                    hobi.append("Berenang, ");
                }
                String hasilHobi = hobi.length() > 0 ? hobi.substring(0, hobi.length() - 2) : "-";

                // Mengirim data ke HasilBiodataActivity menggunakan Intent putExtra
                Intent intent = new Intent(MainActivity.this, HasilBiodataActivity.class);
                intent.putExtra("nama", nama);
                intent.putExtra("alamat", alamat);
                intent.putExtra("umur", umur);
                intent.putExtra("jk", jk);
                intent.putExtra("agama", agama);
                intent.putExtra("hobi", hasilHobi);
                startActivity(intent);

                Toast.makeText(MainActivity.this, "Data berhasil dikirim", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
