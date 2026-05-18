package com.example.zolachatapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditActivity extends AppCompatActivity {

    private EditText etTenSach, etGiaBan, etSoLuong;
    private Button btnSua, btnQuayVe;
    private DatabaseHelper db;
    private Sach currentSach;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit);

        db = new DatabaseHelper(this);

        etTenSach = findViewById(R.id.etTenSach);
        etGiaBan = findViewById(R.id.etGiaBan);
        etSoLuong = findViewById(R.id.etSoLuong);
        btnSua = findViewById(R.id.btnSua);
        btnQuayVe = findViewById(R.id.btnQuayVe);

        currentSach = (Sach) getIntent().getSerializableExtra("sach");

        if (currentSach != null) {
            etTenSach.setText(currentSach.getTenSach());
            etGiaBan.setText(String.valueOf(currentSach.getGiaBan()));
            etSoLuong.setText(String.valueOf(currentSach.getSoLuong()));
        }

        btnSua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String ten = etTenSach.getText().toString().trim();
                String giaStr = etGiaBan.getText().toString().trim();
                String slStr = etSoLuong.getText().toString().trim();

                if (ten.isEmpty() || giaStr.isEmpty() || slStr.isEmpty()) {
                    Toast.makeText(EditActivity.this, "Vui lòng nhập đủ thông tin", Toast.LENGTH_SHORT).show();
                    return;
                }

                currentSach.setTenSach(ten);
                currentSach.setGiaBan(Float.parseFloat(giaStr));
                currentSach.setSoLuong(Integer.parseInt(slStr));

                db.updateSach(currentSach);
                Toast.makeText(EditActivity.this, "Sửa thành công", Toast.LENGTH_SHORT).show();
                finish(); // Ghi dữ liệu vào SQLite và quay về
            }
        });

        btnQuayVe.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Nút quay về để quay về màn hình chính
            }
        });
    }
}
