package com.example.zolachatapp;

import java.io.Serializable;

public class Sach implements Serializable {
    private int id;
    private String maSach;
    private String tenSach;
    private float giaBan;
    private int soLuong;
    private int loai;

    public Sach() {}

    public Sach(int id, String maSach, String tenSach, float giaBan, int soLuong, int loai) {
        this.id = id;
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.giaBan = giaBan;
        this.soLuong = soLuong;
        this.loai = loai;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) { this.tenSach = tenSach; }

    public float getGiaBan() { return giaBan; }
    public void setGiaBan(float giaBan) { this.giaBan = giaBan; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public int getLoai() { return loai; }
    public void setLoai(int loai) { this.loai = loai; }

    public double tinhThanhTien() {
        if (loai == 0) return giaBan * soLuong;
        if (loai == 1) return giaBan * soLuong * 0.95;
        if (loai == 2) return giaBan * soLuong * 0.90;
        return 0;
    }
}
