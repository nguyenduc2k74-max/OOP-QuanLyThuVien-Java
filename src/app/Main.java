package app;

import exception.DuLieuKhongHopLeException;
import exception.KhongTimThaySachException;
import io.FileSachManager;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import model.Sach;
import model.SachGiaoKhoa;
import model.SachThamKhao;
import service.DSSach;

public class Main {
    private static final String FILE_NAME = "SACH.TXT";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach dsSach = new DSSach();
        FileSachManager fileManager = new FileSachManager(FILE_NAME);

        napDuLieuMau(dsSach);

        int chon;
        do {
            inMenu();
            chon = nhapInt(sc, "Chọn chức năng: ");

            try {
                switch (chon) {
                    case 1 -> themSachTuBanPhim(sc, dsSach);
                    case 2 -> suaSachTuBanPhim(sc, dsSach);
                    case 3 -> {
                        String ma = nhapChuoi(sc, "Nhập mã sách cần xóa: ");
                        dsSach.xoaSach(ma);
                        System.out.println("Đã xóa thành công.");
                    }
                    case 4 -> {
                        System.out.println("1. Tìm theo mã | 2. Tìm theo tên");
                        int kieu = nhapInt(sc, "Chọn: ");
                        if (kieu == 1) {
                            String ma = nhapChuoi(sc, "Nhập mã sách: ");
                            System.out.println(dsSach.timKiemTheoMa(ma));
                        } else {
                            String ten = nhapChuoi(sc, "Nhập từ khóa tên sách: ");
                            List<Sach> kq = dsSach.timKiemTheoTen(ten);
                            if (kq.isEmpty()) System.out.println("Không có sách phù hợp.");
                            else kq.forEach(System.out::println);
                        }
                    }
                    case 5 -> dsSach.hienThiTatCa();
                    case 6 -> {
                        System.out.printf("Tổng tiền SGK: %.0f%n", dsSach.tinhTongTienSGK());
                        System.out.printf("Tổng tiền STK: %.0f%n", dsSach.tinhTongTienSTK());
                        System.out.printf("Tổng tiền tất cả sách: %.0f%n", dsSach.tinhTongTienTatCa());
                        System.out.printf("Trung bình đơn giá STK: %.2f%n", dsSach.tinhTrungBinhDonGiaSTK());
                    }
                    case 7 -> {
                        String nxb = nhapChuoi(sc, "Nhập tên NXB cần lọc SGK: ");
                        List<SachGiaoKhoa> list = dsSach.laySGKTheoNXB(nxb);
                        if (list.isEmpty()) System.out.println("Không có SGK thuộc NXB này.");
                        else list.forEach(System.out::println);
                    }
                    case 8 -> {
                        fileManager.ghiFile(dsSach.getDanhSach());
                        System.out.println("Đã ghi dữ liệu ra file " + FILE_NAME);
                    }
                    case 9 -> {
                        List<Sach> duLieuDoc = fileManager.docVaKiemTraFile();
                        dsSach.replaceAll(duLieuDoc);
                        System.out.println("Đã đọc và kiểm tra xong. Số sách hợp lệ: " + duLieuDoc.size());
                    }
                    case 0 -> System.out.println("Thoát chương trình.");
                    default -> System.out.println("Lựa chọn không hợp lệ.");
                }
            } catch (KhongTimThaySachException | DuLieuKhongHopLeException | IOException e) {
                System.out.println("Lỗi: " + e.getMessage());
            }
        } while (chon != 0);

        sc.close();
    }

    private static void inMenu() {
        System.out.println("\n===== QUẢN LÝ THƯ VIỆN (OOP) =====");
        System.out.println("1. Thêm sách (SGK / STK)");
        System.out.println("2. Sửa thông tin sách theo mã");
        System.out.println("3. Xóa sách theo mã");
        System.out.println("4. Tìm kiếm sách");
        System.out.println("5. Hiển thị danh sách sách");
        System.out.println("6. Thống kê tổng tiền & TB đơn giá STK");
        System.out.println("7. Xuất SGK theo Nhà xuất bản");
        System.out.println("8. Ghi dữ liệu ra file SACH.TXT");
        System.out.println("9. Đọc & kiểm tra dữ liệu từ SACH.TXT");
        System.out.println("0. Thoát");
    }

    private static void napDuLieuMau(DSSach dsSach) {
        dsSach.themSach(new SachGiaoKhoa("SGK01", "Toán 12", "GDVN", 25000, 10, 2024, "Moi"));
        dsSach.themSach(new SachGiaoKhoa("SGK02", "Vật Lý 11", "GDVN", 22000, 5, 2021, "Cu"));
        dsSach.themSach(new SachThamKhao("STK01", "Lập trình Java", "Thanh Nien", 120000, 4, 2025, 0.08));
        dsSach.themSach(new SachThamKhao("STK02", "Cấu trúc dữ liệu", "Khoa Hoc", 150000, 2, 2024, 0.1));
    }

    private static void themSachTuBanPhim(Scanner sc, DSSach dsSach) {
        System.out.println("Chọn loại sách: 1. Sách giáo khoa | 2. Sách tham khảo");
        int loai = nhapInt(sc, "Loại: ");
        String ma = nhapChuoi(sc, "Mã sách: ");
        String ten = nhapChuoi(sc, "Tên sách: ");
        String nxb = nhapChuoi(sc, "Nhà xuất bản: ");
        double donGia = nhapDouble(sc, "Đơn giá: ");
        int soLuong = nhapInt(sc, "Số lượng: ");
        int namXB = nhapInt(sc, "Năm xuất bản: ");

        if (loai == 1) {
            String tinhTrang = nhapChuoi(sc, "Tình trạng (Moi/Cu): ");
            dsSach.themSach(new SachGiaoKhoa(ma, ten, nxb, donGia, soLuong, namXB, tinhTrang));
        } else if (loai == 2) {
            double thue = nhapDouble(sc, "Thuế (VD: 0.08 hoặc 8): ");
            dsSach.themSach(new SachThamKhao(ma, ten, nxb, donGia, soLuong, namXB, thue));
        } else {
            throw new DuLieuKhongHopLeException("Loại sách không hợp lệ.");
        }
        System.out.println("Thêm sách thành công.");
    }

    private static void suaSachTuBanPhim(Scanner sc, DSSach dsSach) throws KhongTimThaySachException {
        String ma = nhapChuoi(sc, "Nhập mã sách cần sửa: ");
        String ten = nhapChuoi(sc, "Tên sách mới: ");
        String nxb = nhapChuoi(sc, "NXB mới: ");
        double donGia = nhapDouble(sc, "Đơn giá mới: ");
        int soLuong = nhapInt(sc, "Số lượng mới: ");
        int namXB = nhapInt(sc, "Năm xuất bản mới: ");
        dsSach.suaSach(ma, ten, nxb, donGia, soLuong, namXB);
        System.out.println("Cập nhật sách thành công.");
    }

    private static String nhapChuoi(Scanner sc, String label) {
        System.out.print(label);
        return sc.nextLine();
    }

    private static int nhapInt(Scanner sc, String label) {
        while (true) {
            try {
                System.out.print(label);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số nguyên hợp lệ.");
            }
        }
    }

    private static double nhapDouble(Scanner sc, String label) {
        while (true) {
            try {
                System.out.print(label);
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số thực hợp lệ.");
            }
        }
    }
}