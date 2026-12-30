package service;

import exception.DuLieuKhongHopLeException;
import exception.KhongTimThaySachException;
import java.util.ArrayList;
import java.util.List;
import model.Sach;
import model.SachGiaoKhoa;
import model.SachThamKhao;

public class DSSach {
    private final ArrayList<Sach> danhSach = new ArrayList<>();

    public ArrayList<Sach> getDanhSach() {
        return danhSach;
    }

    public void themSach(Sach sach) {
        if (sach == null) {
            throw new DuLieuKhongHopLeException("Đối tượng sách không được null.");
        }
        if (tonTaiMa(sach.getMaSach())) {
            throw new DuLieuKhongHopLeException("Mã sách đã tồn tại: " + sach.getMaSach());
        }
        danhSach.add(sach);
    }

    public boolean tonTaiMa(String maSach) {
        if (maSach == null) return false;
        String target = maSach.trim().toUpperCase();
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(target)) {
                return true;
            }
        }
        return false;
    }

    public Sach timKiemTheoMa(String maSach) throws KhongTimThaySachException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new KhongTimThaySachException("Mã sách tìm kiếm không hợp lệ.");
        }
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return s;
            }
        }
        throw new KhongTimThaySachException("Không tìm thấy sách có mã: " + maSach);
    }

    public List<Sach> timKiemTheoTen(String tuKhoa) {
        List<Sach> ketQua = new ArrayList<>();
        if (tuKhoa == null) return ketQua;
        String lower = tuKhoa.trim().toLowerCase();
        for (Sach s : danhSach) {
            if (s.getTenSach().toLowerCase().contains(lower)) {
                ketQua.add(s);
            }
        }
        return ketQua;
    }

    public void suaSach(String maSach, String tenMoi, String nxbMoi,
                        double donGiaMoi, int soLuongMoi, int namMoi)
            throws KhongTimThaySachException {
        Sach s = timKiemTheoMa(maSach);
        s.setTenSach(tenMoi);
        s.setNhaXuatBan(nxbMoi);
        s.setDonGia(donGiaMoi);
        s.setSoLuong(soLuongMoi);
        s.setNamXuatBan(namMoi);
    }

    public void xoaSach(String maSach) throws KhongTimThaySachException {
        Sach s = timKiemTheoMa(maSach);
        danhSach.remove(s);
    }

    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách sách đang trống.");
            return;
        }
        for (int i = 0; i < danhSach.size(); i++) {
            System.out.println((i + 1) + ". " + danhSach.get(i));
        }
    }

    public double tinhTongTienSGK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienSTK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienTatCa() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public double tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        return dem == 0 ? 0 : tongDonGia / dem;
    }

    public List<SachGiaoKhoa> laySGKTheoNXB(String nxb) {
        List<SachGiaoKhoa> ketQua = new ArrayList<>();
        if (nxb == null) return ketQua;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa sgk && sgk.getNhaXuatBan().equalsIgnoreCase(nxb.trim())) {
                ketQua.add(sgk);
            }
        }
        return ketQua;
    }

    public void replaceAll(List<Sach> duLieuMoi) {
        danhSach.clear();
        for (Sach s : duLieuMoi) {
            themSach(s);
        }
    }
}