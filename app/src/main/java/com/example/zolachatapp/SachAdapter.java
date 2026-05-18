package com.example.zolachatapp;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class SachAdapter extends BaseAdapter {
    private Context context;
    private List<Sach> sachList;

    public SachAdapter(Context context, List<Sach> sachList) {
        this.context = context;
        this.sachList = sachList;
    }

    @Override
    public int getCount() { return sachList.size(); }

    @Override
    public Object getItem(int position) { return sachList.get(position); }

    @Override
    public long getItemId(int position) { return sachList.get(position).getId(); }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_sach, parent, false);
        }

        TextView tvMaSach = convertView.findViewById(R.id.tvMaSach);
        TextView tvTenSach = convertView.findViewById(R.id.tvTenSach);
        TextView tvThanhTien = convertView.findViewById(R.id.tvThanhTien);

        Sach sach = sachList.get(position);
        tvMaSach.setText("Mã: " + sach.getMaSach());
        tvTenSach.setText("Tên sách: " + sach.getTenSach());

        double thanhTien = sach.tinhThanhTien();
        tvThanhTien.setText(String.format("Thành tiền: %.0f", thanhTien));

        // Sách có thành tiền > 1.000.000 hiển thị màu đỏ (màu khác)
        if (thanhTien > 1000000) {
            tvThanhTien.setTextColor(Color.RED);
        } else {
            tvThanhTien.setTextColor(Color.BLACK);
        }

        return convertView;
    }
}
