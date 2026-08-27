/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;
import model.PhongBan;
import util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author PC_32
 */
public class PhongBanDao {
    // Lấy tất cả phòng ban
    public List<PhongBan> getAll() {

        List<PhongBan> list = new ArrayList<>();

        String sql = "SELECT * FROM phong_ban ORDER BY ma_phong_ban";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                PhongBan pb = new PhongBan();

                pb.setMaPhongBan(rs.getString("ma_phong_ban"));
                pb.setTenPhongBan(rs.getString("ten_phong_ban"));
                pb.setMoTa(rs.getString("mo_ta"));

                list.add(pb);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Thêm phòng ban
    public boolean insert(PhongBan pb) {

        String sql = "INSERT INTO phong_ban " +
                     "(ma_phong_ban, ten_phong_ban, mo_ta) " +
                     "VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pb.getMaPhongBan());
            ps.setString(2, pb.getTenPhongBan());
            ps.setString(3, pb.getMoTa());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Cập nhật phòng ban
    public boolean update(PhongBan pb) {

        String sql = "UPDATE phong_ban SET " +
                     "ten_phong_ban = ?, mo_ta = ? " +
                     "WHERE ma_phong_ban = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pb.getTenPhongBan());
            ps.setString(2, pb.getMoTa());
            ps.setString(3, pb.getMaPhongBan());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Xóa phòng ban
    public boolean delete(String maPhongBan) {

        String sql = "DELETE FROM phong_ban WHERE ma_phong_ban = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maPhongBan);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Tìm phòng ban
    public PhongBan findById(String maPhongBan) {

        String sql = "SELECT * FROM phong_ban WHERE ma_phong_ban = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, maPhongBan);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new PhongBan(
                    rs.getString("ma_phong_ban"),
                    rs.getString("ten_phong_ban"),
                    rs.getString("mo_ta")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

}
