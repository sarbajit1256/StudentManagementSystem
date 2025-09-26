package com.svps.dao;

import java.sql.*;
import com.svps.db.DBConnection;

public class TeachersDAO {
    public static boolean validate(String email, String password) {
        boolean isValid = false;
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT 1 FROM teachers WHERE LOWER(email) = LOWER(?) AND password = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            isValid = rs.next();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isValid;
    }
}


