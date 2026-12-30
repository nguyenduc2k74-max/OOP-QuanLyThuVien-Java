package io;

import exception.DuLieuKhongHopLeException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import model.Sach;
import model.SachGiaoKhoa;
import model.SachThamKhao;

public class FileSachManager {
    private final String filePath;

    public FileSachManager(String filePath) {
        this.filePath = filePath;
    }

    public void ghiFile(List<Sach> danhSach) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (Sach s : danhSach) {
                bw.write(s.toDataString());
                bw.newLine();
            }
        }
    }

    public List<Sach> docVaKiemTraFile() throws IOException {
        List<Sach> ketQua = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IOException("Không tìm thấy file: " + filePath);
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            int dong = 0;
            while ((line = br.readLine()) != null) {
                dong++;
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\|");
                if (parts.length != 8) {
                    System.out.println("[Cảnh báo] Dòng " + dong + " sai định dạng cột -> Bỏ qua.");
                    continue;
                }

                try {
                    String loai = parts[0].trim();
                    String ma = parts[1].trim();
                    String ten = parts[2].trim();
                    String nxb = parts[3].trim();
                    double donGia = Double.parseDouble(parts[4].trim());
                    int soLuong = Integer.parseInt(parts[5].trim());
                    int namXB = Integer.parseInt(parts[6].trim());

                    if ("SGK".equalsIgnoreCase(loai)) {
                        String tinhTrang = parts[7].trim();
                        ketQua.add(new SachGiaoKhoa(ma, ten, nxb, donGia, soLuong, namXB, tinhTrang));
                    } else if ("STK".equalsIgnoreCase(loai)) {
                        double thue = Double.parseDouble(parts[7].trim());
                        ketQua.add(new SachThamKhao(ma, ten, nxb, donGia, soLuong, namXB, thue));
                    } else {
                        System.out.println("[Cảnh báo] Dòng " + dong + " loại sách không hợp lệ -> Bỏ qua.");
                    }
                } catch (NumberFormatException | DuLieuKhongHopLeException e) {
                    System.out.println("[Cảnh báo] Dòng " + dong + " lỗi dữ liệu (" + e.getMessage() + ") -> Bỏ qua.");
                }
            }
        }
        return ketQua;
    }
}