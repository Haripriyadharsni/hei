package com.collegeems.dao;

import com.collegeems.model.Result;
import com.collegeems.util.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ResultDAO {

    public boolean createResult(Result result) {
        String query = "INSERT INTO results (event_id, student_id, position, points, remarks) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, result.getEventId());
            pstmt.setInt(2, result.getStudentId());
            pstmt.setInt(3, result.getPosition());
            pstmt.setInt(4, result.getPoints());
            pstmt.setString(5, result.getRemarks());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Result getResultById(int resultId) {
        String query = "SELECT * FROM results WHERE result_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, resultId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return buildResult(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Result> getResultsByEvent(int eventId) {
        List<Result> results = new ArrayList<>();
        String query = "SELECT * FROM results WHERE event_id = ? ORDER BY position";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, eventId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                results.add(buildResult(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }

    public List<Result> getResultsByStudent(int studentId) {
        List<Result> results = new ArrayList<>();
        String query = "SELECT * FROM results WHERE student_id = ? ORDER BY result_date DESC";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, studentId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                results.add(buildResult(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }

    public Result getResultByEventAndStudent(int eventId, int studentId) {
        String query = "SELECT * FROM results WHERE event_id = ? AND student_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, eventId);
            pstmt.setInt(2, studentId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return buildResult(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateResult(Result result) {
        String query = "UPDATE results SET position = ?, points = ?, remarks = ?, certificate_issued = ? WHERE result_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, result.getPosition());
            pstmt.setInt(2, result.getPoints());
            pstmt.setString(3, result.getRemarks());
            pstmt.setBoolean(4, result.isCertificateIssued());
            pstmt.setInt(5, result.getResultId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean issueCertificate(int resultId) {
        String query = "UPDATE results SET certificate_issued = TRUE WHERE result_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, resultId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private Result buildResult(ResultSet rs) throws SQLException {
        Result result = new Result();
        result.setResultId(rs.getInt("result_id"));
        result.setEventId(rs.getInt("event_id"));
        result.setStudentId(rs.getInt("student_id"));
        result.setPosition(rs.getInt("position"));
        result.setPoints(rs.getInt("points"));
        result.setCertificateIssued(rs.getBoolean("certificate_issued"));
        result.setResultDate(rs.getObject("result_date", LocalDateTime.class));
        result.setRemarks(rs.getString("remarks"));
        return result;
    }
}
