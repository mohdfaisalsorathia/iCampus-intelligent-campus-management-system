package com.college.dao;

import java.sql.*;
import com.college.util.DBConnection;

public class LoginDAO {

    public String validateUser(String email, String password) {

        String role = null;
        String sql = "SELECT role FROM Users WHERE email=? AND password=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                role = rs.getString("role");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return role;
    }
}