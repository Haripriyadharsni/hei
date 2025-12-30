package com.collegeems.dao;

import com.collegeems.model.Registration;
import com.collegeems.util.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RegistrationDAO {

    public boolean registerStudent(Registration registration) {
        String query = "INSERT INTO registrations (event_id, student_id, registration_date, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, registration.getEventId());
            pstmt.setInt(2, registration.getStudentId());
            pstmt.setObject(3, registration.getRegistrationDate());
            pstmt.setString(4, registration.getStatus());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Registration getRegistration(int eventId, int studentId) {
        String query = "SELECT * FROM registrations WHERE event_id = ? AND student_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, eventId);
            pstmt.setInt(2, studentId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return buildRegistration(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Registration> getRegistrationsByEvent(int eventId) {
        List<Registration> registrations = new ArrayList<>();
        String query = "SELECT * FROM registrations WHERE event_id = ? ORDER BY registration_date";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, eventId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                registrations.add(buildRegistration(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return registrations;
    }

    public List<Registration> getRegistrationsByStudent(int studentId) {
        List<Registration> registrations = new ArrayList<>();
        String query = "SELECT * FROM registrations WHERE student_id = ? ORDER BY registration_date DESC";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                registrations.add(buildRegistration(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return registrations;
    }

    public boolean updateRegistrationStatus(int registrationId, String status) {
        String query = "UPDATE registrations SET status = ? WHERE registration_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, status);
            pstmt.setInt(2, registrationId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updatePaymentStatus(int registrationId, String paymentStatus) {
        String query = "UPDATE registrations SET payment_status = ? WHERE registration_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, paymentStatus);
            pstmt.setInt(2, registrationId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean markAttendance(int registrationId) {
        String query = "UPDATE registrations SET is_attended = TRUE WHERE registration_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, registrationId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean cancelRegistration(int registrationId) {
        String query = "UPDATE registrations SET status = 'cancelled' WHERE registration_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, registrationId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean isStudentRegistered(int eventId, int studentId) {
        String query = "SELECT COUNT(*) FROM registrations WHERE event_id = ? AND student_id = ? AND status != 'cancelled'";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, eventId);
            pstmt.setInt(2, studentId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Registration buildRegistration(ResultSet rs) throws SQLException {
        Registration reg = new Registration();
        reg.setRegistrationId(rs.getInt("registration_id"));
        reg.setEventId(rs.getInt("event_id"));
        reg.setStudentId(rs.getInt("student_id"));
        reg.setRegistrationDate(rs.getObject("registration_date", LocalDateTime.class));
        reg.setStatus(rs.getString("status"));
        reg.setPaymentStatus(rs.getString("payment_status"));
        reg.setAttended(rs.getBoolean("is_attended"));
        return reg;
    }
}
