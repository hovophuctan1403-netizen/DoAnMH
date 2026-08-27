/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import model.NhanVien;
import dao.NhanVienDao;
import java.sql.Date;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author MSI
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            menu();
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Hiển thị danh sách Nhân Viên");
                    hienThiDanhSach();
                    break;

                case 2:
                    themNhanVien();
                    break;
                case 3:
                    capNhatNhanVien();
                    break;
                case 4:
                    xoaNhanVien();
                    break;
                case 5:
                    timNhanVienTheoMa();
                    break;
                case 6:
                    timNhanVienTheoTen();
                    break;
                case 0:
                    System.out.println("Kết thúc chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    public static void menu() {
        System.out.println();
        System.out.println("=========================================");
        System.out.println(" QUẢN LÝ NHÂN VIÊN");
        System.out.println("=========================================");
        System.out.println("1. Hiển thị danh sách nhân viên");
        System.out.println("2. Thêm nhân viên");
        System.out.println("3. Cập nhật nhân viên");
        System.out.println("4. Xóa nhân viên");
        System.out.println("5. Tìm theo mã");
        System.out.println("6. Tìm theo tên");
        System.out.println("0. Thoát");
        System.out.println("=========================================");
        System.out.print("Nhập lựa chọn: ");
    }

    public static void hienThiDanhSach() {
        NhanVienDao nvDAO = new NhanVienDao();
        var ds = nvDAO.findAll();
        System.out.println();
        System.out.println("DANH SÁCH SINH VIÊN");
        System.out.println("----------------------------------------------------------------------------");
        System.out.printf("%-10s %-20s %-12s %-6s %-20s %-10s%n",
                "Mã SV", "Họ tên", "Ngày sinh", "GT", "Địa chỉ", "Khoa");

        for (NhanVien nv : ds) {
            System.out.print(nv);
        }
    }

    public static void themNhanVien() {
        Scanner sc = new Scanner(System.in);
        System.out.println("THÊM NHÂN VIÊN");

        System.out.print("Mã nhân viên: ");
        String maSV = sc.nextLine();

        System.out.print("Họ tên: ");
        String hoTen = sc.nextLine();

        System.out.print("Ngày sinh (dd/MM/yyyy): ");
        String ngaySinhStr = sc.nextLine();        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        java.util.Date ngaySinh=null;
        try {
            ngaySinh = sdf.parse(ngaySinhStr);
            // java.util.Date ngaySinh = Date.valueOf(ngaySinhStr);
        } catch (ParseException ex) {
            System.out.println("kieu khong hop le");
        }

        System.out.print("Giới tính (1-Nam, 0-Nữ): ");
        boolean gioiTinh = sc.nextInt() == 1;
        sc.nextLine();

        System.out.print("Địa chỉ: ");
        String diaChi = sc.nextLine();

        System.out.print("Mã Nhân Viên: ");
        String maNV = sc.nextLine();

        NhanVien nv = new NhanVien(maNV, hoTen, ngaySinh, gioiTinh, diaChi, maPhongBan);

        NhanVienDao nvDAO = new NhanVienDao();
        boolean kq = nvDAO.insert(nv);

        if (kq) {
            System.out.println("Thêm nhân viên thành công.");
        } else {
            System.out.println("Không thể thêm nhân viên.");
        }
    }

    private static void xoaNhanVien() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã nhân viên cần xóa: ");
        String maSV = sc.nextLine();

        NhanVienDao nvDAO = new NhanVienDao();
        NhanVien sv = nvDAO.findById(maSV);

        if (sv == null) {
            System.out.println("Không tìm thấy sinh viên cần xóa");
            return;
        }

        System.out.println();
        System.out.println("Thông tin sinh viên");
        System.out.println("-------------------------");
        System.out.println("Mã SV   : " + sv.getMaNV());
        System.out.println("Họ tên  : " + sv.getHoTen());
        System.out.println("Địa chỉ : " + sv.getDiaChi());

        System.out.print("Bạn có chắc chắn muốn xóa? (Y/N): ");
        String answer = sc.nextLine();

        if (!answer.equalsIgnoreCase("Y")) {
            System.out.println("Đã hủy thao tác.");
            return;
        }

        boolean kq = nvDAO.delete(maSV);
        if (kq) {
            System.out.println();
            System.out.println("Xóa nhân viên thành công!");
        } else {
            System.out.println("Xóa nhân viên thất bại!");
        }
    }

    public static void capNhatNhanVien() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập mã nhân viên cần cập nhật: ");
        String maSV = sc.nextLine();

        NhanVienDao svDAO = new NhanVienDao();
        NhanVien sv = svDAO.findById(maSV);

        if (sv == null) {
            System.out.println("Không tìm thấy nhân viên.");
            return;
        }

        System.out.println("Thông tin hiện tại:");
        System.out.println("Họ tên    : " + sv.getHoTen());
        System.out.println("Ngày sinh : " + sv.getNgaySinh());
        System.out.println("Giới tính : " + (sv.isGioiTinh() ? "Nam" : "Nữ"));
        System.out.println("Địa chỉ   : " + sv.getDiaChi());
        System.out.println("Mã khoa   : " + sv.getMaKhoa());

        System.out.println("Nhập thông tin mới:");
        System.out.print("Họ tên: ");
        String hoTen = sc.nextLine();

        System.out.print("Ngày sinh (dd/MM/yyyy): ");
        String ngaySinhStr = sc.nextLine();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        java.util.Date ngaySinh=null;
        try {
            ngaySinh = sdf.parse(ngaySinhStr);
            // java.util.Date ngaySinh = Date.valueOf(ngaySinhStr);
        } catch (ParseException ex) {
            System.out.println("kieu khong hop le");
        }
      //  Date ngaySinh = Date.valueOf(ngaySinhStr);

        System.out.print("Giới tính (1-Nam, 0-Nữ): ");
        boolean gioiTinh = sc.nextInt() == 1;
        sc.nextLine();

        System.out.print("Địa chỉ: ");
        String diaChi = sc.nextLine();

        System.out.print("Mã khoa: ");
        String maKhoa = sc.nextLine();

        NhanVien nvUpdated = new NhanVien(maSV, hoTen, ngaySinh, gioiTinh, diaChi, maKhoa);

        boolean kq = svDAO.update(nvUpdated);
        if (kq) {
            System.out.println("Cập nhật thành công.");
        } else {
            System.out.println("Cập nhật thất bại.");
        }
    }

    public static void timNhanVienTheoMa() {
        Scanner sc = new Scanner(System.in);
        System.out.println("=====TÌM SINH VIÊN THEO MÃ=====");
        System.out.print("Nhập mã nhân viên cần tìm: ");
        String maSV = sc.nextLine();

        NhanVienDao svDAO = new NhanVienDao();
        NhanVien sv = svDAO.findById(maSV);

        if (sv == null) {
            System.out.println("Không tìm thấy nhân viên có mã này!");
        } else {
            System.out.println();
            System.out.println("KẾT QUẢ TÌM KIẾM");
            System.out.println("----------------------------------------------------------------------------");
            System.out.printf("%-10s %-20s %-12s %-6s %-20s %-10s%n",
                    "Mã SV", "Họ tên", "Ngày sinh", "GT", "Địa chỉ", "Khoa");
//            System.out.printf("%-10s %-20s %-12s %-6s %-20s %-10s%n",
//                    sv.getMaSV(),
//                    sv.getHoTen(),
//                    sv.getNgaySinh(),
//                    sv.isGioiTinh() ? "Nam" : "Nữ",
//                    sv.getDiaChi(),
//                    sv.getMaKhoa());
            System.out.print(sv);
        }

    }

    public static void timNhanVienTheoTen() {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== TÌM NHÂN VIÊN THEO TÊN =====");
        System.out.print("Nhập tên nhân viên cần tìm: ");
        String timSV = sc.nextLine();

        NhanVienDao svDAO = new NhanVienDao();
        List<NhanVien> ds = svDAO.findByName(timSV);

        if (ds.isEmpty()) {
            System.out.println("Không tìm thấy nhân viên nào phù hợp!");
        } else {
            System.out.println();
            System.out.println("DANH SÁCH NHÂN VIÊN TÌM THẤY");
            System.out.println("----------------------------------------------------------------------------");
            System.out.printf("%-10s %-20s %-12s %-6s %-20s %-10s%n",
                    "Mã SV", "Họ tên", "Ngày sinh", "GT", "Địa chỉ", "Khoa");
            for (NhanVien nv : ds) {
//                System.out.printf("%-10s %-20s %-12s %-6s %-20s %-10s%n",
//                        sv.getMaSV(),
//                        sv.getHoTen(),
//                        sv.getNgaySinh(),
//                        sv.isGioiTinh() ? "Nam" : "Nữ",
//                        sv.getDiaChi(),
//                        sv.getMaKhoa());
                 System.out.print(nv);
            }
        }

    }
}
