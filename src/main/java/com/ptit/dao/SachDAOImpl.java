package com.ptit.dao;

import com.ptit.database.DatabaseHelper;
import com.ptit.exception.DuplicateIdException;
import com.ptit.model.Sach;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SachDAOImpl implements SachDAO {

    @Override
    public List<Sach> findAll() {
        List<Sach> list = new ArrayList<>();
        String sql = "SELECT ma_sach, ten_sach, the_loai, gia_ban FROM sach";

        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            while (rs.next()) {
                Sach sach = new Sach();
                sach.setMaSach(rs.getString("ma_sach"));
                sach.setTenSach(rs.getString("ten_sach"));
                sach.setTheLoai(rs.getString("the_loai"));
                sach.setGiaBan(rs.getDouble("gia_ban"));
                list.add(sach);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi lấy danh sách: " + e.getMessage());
        }
        return list;
    }

    @Override
    public Sach findById(String maSach) {
        String sql = "SELECT ma_sach, ten_sach, the_loai, gia_ban FROM sach WHERE ma_sach = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, maSach);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Sach sach = new Sach();
                    sach.setMaSach(rs.getString("ma_sach"));
                    sach.setTenSach(rs.getString("ten_sach"));
                    sach.setTheLoai(rs.getString("the_loai"));
                    sach.setGiaBan(rs.getDouble("gia_ban"));
                    return sach;
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi khi tìm theo mã: " + e.getMessage());
        }
        return null;
    }

    @Override
    public boolean insert(Sach sach) throws Exception {
        if (findById(sach.getMaSach()) != null) {
            throw new DuplicateIdException("Mã sách '" + sach.getMaSach() + "' đã tồn tại trong hệ thống!");
        }

        String sql = "INSERT INTO sach (ma_sach, ten_sach, the_loai, gia_ban) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, sach.getMaSach());
            pstmt.setString(2, sach.getTenSach());
            pstmt.setString(3, sach.getTheLoai());
            pstmt.setDouble(4, sach.getGiaBan());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi thêm sách: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Sach sach) {
        String sql = "UPDATE sach SET ten_sach = ?, the_loai = ?, gia_ban = ? WHERE ma_sach = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, sach.getTenSach());
            pstmt.setString(2, sach.getTheLoai());
            pstmt.setDouble(3, sach.getGiaBan());
            pstmt.setString(4, sach.getMaSach());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi cập nhật sách: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(String maSach) {
        String sql = "DELETE FROM sach WHERE ma_sach = ?";
        try (Connection conn = DatabaseHelper.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, maSach);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi khi xóa sách: " + e.getMessage());
            return false;
        }
    }
}
