package com.example.apdproject1.database;

import com.example.apdproject1.model.BookingWithGuest;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.example.apdproject1.model.Booking;

public class BookingDAO {

    public static int insertBooking(int guestId, String roomType, int adults, int kids,
                                    double total, double tax, double finalTotal,
                                    String checkIn, String checkOut) {

        String sql = "INSERT INTO bookings (guest_id, room_type, adults, kids, total_price, tax, final_price, check_in, check_out) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, guestId);
            pstmt.setString(2, roomType);
            pstmt.setInt(3, adults);
            pstmt.setInt(4, kids);
            pstmt.setDouble(5, total);
            pstmt.setDouble(6, tax);
            pstmt.setDouble(7, finalTotal);
            pstmt.setString(8, checkIn);
            pstmt.setString(9, checkOut);
            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                int bookingId = rs.getInt(1);
                System.out.println("✅ Booking saved with ID: " + bookingId);
                return bookingId;
            }

        } catch (SQLException e) {
            System.out.println("⚠️ Booking insert failed: " + e.getMessage());
        }
        return -1;
    }

    public static boolean bookingExists(int bookingId) {
        String sql = "SELECT id FROM bookings WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookingId);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            System.out.println("⚠️ Booking lookup failed: " + e.getMessage());
            return false;
        }
    }

    public static List<Booking> getAllBookings() {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Booking booking = new Booking(
                        rs.getInt("id"),
                        rs.getInt("guest_id"),
                        rs.getString("room_type"),
                        rs.getInt("adults"),
                        rs.getInt("kids"),
                        rs.getDouble("total_price"),
                        rs.getDouble("tax"),
                        rs.getDouble("final_price"),
                        rs.getString("check_in"),
                        rs.getString("check_out")
                );
                bookings.add(booking);
            }

        } catch (SQLException e) {
            System.out.println("⚠️ Failed to fetch bookings: " + e.getMessage());
        }
        return bookings;
    }

    public static void cancelBooking(int bookingId) {
        String sql = "DELETE FROM bookings WHERE id = ?";
        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookingId);
            stmt.executeUpdate();
            System.out.println("❌ Booking with ID " + bookingId + " canceled.");
        } catch (SQLException e) {
            System.out.println("⚠️ Cancel booking failed: " + e.getMessage());
        }
    }

    public static List<BookingWithGuest> getAllBookingsForAdmin() {
        List<BookingWithGuest> bookings = new ArrayList<>();
        String sql = "SELECT b.id, " +
                "g.title, g.firstName, g.middleName, g.lastName, g.phone, " +
                "b.room_type, b.check_in, b.check_out, b.adults, b.kids, b.total_price, b.tax, b.final_price " +
                "FROM bookings b JOIN guests g ON b.guest_id = g.id";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String status = "Scheduled";
                String checkIn = rs.getString("check_in");
                String checkOut = rs.getString("check_out");

                if (checkIn != null && checkOut != null) {
                    status = "Confirmed";
                }

                String fullName = buildFullName(
                        rs.getString("title"),
                        rs.getString("firstName"),
                        rs.getString("middleName"),
                        rs.getString("lastName")
                );

                BookingWithGuest booking = new BookingWithGuest(
                        rs.getInt("id"),
                        fullName,
                        rs.getString("phone"),
                        rs.getString("room_type"),
                        status,
                        checkIn,
                        checkOut,
                        rs.getInt("adults"),
                        rs.getInt("kids"),
                        rs.getDouble("total_price"),
                        rs.getDouble("tax"),
                        rs.getDouble("final_price")
                );

                bookings.add(booking);
            }

        } catch (SQLException e) {
            System.out.println("⚠️ Failed to fetch admin bookings: " + e.getMessage());
        }

        return bookings;
    }

    // Helper method to concatenate guest name parts safely
    private static String buildFullName(String title, String firstName, String middleName, String lastName) {
        StringBuilder sb = new StringBuilder();

        if (title != null && !title.isBlank()) sb.append(title).append(" ");
        if (firstName != null && !firstName.isBlank()) sb.append(firstName).append(" ");
        if (middleName != null && !middleName.isBlank()) sb.append(middleName).append(" ");
        if (lastName != null && !lastName.isBlank()) sb.append(lastName);

        return sb.toString().trim();
    }

    // Update booking and guest info including adults, kids, and prices
    public static void updateBooking(BookingWithGuest booking) {
        String updateBookingSql = "UPDATE bookings SET room_type = ?, check_in = ?, check_out = ? WHERE id = ?";
        String updateGuestSql = "UPDATE guests SET phone = ? WHERE id = (SELECT guest_id FROM bookings WHERE id = ?)";

        try (Connection conn = Database.getConnection()) {
            try (PreparedStatement bookingStmt = conn.prepareStatement(updateBookingSql)) {
                bookingStmt.setString(1, booking.getRoomType());
                bookingStmt.setString(2, booking.getCheckIn());
                bookingStmt.setString(3, booking.getCheckOut());
                bookingStmt.setInt(4, booking.getBookingId());
                bookingStmt.executeUpdate();
            }

            try (PreparedStatement guestStmt = conn.prepareStatement(updateGuestSql)) {
                guestStmt.setString(1, booking.getGuestPhone());
                guestStmt.setInt(2, booking.getBookingId());
                guestStmt.executeUpdate();
            }

            System.out.println("✅ Booking and guest updated.");

        } catch (SQLException e) {
            System.out.println("⚠️ Failed to update booking: " + e.getMessage());
        }
    }
    }

