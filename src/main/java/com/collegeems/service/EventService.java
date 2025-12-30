package com.collegeems.service;

import com.collegeems.dao.EventDAO;
import com.collegeems.dao.RegistrationDAO;
import com.collegeems.model.Event;
import com.collegeems.model.Registration;
import com.collegeems.util.Constants;

import java.util.List;

public class EventService {
    private EventDAO eventDAO = new EventDAO();
    private RegistrationDAO registrationDAO = new RegistrationDAO();
    private NotificationService notificationService = new NotificationService();

    public boolean createEvent(Event event) {
        return eventDAO.createEvent(event);
    }

    public Event getEventById(int eventId) {
        return eventDAO.getEventById(eventId);
    }

    public List<Event> getAllEvents() {
        return eventDAO.getAllEvents();
    }

    public List<Event> getEventsByStatus(String status) {
        return eventDAO.getEventsByStatus(status);
    }

    public List<Event> getUpcomingEvents() {
        return eventDAO.getEventsByStatus(Constants.EVENT_STATUS_UPCOMING);
    }

    public List<Event> getEventsByOrganizer(int organizerId) {
        return eventDAO.getEventsByOrganizer(organizerId);
    }

    public boolean updateEvent(Event event) {
        return eventDAO.updateEvent(event);
    }

    public boolean deleteEvent(int eventId) {
        return eventDAO.deleteEvent(eventId);
    }

    public boolean updateEventStatus(int eventId, String newStatus) {
        Event event = eventDAO.getEventById(eventId);
        if (event != null) {
            event.setStatus(newStatus);
            return eventDAO.updateEvent(event);
        }
        return false;
    }

    public int getAvailableSeats(int eventId) {
        Event event = eventDAO.getEventById(eventId);
        if (event != null) {
            int registeredCount = eventDAO.getRegistrationCount(eventId);
            return event.getMaxCapacity() - registeredCount;
        }
        return 0;
    }

    public boolean hasAvailableSeats(int eventId) {
        return getAvailableSeats(eventId) > 0;
    }

    public List<Registration> getEventRegistrations(int eventId) {
        return registrationDAO.getRegistrationsByEvent(eventId);
    }
}
