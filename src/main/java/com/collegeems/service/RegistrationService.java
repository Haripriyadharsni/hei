package com.collegeems.service;

import com.collegeems.dao.RegistrationDAO;
import com.collegeems.dao.EventDAO;
import com.collegeems.model.Registration;
import com.collegeems.model.Event;
import com.collegeems.util.Constants;

import java.util.List;

public class RegistrationService {
    private RegistrationDAO registrationDAO = new RegistrationDAO();
    private EventDAO eventDAO = new EventDAO();
    private NotificationService notificationService = new NotificationService();

    public boolean registerStudent(int eventId, int studentId) {
        // Check if event has available seats
        Event event = eventDAO.getEventById(eventId);
        if (event == null) return false;

        int registeredCount = eventDAO.getRegistrationCount(eventId);
        
        Registration registration = new Registration(eventId, studentId);
        
        // If event is full, add to waitlist
        if (registeredCount >= event.getMaxCapacity()) {
            registration.setStatus(Constants.REGISTRATION_STATUS_WAITLISTED);
        }
        
        if (registrationDAO.registerStudent(registration)) {
            notificationService.notifyRegistrationSuccess(studentId, eventId, event.getEventName());
            return true;
        }
        return false;
    }

    public Registration getRegistration(int eventId, int studentId) {
        return registrationDAO.getRegistration(eventId, studentId);
    }

    public List<Registration> getStudentRegistrations(int studentId) {
        return registrationDAO.getRegistrationsByStudent(studentId);
    }

    public List<Registration> getEventRegistrations(int eventId) {
        return registrationDAO.getRegistrationsByEvent(eventId);
    }

    public boolean updateRegistrationStatus(int registrationId, String status) {
        return registrationDAO.updateRegistrationStatus(registrationId, status);
    }

    public boolean updatePaymentStatus(int registrationId, String paymentStatus) {
        return registrationDAO.updatePaymentStatus(registrationId, paymentStatus);
    }

    public boolean markAttendance(int registrationId) {
        return registrationDAO.markAttendance(registrationId);
    }

    public boolean cancelRegistration(int registrationId) {
        return registrationDAO.cancelRegistration(registrationId);
    }

    public boolean isStudentRegistered(int eventId, int studentId) {
        return registrationDAO.isStudentRegistered(eventId, studentId);
    }

    public int getWaitlistCount(int eventId) {
        List<Registration> registrations = registrationDAO.getRegistrationsByEvent(eventId);
        int count = 0;
        for (Registration reg : registrations) {
            if (Constants.REGISTRATION_STATUS_WAITLISTED.equals(reg.getStatus())) {
                count++;
            }
        }
        return count;
    }

    public List<Registration> getWaitlistedStudents(int eventId) {
        List<Registration> registrations = registrationDAO.getRegistrationsByEvent(eventId);
        registrations.removeIf(r -> !Constants.REGISTRATION_STATUS_WAITLISTED.equals(r.getStatus()));
        return registrations;
    }
}
