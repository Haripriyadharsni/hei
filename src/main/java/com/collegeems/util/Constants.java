package com.collegeems.util;

public class Constants {
    // User Roles
    public static final String ROLE_ADMIN = "admin";
    public static final String ROLE_STUDENT = "student";
    public static final String ROLE_ORGANIZER = "organizer";

    // Event Types
    public static final String EVENT_TYPE_TECHNICAL = "technical";
    public static final String EVENT_TYPE_CULTURAL = "cultural";
    public static final String EVENT_TYPE_WORKSHOP = "workshop";
    public static final String EVENT_TYPE_SPORTS = "sports";
    public static final String EVENT_TYPE_OTHER = "other";

    // Event Status
    public static final String EVENT_STATUS_UPCOMING = "upcoming";
    public static final String EVENT_STATUS_ONGOING = "ongoing";
    public static final String EVENT_STATUS_COMPLETED = "completed";
    public static final String EVENT_STATUS_CANCELLED = "cancelled";

    // Registration Status
    public static final String REGISTRATION_STATUS_REGISTERED = "registered";
    public static final String REGISTRATION_STATUS_WAITLISTED = "waitlisted";
    public static final String REGISTRATION_STATUS_CANCELLED = "cancelled";

    // Payment Status
    public static final String PAYMENT_PENDING = "pending";
    public static final String PAYMENT_PAID = "paid";
    public static final String PAYMENT_FAILED = "failed";

    // Notification Types
    public static final String NOTIF_EVENT_UPDATE = "event_update";
    public static final String NOTIF_REGISTRATION = "registration_confirmation";
    public static final String NOTIF_RESULT = "result_declared";
    public static final String NOTIF_SCHEDULE_CHANGE = "schedule_change";
    public static final String NOTIF_GENERAL = "general";

    // Messages
    public static final String MSG_LOGIN_SUCCESS = "Login successful!";
    public static final String MSG_LOGIN_FAILED = "Invalid username or password!";
    public static final String MSG_REGISTRATION_SUCCESS = "Registration successful!";
    public static final String MSG_EVENT_CREATED = "Event created successfully!";
    public static final String MSG_EVENT_UPDATED = "Event updated successfully!";
}
