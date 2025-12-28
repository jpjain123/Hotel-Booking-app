package com.example.apdproject1.database;

import java.sql.*;

public class GuestDAO {
    public static int insertGuest(String title, String firstName, String middleName, String lastName,
                                  String city, String province, String country,
                                  String phone, String email, String address) {
        String sql = "INSERT INTO guests(title, firstName, middleName, lastName, city, province, country, phone, email, address) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, title);
            pstmt.setString(2, firstName);
            pstmt.setString(3, middleName);
            pstmt.setString(4, lastName);
            pstmt.setString(5, city);
            pstmt.setString(6, province);
            pstmt.setString(7, country);
            pstmt.setString(8, phone);
            pstmt.setString(9, email);
            pstmt.setString(10, address);

            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return rs.getInt(1); // return guest ID
            }
        } catch (SQLException e) {
            System.out.println("⚠️ Guest insert failed: " + e.getMessage());
        }

        return -1;
    }
}
