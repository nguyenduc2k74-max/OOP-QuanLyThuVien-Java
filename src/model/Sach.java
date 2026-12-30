package model;

import exception.DuLieuKhongHopLeException;
import java.time.Year;
import java.util.Objects;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String nhaXuatBan;
    private double donGia;
    private int soLuong;
    private int namXuatBan;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan,
                double donGia, int soLuong, int namXuatBan) {
        setMaSach(maSach);
        setTenSach(tenSach);
        setNhaXuatBan(nhaXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
        setNamXuatBan(namXuatBan);
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Mã sách không được để trống.");
        }
        this.maSach = maSach.trim().toUpperCase();
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        if (tenSach == null || tenSach.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Tên sách không được để trống.");
        }
        this.tenSach = tenSach.trim();
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Nhà xuất bản không được để trống.");
        }
        this.nhaXuatBan = nhaXuatBan.trim();
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        if (donGia < 0) {
            throw new DuLieuKhongHopLeException("Đơn giá không được âm.");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new DuLieuKhongHopLeException("Số lượng phải lớn hơn 0.");
        }
        this.soLuong = soLuong;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan < 1900 || namXuatBan > namHienTai) {
            throw new DuLieuKhongHopLeException(
                    "Năm xuất bản phải nằm trong khoảng 1900 - " + namHienTai + "."
            );
        }
        this.namXuatBan = namXuatBan;
    }

    public abstract String getLoaiSach();

    public abstract String toDataString();

    @Override
    public String toString() {
        return String.format(
                "[%s] Mã: %s | Tên: %s | NXB: %s | Năm: %d | SL: %d | Đơn giá: %.0f | Thành tiền: %.0f",
                getLoaiSach(), maSach, tenSach, nhaXuatBan, namXuatBan, soLuong, donGia, tinhThanhTien()
        );
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sach sach)) return false;
        return Objects.equals(maSach, sach.maSach);
    }

    @Override
    public int hashCode() {
        return Objects.hash(maSach);
    }
}