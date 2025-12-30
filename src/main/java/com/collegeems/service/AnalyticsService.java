package com.collegeems.service;

import com.collegeems.dao.EventDAO;
import com.collegeems.dao.RegistrationDAO;
import com.collegeems.dao.ResultDAO;
import com.collegeems.model.Event;
import com.collegeems.model.Registration;
import com.collegeems.model.Result;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnalyticsService {
    private EventDAO eventDAO = new EventDAO();
    private RegistrationDAO registrationDAO = new RegistrationDAO();
    private ResultDAO resultDAO = new ResultDAO();

    public int getTotalEvents() {
        return eventDAO.getAllEvents().size();
    }

    public int getTotalRegistrations() {
        List<Event> events = eventDAO.getAllEvents();
        int total = 0;
        for (Event event : events) {
            total += eventDAO.getRegistrationCount(event.getEventId());
        }
        return total;
    }

    public double getAverageEventParticipation() {
        int totalEvents = getTotalEvents();
        if (totalEvents == 0) return 0;
        return (double) getTotalRegistrations() / totalEvents;
    }

    public Map<String, Integer> getEventTypeDistribution() {
        Map<String, Integer> distribution = new HashMap<>();
        List<Event> events = eventDAO.getAllEvents();
        for (Event event : events) {
            String type = event.getEventType();
            distribution.put(type, distribution.getOrDefault(type, 0) + 1);
        }
        return distribution;
    }

    public int getMostPopularEventId() {
        List<Event> events = eventDAO.getAllEvents();
        int maxRegistrations = 0;
        int mostPopularId = -1;
        
        for (Event event : events) {
            int registrations = eventDAO.getRegistrationCount(event.getEventId());
            if (registrations > maxRegistrations) {
                maxRegistrations = registrations;
                mostPopularId = event.getEventId();
            }
        }
        return mostPopularId;
    }

    public int getEventAttendance(int eventId) {
        List<Registration> registrations = registrationDAO.getRegistrationsByEvent(eventId);
        int attended = 0;
        for (Registration reg : registrations) {
            if (reg.isAttended()) {
                attended++;
            }
        }
        return attended;
    }

    public double getEventAttendanceRate(int eventId) {
        List<Registration> registrations = registrationDAO.getRegistrationsByEvent(eventId);
        if (registrations.isEmpty()) return 0;
        
        int attended = 0;
        for (Registration reg : registrations) {
            if (reg.isAttended()) {
                attended++;
            }
        }
        return (double) attended / registrations.size() * 100;
    }

    public int getTopPerformerStudentId() {
        List<Event> events = eventDAO.getAllEvents();
        Map<Integer, Integer> studentScores = new HashMap<>();
        
        for (Event event : events) {
            List<Result> results = resultDAO.getResultsByEvent(event.getEventId());
            for (Result result : results) {
                int studentId = result.getStudentId();
                studentScores.put(studentId, studentScores.getOrDefault(studentId, 0) + result.getPoints());
            }
        }
        
        int topStudent = -1;
        int maxScore = 0;
        for (Map.Entry<Integer, Integer> entry : studentScores.entrySet()) {
            if (entry.getValue() > maxScore) {
                maxScore = entry.getValue();
                topStudent = entry.getKey();
            }
        }
        return topStudent;
    }

    public int getStudentTotalScore(int studentId) {
        List<Result> results = resultDAO.getResultsByStudent(studentId);
        int totalScore = 0;
        for (Result result : results) {
            totalScore += result.getPoints();
        }
        return totalScore;
    }

    public int getStudentParticipationCount(int studentId) {
        return registrationDAO.getRegistrationsByStudent(studentId).size();
    }
}
