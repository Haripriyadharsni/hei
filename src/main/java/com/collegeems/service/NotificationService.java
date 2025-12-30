package com.collegeems.service;

import com.collegeems.dao.NotificationDAO;
import com.collegeems.model.Notification;
import com.collegeems.util.Constants;

import java.util.List;

public class NotificationService {
    private NotificationDAO notificationDAO = new NotificationDAO();

    public boolean sendNotification(int recipientId, String title, String message, String type) {
        Notification notification = new Notification(recipientId, title, message, type);
        return notificationDAO.createNotification(notification);
    }

    public boolean sendNotification(int recipientId, int eventId, String title, String message, String type) {
        Notification notification = new Notification(recipientId, title, message, type);
        notification.setEventId(eventId);
        return notificationDAO.createNotification(notification);
    }

    public List<Notification> getUserNotifications(int userId) {
        return notificationDAO.getNotificationsByUser(userId);
    }

    public List<Notification> getUnreadNotifications(int userId) {
        return notificationDAO.getUnreadNotifications(userId);
    }

    public boolean markAsRead(int notificationId) {
        return notificationDAO.markAsRead(notificationId);
    }

    public boolean deleteNotification(int notificationId) {
        return notificationDAO.deleteNotification(notificationId);
    }

    public int getUnreadCount(int userId) {
        return notificationDAO.getUnreadCount(userId);
    }

    public void notifyRegistrationSuccess(int studentId, int eventId, String eventName) {
        sendNotification(studentId, eventId, "Registration Successful", 
            "You have been successfully registered for " + eventName, 
            Constants.NOTIF_REGISTRATION);
    }

    public void notifyResultDeclared(int studentId, int eventId, String eventName, String result) {
        sendNotification(studentId, eventId, "Results Declared", 
            "Results for " + eventName + " have been declared. " + result, 
            Constants.NOTIF_RESULT);
    }

    public void notifyScheduleChange(int studentId, int eventId, String eventName, String changeMessage) {
        sendNotification(studentId, eventId, "Schedule Changed", 
            "Schedule for " + eventName + " has changed. " + changeMessage, 
            Constants.NOTIF_SCHEDULE_CHANGE);
    }

    public void notifyEventUpdate(int studentId, int eventId, String eventName, String updateMessage) {
        sendNotification(studentId, eventId, "Event Update", 
            eventName + " has been updated. " + updateMessage, 
            Constants.NOTIF_EVENT_UPDATE);
    }
}
