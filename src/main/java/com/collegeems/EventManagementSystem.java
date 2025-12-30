package com.collegeems;

import com.collegeems.model.Event;
import com.collegeems.model.Student;

import java.time.LocalDateTime;
import java.util.*;

public class EventManagementSystem {
    private List<Event> events;
    private Map<String, List<Student>> registrations;
    private Scanner scanner;
    private static final String ADMIN_PASSWORD = "admin123";
    private static final String ORGANIZER_PASSWORD = "organizer123";

    public EventManagementSystem() {
        this.events = new ArrayList<>();
        this.registrations = new HashMap<>();
        this.scanner = new Scanner(System.in);
        initializeSampleData();
    }

    // Initialize with sample data for demonstration
    private void initializeSampleData() {
        Event event1 = new Event("TechFest 2025", "technical", LocalDateTime.of(2025, 3, 15, 9, 0), "Auditorium", 100);
        Event event2 = new Event("Cultural Night", "cultural", LocalDateTime.of(2025, 2, 28, 6, 0), "Open Ground", 150);
        Event event3 = new Event("Java Workshop", "workshop", LocalDateTime.of(2025, 2, 20, 10, 0), "Lab A", 50);

        events.add(event1);
        events.add(event2);
        events.add(event3);

        registrations.put("TechFest 2025", new ArrayList<>());
        registrations.put("Cultural Night", new ArrayList<>());
        registrations.put("Java Workshop", new ArrayList<>());
    }

    // GUI Methods
    public boolean addEvent(String name, String type, String venue, int capacity) {
        if (eventExists(name)) return false;
        
        Event event = new Event(name, type, LocalDateTime.now(), venue, capacity);
        events.add(event);
        registrations.put(name, new ArrayList<>());
        return true;
    }

    public boolean registerStudent(String studentId, String name, String department, String email, String eventName) {
        if (!eventExists(eventName)) return false;

        List<Student> participants = registrations.get(eventName);
        
        // Check if student already registered
        for (Student s : participants) {
            if (s.getStudentId().equalsIgnoreCase(studentId)) {
                return false;
            }
        }

        // Check capacity
        Event event = getEvent(eventName);
        if (event != null && participants.size() >= event.getCapacity()) {
            return false;
        }

        Student student = new Student(studentId, name, department, email);
        participants.add(student);
        return true;
    }

    public List<Student> getParticipants(String eventName) {
        return registrations.getOrDefault(eventName, new ArrayList<>());
    }

    // Remove a student's registration from an event
    public boolean removeRegistration(String eventName, String studentId) {
        List<Student> participants = registrations.get(eventName);
        if (participants == null) return false;
        return participants.removeIf(s -> s.getStudentId().equalsIgnoreCase(studentId));
    }

    // Flatten registrations for manage view
    public List<RegistrationEntry> getRegistrationEntries() {
        List<RegistrationEntry> entries = new ArrayList<>();
        for (Map.Entry<String, List<Student>> e : registrations.entrySet()) {
            for (Student s : e.getValue()) {
                entries.add(new RegistrationEntry(e.getKey(), s.getStudentId(), s.getStudentName(), s.getDepartment(), s.getEmail()));
            }
        }
        return entries;
    }

    public List<Event> getAllEvents() {
        return new ArrayList<>(events);
    }

    public List<java.util.Map.Entry<String, List<Student>>> getAllRegistrations() {
        return new ArrayList<>(registrations.entrySet());
    }

    public int getTotalEvents() {
        return events.size();
    }

    public int getTotalRegistrations() {
        int total = 0;
        for (List<Student> students : registrations.values()) {
            total += students.size();
        }
        return total;
    }

    private Event getEvent(String eventName) {
        for (Event event : events) {
            if (event.getEventName().equalsIgnoreCase(eventName)) {
                return event;
            }
        }
        return null;
    }

    // Console Methods (for backward compatibility)
    public void start() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║  College Event Management System        ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        boolean running = true;
        while (running) {
            displayMainMenu();
            int choice = getInput();

            switch (choice) {
                case 1:
                    addEventMenuConsole();
                    break;
                case 2:
                    registerStudentMenuConsole();
                    break;
                case 3:
                    viewParticipantsMenuConsole();
                    break;
                case 4:
                    listAllEventsConsole();
                    break;
                case 5:
                    System.out.println("\n✓ Thank you for using the system. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("\n✗ Invalid choice! Please try again.");
            }
        }
        scanner.close();
    }

