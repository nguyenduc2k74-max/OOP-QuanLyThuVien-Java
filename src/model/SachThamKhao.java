package model;

import exception.DuLieuKhongHopLeException;

public class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao() {
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan,
                        double donGia, int soLuong, int namXuatBan, double thue) {
        super(maSach, tenSach, nhaXuatBan, donGia, soLuong, namXuatBan);
        setThue(thue);
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        if (thue < 0) {
            throw new DuLieuKhongHopLeException("Thuế không được âm.");
        }
        this.thue = thue > 1 ? thue / 100.0 : thue;
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() * (1 + thue);
    }

    @Override
    public String getLoaiSach() {
        return "STK";
    }

    @Override
    public String toDataString() {
        return String.join("|",
                "STK",
                getMaSach(),
                getTenSach(),
                getNhaXuatBan(),
                String.valueOf(getDonGia()),
                String.valueOf(getSoLuong()),
                String.valueOf(getNamXuatBan()),
                String.valueOf(thue)
        );
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Thuế: %.1f%%", thue * 100);
    }
}