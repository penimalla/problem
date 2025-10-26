package com.example.dao;

import com.example.models.Problem;
import com.example.utils.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProblemDAO {

    public boolean save(Problem p) {
        String sql = "INSERT INTO problems(user_id,title,description,location,image_path,status,created_at) VALUES (?,?,?,?,?,?,NOW())";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pst.setInt(1, p.getUserId());
            pst.setString(2, p.getTitle());
            pst.setString(3, p.getDescription());
            pst.setString(4, p.getLocation());
            pst.setString(5, p.getImagePath());
            pst.setString(6, p.getStatus());
            int aff = pst.executeUpdate();
            return aff == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Problem> findAll() {
        List<Problem> list = new ArrayList<>();
        String sql = "SELECT * FROM problems ORDER BY created_at DESC";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Problem p = new Problem();
                p.setId(rs.getInt("id"));
                p.setUserId(rs.getInt("user_id"));
                p.setTitle(rs.getString("title"));
                p.setDescription(rs.getString("description"));
                p.setLocation(rs.getString("location"));
                p.setImagePath(rs.getString("image_path"));
                p.setStatus(rs.getString("status"));
                p.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE problems SET status=? WHERE id=?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, status);
            pst.setInt(2, id);
            int aff = pst.executeUpdate();
            return aff == 1;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
