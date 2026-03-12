package main;

import model.SinhVien;
import repository.SinhVienRepository;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySinhVien {
    private static SinhVienRepository repo = new SinhVienRepository();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. In toàn bộ danh sách");
            System.out.println("2. Thêm sinh viên");
            System.out.println("3. Sửa sinh viên");
            System.out.println("4. Xóa sinh viên");
            System.out.println("5. Tìm sinh viên theo ID");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> inDanhSach();
                case 2 -> themSinhVien();
                case 3 -> suaSinhVien();
                case 4 -> xoaSinhVien();
                case 5 -> timTheoId();
                case 0 -> System.out.println("Thoát chương trình.");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    private static void inDanhSach() {
        ArrayList<SinhVien> danhSach = repo.getAll();
        System.out.println("\n| ID | Ho Ten | Ngay Sinh | Dia Chi |");
        if (danhSach.isEmpty()) {
            System.out.println("| Khong co du lieu |");
        } else {
            for (SinhVien sv : danhSach) {
                System.out.println("| " + sv.getId() + " | " + sv.getHoTen() + " | " + sv.getNgaySinh() + " | " + sv.getDiaChi() + " |");
            }
        }
    }

    private static void themSinhVien() {
        System.out.println("\n--- Thêm sinh viên ---");
        System.out.print("Họ tên: ");
        String hoTen = sc.nextLine();
        System.out.print("Ngày sinh (yyyy-MM-dd): ");
        String ngaySinh = sc.nextLine();
        System.out.print("Địa chỉ: ");
        String diaChi = sc.nextLine();

        SinhVien sv = new SinhVien(hoTen, ngaySinh, diaChi);
        if (repo.insert(sv)) {
            System.out.println("✔ Thêm thành công!");
        } else {
            System.out.println("✘ Thêm thất bại!");
        }
        inDanhSach();
    }

    private static void suaSinhVien() {
        System.out.println("\n--- Sửa sinh viên ---");
        System.out.print("Nhập ID cần sửa: ");
        int id = Integer.parseInt(sc.nextLine());

        SinhVien sv = repo.getById(id);
        if (sv == null) {
            System.out.println("✘ Không tìm thấy sinh viên với ID = " + id);
            return;
        }

        System.out.println("Thông tin hiện tại: " + sv);
        System.out.print("Họ tên mới (Enter để giữ nguyên): ");
        String hoTen = sc.nextLine();
        System.out.print("Ngày sinh mới (Enter để giữ nguyên): ");
        String ngaySinh = sc.nextLine();
        System.out.print("Địa chỉ mới (Enter để giữ nguyên): ");
        String diaChi = sc.nextLine();

        if (!hoTen.isBlank())    sv.setHoTen(hoTen);
        if (!ngaySinh.isBlank()) sv.setNgaySinh(ngaySinh);
        if (!diaChi.isBlank())   sv.setDiaChi(diaChi);

        if (repo.update(sv)) {
            System.out.println("✔ Sửa thành công!");
        } else {
            System.out.println("✘ Sửa thất bại!");
        }
        inDanhSach();
    }

    private static void xoaSinhVien() {
        System.out.println("\n--- Xóa sinh viên ---");
        System.out.print("Nhập ID cần xóa: ");
        int id = Integer.parseInt(sc.nextLine());

        SinhVien sv = repo.getById(id);
        if (sv == null) {
            System.out.println("✘ Không tìm thấy sinh viên với ID = " + id);
            return;
        }

        System.out.print("Xác nhận xóa \"" + sv.getHoTen() + "\"? (y/n): ");
        String confirm = sc.nextLine();
        if (confirm.equalsIgnoreCase("y")) {
            if (repo.delete(id)) {
                System.out.println("✔ Xóa thành công!");
            } else {
                System.out.println("✘ Xóa thất bại!");
            }
            inDanhSach();
        } else {
            System.out.println("Đã hủy xóa.");
        }
    }

    private static void timTheoId() {
        System.out.println("\n--- Tìm sinh viên theo ID ---");
        System.out.print("Nhập ID: ");
        int id = Integer.parseInt(sc.nextLine());

        SinhVien sv = repo.getById(id);
        if (sv == null) {
            System.out.println("✘ Không tìm thấy sinh viên với ID = " + id);
        } else {
            System.out.println("\n| ID | Ho Ten | Ngay Sinh | Dia Chi |");
            System.out.println("| " + sv.getId() + " | " + sv.getHoTen() + " | " + sv.getNgaySinh() + " | " + sv.getDiaChi() + " |");
        }
    }
}