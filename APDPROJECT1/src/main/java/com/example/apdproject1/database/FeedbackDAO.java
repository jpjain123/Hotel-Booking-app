package com.example.apdproject1.database;

import com.example.apdproject1.model.Feedback;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FeedbackDAO {

    // ✅ Insert feedback
    public static void insertFeedback(int bookingId, int rating, String comment) {
        String sql = "INSERT INTO feedbacks (booking_id, rating, comment) VALUES (?, ?, ?)";
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, bookingId);
            pstmt.setInt(2, rating);
            pstmt.setString(3, comment);
            pstmt.executeUpdate();
            System.out.println("✅ Feedback saved for Booking ID: " + bookingId);
        } catch (SQLException e) {
            System.out.println("⚠️ Feedback insert failed: " + e.getMessage());
        }
    }

    // ✅ Fetch all feedbacks for admin view
    public static List<Feedback> getAllFeedbacks() {
        List<Feedback> feedbacks = new ArrayList<>();
        String sql = "SELECT * FROM feedbacks";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Feedback f = new Feedback(
                        rs.getInt("id"),            // feedbackID
                        0,                          // guestID (set 0 or update schema/model if needed)
                        rs.getInt("booking_id"),    // reservationID
                        rs.getString("comment"),    // comments
                        rs.getInt("rating")         // rating
                );
                feedbacks.add(f);
            }

        } catch (SQLException e) {
            System.out.println("⚠️ Failed to fetch feedbacks: " + e.getMessage());
        }

        return feedbacks;
    }
}
