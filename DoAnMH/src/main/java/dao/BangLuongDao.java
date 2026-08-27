/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.BangLuong;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author PC_32
 */
public class BangLuongDao {
    // Lấy bảng lương theo tháng
    public List<BangLuong> getByThangNam(int thang, int nam) {

        List<BangLuong> list = new ArrayList<>();

        String sql = "SELECT * FROM bang_luong " +
                "WHERE thang = ? AND nam = ? " +
                "ORDER BY ma_nv";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, thang);
            ps.setInt(2, nam);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                BangLuong bl = new BangLuong();

                bl.setId(rs.getInt("id"));
                bl.setMaNV(rs.getString("ma_nv"));
                bl.setThang(rs.getInt("thang"));
                bl.setNam(rs.getInt("nam"));
                bl.setSoNgayCong(rs.getInt("so_ngay_cong"));
                bl.setLuongCoBan(rs.getDouble("luong_co_ban"));
                bl.setPhuCap(rs.getDouble("phu_cap"));
                bl.setThuong(rs.getDouble("thuong"));
                bl.setLuongThucLinh(rs.getDouble("luong_thuc_linh"));

                list.add(bl);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Thêm bảng lương
    public boolean insert(BangLuong bl) {

        String sql = "INSERT INTO bang_luong " +
                "(ma_nv, thang, nam, so_ngay_cong, luong_co_ban, " +
                "phu_cap, thuong, luong_thuc_linh) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, bl.getMaNV());
            ps.setInt(2, bl.getThang());
            ps.setInt(3, bl.getNam());
            ps.setInt(4, bl.getSoNgayCong());
            ps.setDouble(5, bl.getLuongCoBan());
            ps.setDouble(6, bl.getPhuCap());
            ps.setDouble(7, bl.getThuong());
            ps.setDouble(8, bl.getLuongThucLinh());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Cập nhật bảng lương
    public boolean update(BangLuong bl) {

        String sql = "UPDATE bang_luong SET " +
                "so_ngay_cong = ?, " +
                "luong_co_ban = ?, " +
                "phu_cap = ?, " +
                "thuong = ?, " +
                "luong_thuc_linh = ? " +
                "WHERE ma_nv = ? AND thang = ? AND nam = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, bl.getSoNgayCong());
            ps.setDouble(2, bl.getLuongCoBan());
            ps.setDouble(3, bl.getPhuCap());
            ps.setDouble(4, bl.getThuong());
            ps.setDouble(5, bl.getLuongThucLinh());
            ps.setString(6, bl.getMaNV());
            ps.setInt(7, bl.getThang());
            ps.setInt(8, bl.getNam());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Kiểm tra bảng lương đã tồn tại chưa
    public BangLuong find(String maNV, int thang, int nam) {

        String sql = "SELECT * FROM bang_luong " +
                "WHERE ma_nv = ? AND thang = ? AND nam = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maNV);
            ps.setInt(2, thang);
            ps.setInt(3, nam);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new BangLuong(
                        rs.getInt("id"),
                        rs.getString("ma_nv"),
                        rs.getInt("thang"),
                        rs.getInt("nam"),
                        rs.getInt("so_ngay_cong"),
                        rs.getDouble("luong_co_ban"),
                        rs.getDouble("phu_cap"),
                        rs.getDouble("thuong"),
                        rs.getDouble("luong_thuc_linh")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // Thêm hoặc cập nhật bảng lương
    public boolean saveOrUpdate(BangLuong bl) {

        BangLuong old = find(
                bl.getMaNV(),
                bl.getThang(),
                bl.getNam()
        );

        if (old == null) {
            return insert(bl);
        } else {
            return update(bl);
        }
    }

    // Xóa bảng lương
    public boolean delete(int id) {

        String sql = "DELETE FROM bang_luong WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Tổng quỹ lương
    public double tongQuyLuong(int thang, int nam) {

        String sql = "SELECT COALESCE(SUM(luong_thuc_linh), 0) " +
                "FROM bang_luong " +
                "WHERE thang = ? AND nam = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, thang);
            ps.setInt(2, nam);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
}