    private void displayMainMenu() {
        System.out.println("\n┌─ Main Menu ─────────────────────────────┐");
        System.out.println("│ 1. Add Event (Admin)                   │");
        System.out.println("│ 2. Register Student                    │");
        System.out.println("│ 3. Show Participants (Organizer)       │");
        System.out.println("│ 4. List All Events                     │");
        System.out.println("│ 5. Exit                                │");
        System.out.println("└────────────────────────────────────────┘");
        System.out.print("Enter your choice (1-5): ");
    }

    private void addEventMenuConsole() {
        System.out.println("\n┌─ Add New Event ──────────────────────────┐");

        // Admin authentication
        System.out.print("Enter admin password: ");
        String password = scanner.nextLine().trim();

        if (!password.equals(ADMIN_PASSWORD)) {
            System.out.println("✗ Invalid admin password! Access denied.");
            return;
        }

        System.out.print("Enter event name: ");
        String eventName = scanner.nextLine().trim();

        // Check if event already exists
        if (eventExists(eventName)) {
            System.out.println("✗ Event '" + eventName + "' already exists!");
            return;
        }

        System.out.print("Enter event type (technical/cultural/workshop/sports/other): ");
        String eventType = scanner.nextLine().trim().toLowerCase();

        System.out.print("Enter venue: ");
        String venue = scanner.nextLine().trim();

        System.out.print("Enter capacity: ");
        int capacity = getIntInput();

        if (capacity <= 0) {
            System.out.println("✗ Capacity must be greater than 0!");
            return;
        }

        // Set event date to current time for simplicity
        LocalDateTime eventDate = LocalDateTime.now();

        Event event = new Event(eventName, eventType, eventDate, venue, capacity);
        events.add(event);
        registrations.put(eventName, new ArrayList<>());

        System.out.println("✓ Event '" + eventName + "' added successfully!");
        System.out.println("Event Details: " + event);
    }

    private void registerStudentMenuConsole() {
        System.out.println("\n┌─ Register Student ──────────────────────┐");

        System.out.print("Enter student ID: ");
        String studentId = scanner.nextLine().trim();

        if (studentId.isEmpty()) {
            System.out.println("✗ Student ID cannot be empty!");
            return;
        }

        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine().trim();

        if (studentName.isEmpty()) {
            System.out.println("✗ Student name cannot be empty!");
            return;
        }

        System.out.print("Enter department: ");
        String department = scanner.nextLine().trim();

        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();

        // Display available events
        if (events.isEmpty()) {
            System.out.println("✗ No events available for registration!");
            return;
        }

        System.out.println("\n--- Available Events ---");
        for (int i = 0; i < events.size(); i++) {
            Event event = events.get(i);
            int registeredCount = registrations.get(event.getEventName()).size();
            System.out.printf("%d. %s (Type: %s, Registered: %d/%d)%n", 
                i + 1, event.getEventName(), event.getEventType(), registeredCount, event.getCapacity());
        }

        System.out.print("Select event number: ");
        int eventChoice = getInput();

        if (eventChoice < 1 || eventChoice > events.size()) {
            System.out.println("✗ Invalid event selection!");
            return;
        }

        Event selectedEvent = events.get(eventChoice - 1);
        String eventName = selectedEvent.getEventName();

        // Check if capacity is full
        List<Student> eventRegistrations = registrations.get(eventName);
        if (eventRegistrations.size() >= selectedEvent.getCapacity()) {
            System.out.println("✗ Event '" + eventName + "' is full! Maximum capacity reached.");
            return;
        }

        // Check if student is already registered
        Student student = new Student(studentId, studentName, department, email);
        if (isStudentRegisteredConsole(eventName, studentId)) {
            System.out.println("✗ Student " + studentName + " is already registered for " + eventName + "!");
            return;
        }

        eventRegistrations.add(student);
        System.out.println("\n✓ Registration successful!");
        System.out.println("Student: " + studentName);
        System.out.println("Event: " + eventName);
        System.out.println("Registration Details: " + student);
    }

