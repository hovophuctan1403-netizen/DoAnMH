/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.NhanVien;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author PC_32
 */
public class NhanVienDao {
    // Lấy tất cả nhân viên
    public List<NhanVien> getAll() {

        List<NhanVien> list = new ArrayList<>();

        String sql = "SELECT * FROM nhan_vien ORDER BY ma_nv";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                NhanVien nv = new NhanVien();

                nv.setMaNV(rs.getString("ma_nv"));
                nv.setHoTen(rs.getString("ho_ten"));
                nv.setNgaySinh(rs.getDate("ngay_sinh"));
                nv.setGioiTinh(rs.getString("gioi_tinh"));
                nv.setCccd(rs.getString("cccd"));
                nv.setSdt(rs.getString("sdt"));
                nv.setDiaChi(rs.getString("dia_chi"));
                nv.setNgayVaoLam(rs.getDate("ngay_vao_lam"));
                nv.setMaPhongBan(rs.getString("ma_phong_ban"));
                nv.setLuongCoBan(rs.getDouble("luong_co_ban"));

                list.add(nv);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Thêm nhân viên
    public boolean insert(NhanVien nv) {

        String sql = "INSERT INTO nhan_vien " +
                "(ma_nv, ho_ten, ngay_sinh, gioi_tinh, cccd, sdt, " +
                "dia_chi, ngay_vao_lam, ma_phong_ban, luong_co_ban) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nv.getMaNV());
            ps.setString(2, nv.getHoTen());
            ps.setDate(3, nv.getNgaySinh());
            ps.setString(4, nv.getGioiTinh());
            ps.setString(5, nv.getCccd());
            ps.setString(6, nv.getSdt());
            ps.setString(7, nv.getDiaChi());
            ps.setDate(8, nv.getNgayVaoLam());
            ps.setString(9, nv.getMaPhongBan());
            ps.setDouble(10, nv.getLuongCoBan());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Cập nhật nhân viên
    public boolean update(NhanVien nv) {

        String sql = "UPDATE nhan_vien SET " +
                "ho_ten = ?, ngay_sinh = ?, gioi_tinh = ?, " +
                "cccd = ?, sdt = ?, dia_chi = ?, ngay_vao_lam = ?, " +
                "ma_phong_ban = ?, luong_co_ban = ? " +
                "WHERE ma_nv = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nv.getHoTen());
            ps.setDate(2, nv.getNgaySinh());
            ps.setString(3, nv.getGioiTinh());
            ps.setString(4, nv.getCccd());
            ps.setString(5, nv.getSdt());
            ps.setString(6, nv.getDiaChi());
            ps.setDate(7, nv.getNgayVaoLam());
            ps.setString(8, nv.getMaPhongBan());
            ps.setDouble(9, nv.getLuongCoBan());
            ps.setString(10, nv.getMaNV());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Xóa nhân viên
    public boolean delete(String maNV) {

        String sql = "DELETE FROM nhan_vien WHERE ma_nv = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maNV);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Tìm nhân viên theo mã
    public NhanVien findById(String maNV) {

        String sql = "SELECT * FROM nhan_vien WHERE ma_nv = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maNV);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                NhanVien nv = new NhanVien();

                nv.setMaNV(rs.getString("ma_nv"));
                nv.setHoTen(rs.getString("ho_ten"));
                nv.setNgaySinh(rs.getDate("ngay_sinh"));
                nv.setGioiTinh(rs.getString("gioi_tinh"));
                nv.setCccd(rs.getString("cccd"));
                nv.setSdt(rs.getString("sdt"));
                nv.setDiaChi(rs.getString("dia_chi"));
                nv.setNgayVaoLam(rs.getDate("ngay_vao_lam"));
                nv.setMaPhongBan(rs.getString("ma_phong_ban"));
                nv.setLuongCoBan(rs.getDouble("luong_co_ban"));

                return nv;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Tìm kiếm theo mã, tên hoặc phòng ban
    public List<NhanVien> search(String keyword) {

        List<NhanVien> list = new ArrayList<>();

        String sql = "SELECT nv.* FROM nhan_vien nv " +
                "LEFT JOIN phong_ban pb ON nv.ma_phong_ban = pb.ma_phong_ban " +
                "WHERE nv.ma_nv LIKE ? " +
                "OR nv.ho_ten LIKE ? " +
                "OR pb.ten_phong_ban LIKE ? " +
                "ORDER BY nv.ma_nv";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String key = "%" + keyword + "%";

            ps.setString(1, key);
            ps.setString(2, key);
            ps.setString(3, key);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                NhanVien nv = new NhanVien();

                nv.setMaNV(rs.getString("ma_nv"));
                nv.setHoTen(rs.getString("ho_ten"));
                nv.setNgaySinh(rs.getDate("ngay_sinh"));
                nv.setGioiTinh(rs.getString("gioi_tinh"));
                nv.setCccd(rs.getString("cccd"));
                nv.setSdt(rs.getString("sdt"));
                nv.setDiaChi(rs.getString("dia_chi"));
                nv.setNgayVaoLam(rs.getDate("ngay_vao_lam"));
                nv.setMaPhongBan(rs.getString("ma_phong_ban"));
                nv.setLuongCoBan(rs.getDouble("luong_co_ban"));

                list.add(nv);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Lấy nhân viên theo phòng ban
    public List<NhanVien> getByPhongBan(String maPhongBan) {

        List<NhanVien> list = new ArrayList<>();

        String sql = "SELECT * FROM nhan_vien " +
                "WHERE ma_phong_ban = ? " +
                "ORDER BY ma_nv";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maPhongBan);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                NhanVien nv = new NhanVien();

                nv.setMaNV(rs.getString("ma_nv"));
                nv.setHoTen(rs.getString("ho_ten"));
                nv.setNgaySinh(rs.getDate("ngay_sinh"));
                nv.setGioiTinh(rs.getString("gioi_tinh"));
                nv.setCccd(rs.getString("cccd"));
                nv.setSdt(rs.getString("sdt"));
                nv.setDiaChi(rs.getString("dia_chi"));
                nv.setNgayVaoLam(rs.getDate("ngay_vao_lam"));
                nv.setMaPhongBan(rs.getString("ma_phong_ban"));
                nv.setLuongCoBan(rs.getDouble("luong_co_ban"));

                list.add(nv);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }
}
