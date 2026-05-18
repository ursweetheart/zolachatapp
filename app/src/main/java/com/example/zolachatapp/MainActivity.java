package com.example.zolachatapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DatabaseHelper db;
    private ListView lvSach;
    private SachAdapter adapter;
    private List<Sach> sachList;
    private TextView tvTrungBinh;
    private Button btnSapXep;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DatabaseHelper(this);

        // Tạo CSDL và nhập dữ liệu mẫu theo yêu cầu
        // Loại bằng A mod 3 = 64 mod 3 = 1
        if (db.getAllSach().isEmpty()) {
            Sach s1 = new Sach(0, "", "Sách Lập trình Android", 500000, 3, 1);
            Sach s2 = new Sach(0, "", "Sách Cấu trúc dữ liệu", 400000, 2, 1);
            Sach s3 = new Sach(0, "", "Sách Trí tuệ nhân tạo", 800000, 5, 1);
            Sach s4 = new Sach(0, "", "Sách Toán rời rạc", 300000, 1, 1);
            db.addSach(s1);
            db.addSach(s2);
            db.addSach(s3);
            db.addSach(s4);
        }

        lvSach = findViewById(R.id.lvSach);
        tvTrungBinh = findViewById(R.id.tvTrungBinh);
        btnSapXep = findViewById(R.id.btnSapXep);

        loadData();

        registerForContextMenu(lvSach);

        btnSapXep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Sắp xếp giảm dần về tên sách
                Collections.sort(sachList, new Comparator<Sach>() {
                    @Override
                    public int compare(Sach s1, Sach s2) {
                        return s2.getTenSach().compareToIgnoreCase(s1.getTenSach());
                    }
                });
                adapter.notifyDataSetChanged();
            }
        });
    }

    private void loadData() {
        sachList = db.getAllSach();
        adapter = new SachAdapter(this, sachList);
        lvSach.setAdapter(adapter);

        calculateAverage();
    }

    private void calculateAverage() {
        if (sachList.isEmpty()) {
            tvTrungBinh.setText("Trung bình: 0");
            return;
        }
        double sum = 0;
        for (Sach s : sachList) {
            sum += s.tinhThanhTien();
        }
        double avg = sum / sachList.size();
        tvTrungBinh.setText(String.format("Trung bình thành tiền: %.0f", avg));
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        menu.add(0, 1, 0, "Sửa");
        menu.add(0, 2, 0, "Xóa");
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        AdapterView.AdapterContextMenuInfo info = (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();
        Sach selectedSach = sachList.get(info.position);

        if (item.getItemId() == 1) {
            // Sửa
            Intent intent = new Intent(MainActivity.this, EditActivity.class);
            intent.putExtra("sach", selectedSach);
            startActivity(intent);
            return true;
        } else if (item.getItemId() == 2) {
            // Xóa
            db.deleteSach(selectedSach.getId());
            loadData();
            return true;
        }
        return super.onContextItemSelected(item);
    }
}
