package com.ptit.model;

public class Sach {
    private String maSach;
    private String tenSach;
    private String theLoai;
    private double giaBan;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String theLoai, double giaBan) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setTheLoai(theLoai);
        setGiaBan(giaBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã sách không được để trống!");
        }
        this.maSach = maSach.trim();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên sách không được để trống!");
        }
        this.tenSach = tenSach.trim();
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        if (theLoai == null || theLoai.trim().isEmpty()) {
            throw new IllegalArgumentException("Thể loại không được để trống!");
        }
        this.theLoai = theLoai.trim();
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setGiaBan(double giaBan) {
        if (giaBan < 0) {
            throw new IllegalArgumentException("Giá bán không được là số âm!");
        }
        this.giaBan = giaBan;
    }

    public double getGiaSauKhuyenMai(double phanTramKhuyenMai) {
        if (phanTramKhuyenMai < 0 || phanTramKhuyenMai > 100) {
            throw new IllegalArgumentException("Phần trăm khuyến mãi phải từ 0 đến 100!");
        }
        return this.giaBan * (1 - phanTramKhuyenMai / 100.0);
    }

    @Override
    public String toString() {
        return "Sach{" +
                "maSach='" + maSach + '\'' +
                ", tenSach='" + tenSach + '\'' +
                ", theLoai='" + theLoai + '\'' +
                ", giaBan=" + giaBan +
                '}';
    }
}
