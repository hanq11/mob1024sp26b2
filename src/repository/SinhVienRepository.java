package repository;

import model.SinhVien;
import util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class SinhVienRepository {
    private Connection conn = null;

    public SinhVienRepository() {
        conn = DbConnection.getConnection();
    }

    public boolean insert(SinhVien sv) {
        String sql = "INSERT INTO sinh_vien (ho_ten, ngay_sinh, dia_chi) VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, sv.getHoTen());
            ps.setString(2, sv.getNgaySinh());
            ps.setString(3, sv.getDiaChi());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public ArrayList<SinhVien> getAll() {
        String sql = "SELECT id, ho_ten, ngay_sinh, dia_chi FROM sinh_vien";
        ArrayList<SinhVien> danhSach = new ArrayList<>();
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                danhSach.add(new SinhVien(
                        rs.getInt("id"),
                        rs.getString("ho_ten"),
                        rs.getString("ngay_sinh"),
                        rs.getString("dia_chi")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return danhSach;
    }

    public SinhVien getById(int id) {
        String sql = "SELECT id, ho_ten, ngay_sinh, dia_chi FROM sinh_vien WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new SinhVien(
                        rs.getInt("id"),
                        rs.getString("ho_ten"),
                        rs.getString("ngay_sinh"),
                        rs.getString("dia_chi")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean update(SinhVien sv) {
        String sql = "UPDATE sinh_vien SET ho_ten = ?, ngay_sinh = ?, dia_chi = ? WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, sv.getHoTen());
            ps.setString(2, sv.getNgaySinh());
            ps.setString(3, sv.getDiaChi());
            ps.setInt(4, sv.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM sinh_vien WHERE id = ?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}