    private void viewParticipantsMenuConsole() {
        System.out.println("\n┌─ View Participants ─────────────────────┐");

        // Organizer authentication
        System.out.print("Enter organizer password: ");
        String password = scanner.nextLine().trim();

        if (!password.equals(ORGANIZER_PASSWORD)) {
            System.out.println("✗ Invalid organizer password! Access denied.");
            return;
        }

        if (events.isEmpty()) {
            System.out.println("✗ No events available!");
            return;
        }

        System.out.println("\n--- Available Events ---");
        for (int i = 0; i < events.size(); i++) {
            Event event = events.get(i);
            int registeredCount = registrations.get(event.getEventName()).size();
            System.out.printf("%d. %s (Registered: %d students)%n", 
                i + 1, event.getEventName(), registeredCount);
        }

        System.out.print("Select event number: ");
        int eventChoice = getInput();

        if (eventChoice < 1 || eventChoice > events.size()) {
            System.out.println("✗ Invalid event selection!");
            return;
        }

        Event selectedEvent = events.get(eventChoice - 1);
        String eventName = selectedEvent.getEventName();
        List<Student> participants = registrations.get(eventName);

        System.out.println("\n╔═══════════════════════════════════════════╗");
        System.out.println("║ Participants for: " + eventName);
        System.out.println("╚═══════════════════════════════════════════╝");

        if (participants.isEmpty()) {
            System.out.println("No students registered for this event yet.");
        } else {
            System.out.printf("%-10s | %-20s | %-15s | %-20s%n", "ID", "Name", "Department", "Email");
            System.out.println("─".repeat(75));

            for (Student student : participants) {
                System.out.printf("%-10s | %-20s | %-15s | %-20s%n",
                    student.getStudentId(),
                    student.getStudentName(),
                    student.getDepartment(),
                    student.getEmail());
            }
            System.out.println("─".repeat(75));
            System.out.println("Total Participants: " + participants.size());
        }
    }

    private void listAllEventsConsole() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║ All Events in the System               ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        if (events.isEmpty()) {
            System.out.println("No events available.");
            return;
        }

        System.out.printf("%-3s | %-25s | %-12s | %-20s | %-10s | %-10s%n",
            "No", "Event Name", "Type", "Venue", "Capacity", "Registered");
        System.out.println("─".repeat(90));

        for (int i = 0; i < events.size(); i++) {
            Event event = events.get(i);
            int registeredCount = registrations.get(event.getEventName()).size();
            System.out.printf("%-3d | %-25s | %-12s | %-20s | %-10d | %-10d%n",
                i + 1,
                event.getEventName(),
                event.getEventType(),
                event.getVenue(),
                event.getCapacity(),
                registeredCount);
        }
        System.out.println("─".repeat(90));
    }

    // Helper methods
    private boolean eventExists(String eventName) {
        for (Event event : events) {
            if (event.getEventName().equalsIgnoreCase(eventName)) {
                return true;
            }
        }
        return false;
    }

    private boolean isStudentRegisteredConsole(String eventName, String studentId) {
        List<Student> participants = registrations.get(eventName);
        if (participants != null) {
            for (Student student : participants) {
                if (student.getStudentId().equalsIgnoreCase(studentId)) {
                    return true;
                }
            }
        }
        return false;
    }

    private int getInput() {
        try {
            int input = Integer.parseInt(scanner.nextLine().trim());
            return input;
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input! Please enter a number.");
            return -1;
        }
    }

    private int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("✗ Invalid input! Please enter a valid number.");
            return -1;
        }
    }

    public static void main(String[] args) {
        EventManagementSystem system = new EventManagementSystem();
        system.start();
    }

    // Simple DTO for UI manage registrations
    public static class RegistrationEntry {
        private final String eventName;
        private final String studentId;
        private final String studentName;
        private final String department;
        private final String email;

        public RegistrationEntry(String eventName, String studentId, String studentName, String department, String email) {
            this.eventName = eventName;
            this.studentId = studentId;
            this.studentName = studentName;
            this.department = department;
            this.email = email;
        }

        public String getEventName() { return eventName; }
        public String getStudentId() { return studentId; }
        public String getStudentName() { return studentName; }
        public String getDepartment() { return department; }
        public String getEmail() { return email; }
    }
}
