/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.ChamCong;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author PC_32
 */
public class ChamCongDao {
    // Lấy toàn bộ bảng chấm công
    public List<ChamCong> getAll() {

        List<ChamCong> list = new ArrayList<>();

        String sql = "SELECT * FROM cham_cong " +
                "ORDER BY ngay_lam DESC, ma_nv";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                ChamCong cc = new ChamCong();

                cc.setId(rs.getInt("id"));
                cc.setMaNV(rs.getString("ma_nv"));
                cc.setNgayLam(rs.getDate("ngay_lam"));
                cc.setTrangThai(rs.getString("trang_thai"));

                list.add(cc);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Lấy chấm công theo ngày
    public List<ChamCong> getByDate(Date ngay) {

        List<ChamCong> list = new ArrayList<>();

        String sql = "SELECT * FROM cham_cong " +
                "WHERE ngay_lam = ? " +
                "ORDER BY ma_nv";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, ngay);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ChamCong cc = new ChamCong();

                cc.setId(rs.getInt("id"));
                cc.setMaNV(rs.getString("ma_nv"));
                cc.setNgayLam(rs.getDate("ngay_lam"));
                cc.setTrangThai(rs.getString("trang_thai"));

                list.add(cc);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Tìm chấm công của một nhân viên trong ngày
    public ChamCong findByNhanVienNgay(String maNV, Date ngay) {

        String sql = "SELECT * FROM cham_cong " +
                "WHERE ma_nv = ? AND ngay_lam = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maNV);
            ps.setDate(2, ngay);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new ChamCong(
                        rs.getInt("id"),
                        rs.getString("ma_nv"),
                        rs.getDate("ngay_lam"),
                        rs.getString("trang_thai")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Thêm chấm công
    public boolean insert(ChamCong cc) {

        String sql = "INSERT INTO cham_cong " +
                "(ma_nv, ngay_lam, trang_thai) " +
                "VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cc.getMaNV());
            ps.setDate(2, cc.getNgayLam());
            ps.setString(3, cc.getTrangThai());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Cập nhật chấm công
    public boolean update(ChamCong cc) {

        String sql = "UPDATE cham_cong SET " +
                "trang_thai = ? " +
                "WHERE ma_nv = ? AND ngay_lam = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cc.getTrangThai());
            ps.setString(2, cc.getMaNV());
            ps.setDate(3, cc.getNgayLam());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Thêm mới hoặc cập nhật
    public boolean saveOrUpdate(ChamCong cc) {

        ChamCong old = findByNhanVienNgay(
                cc.getMaNV(),
                cc.getNgayLam()
        );

        if (old == null) {
            return insert(cc);
        } else {
            return update(cc);
        }
    }

    // Xóa chấm công
    public boolean delete(int id) {

        String sql = "DELETE FROM cham_cong WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Đếm số ngày đi làm của nhân viên trong tháng
    public int countNgayDiLam(String maNV, int thang, int nam) {

        String sql = "SELECT COUNT(*) FROM cham_cong " +
                "WHERE ma_nv = ? " +
                "AND MONTH(ngay_lam) = ? " +
                "AND YEAR(ngay_lam) = ? " +
                "AND trang_thai = 'Đi làm'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maNV);
            ps.setInt(2, thang);
            ps.setInt(3, nam);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}
