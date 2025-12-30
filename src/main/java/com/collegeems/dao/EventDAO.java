package com.collegeems.dao;

import com.collegeems.model.Event;
import com.collegeems.util.DBConnection;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {

    public boolean createEvent(Event event) {
        String query = "INSERT INTO events (event_name, description, event_type, start_date, end_date, venue, max_capacity, organizer_id, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, event.getEventName());
            pstmt.setString(2, event.getDescription());
            pstmt.setString(3, event.getEventType());
            pstmt.setObject(4, event.getStartDate());
            pstmt.setObject(5, event.getEndDate());
            pstmt.setString(6, event.getVenue());
            pstmt.setInt(7, event.getMaxCapacity());
            pstmt.setInt(8, event.getOrganizerId());
            pstmt.setString(9, event.getStatus());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Event getEventById(int eventId) {
        String query = "SELECT * FROM events WHERE event_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, eventId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return buildEvent(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        String query = "SELECT * FROM events ORDER BY start_date DESC";
        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                events.add(buildEvent(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }

    public List<Event> getEventsByStatus(String status) {
        List<Event> events = new ArrayList<>();
        String query = "SELECT * FROM events WHERE status = ? ORDER BY start_date";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, status);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                events.add(buildEvent(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }

    public List<Event> getEventsByOrganizer(int organizerId) {
        List<Event> events = new ArrayList<>();
        String query = "SELECT * FROM events WHERE organizer_id = ? ORDER BY start_date DESC";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, organizerId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                events.add(buildEvent(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }

    public boolean updateEvent(Event event) {
        String query = "UPDATE events SET event_name = ?, description = ?, event_type = ?, start_date = ?, end_date = ?, venue = ?, max_capacity = ?, status = ? WHERE event_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, event.getEventName());
            pstmt.setString(2, event.getDescription());
            pstmt.setString(3, event.getEventType());
            pstmt.setObject(4, event.getStartDate());
            pstmt.setObject(5, event.getEndDate());
            pstmt.setString(6, event.getVenue());
            pstmt.setInt(7, event.getMaxCapacity());
            pstmt.setString(8, event.getStatus());
            pstmt.setInt(9, event.getEventId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteEvent(int eventId) {
        String query = "DELETE FROM events WHERE event_id = ?";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, eventId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public int getRegistrationCount(int eventId) {
        String query = "SELECT COUNT(*) FROM registrations WHERE event_id = ? AND status = 'registered'";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, eventId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Event buildEvent(ResultSet rs) throws SQLException {
        Event event = new Event();
        event.setEventId(rs.getInt("event_id"));
        event.setEventName(rs.getString("event_name"));
        event.setDescription(rs.getString("description"));
        event.setEventType(rs.getString("event_type"));
        event.setStartDate(rs.getObject("start_date", LocalDateTime.class));
        event.setEndDate(rs.getObject("end_date", LocalDateTime.class));
        event.setVenue(rs.getString("venue"));
        event.setMaxCapacity(rs.getInt("max_capacity"));
        event.setOrganizerId(rs.getInt("organizer_id"));
        event.setStatus(rs.getString("status"));
        return event;
    }
}
