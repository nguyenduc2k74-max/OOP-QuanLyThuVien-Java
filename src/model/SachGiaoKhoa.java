package model;

import exception.DuLieuKhongHopLeException;

public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    public SachGiaoKhoa() {
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan,
                        double donGia, int soLuong, int namXuatBan, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, donGia, soLuong, namXuatBan);
        setTinhTrang(tinhTrang);
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null || tinhTrang.trim().isEmpty()) {
            throw new DuLieuKhongHopLeException("Tình trạng sách không được để trống.");
        }
        String normalized = tinhTrang.trim();
        if (!normalized.equalsIgnoreCase("Moi") && !normalized.equalsIgnoreCase("Cu")) {
            throw new DuLieuKhongHopLeException("Tình trạng sách giáo khoa chỉ nhận 'Moi' hoặc 'Cu'.");
        }
        this.tinhTrang = normalized.equalsIgnoreCase("Moi") ? "Moi" : "Cu";
    }

    @Override
    public double tinhThanhTien() {
        if ("Moi".equalsIgnoreCase(tinhTrang)) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String getLoaiSach() {
        return "SGK";
    }

    @Override
    public String toDataString() {
        return String.join("|",
                "SGK",
                getMaSach(),
                getTenSach(),
                getNhaXuatBan(),
                String.valueOf(getDonGia()),
                String.valueOf(getSoLuong()),
                String.valueOf(getNamXuatBan()),
                tinhTrang
        );
    }

    @Override
    public String toString() {
        return super.toString() + " | Tình trạng: " + tinhTrang;
    }
}