# College Event Management System - Project Summary

## Project Overview

A **console-based Java application** that provides a simple, menu-driven interface for managing college events. The system allows administrators to create events, students to register, and organizers to view participant lists.

**Status**: ✓ Complete and Ready to Use
**Version**: 1.0
**Created**: December 29, 2025

---

## Requirements Fulfilled

### ✓ Menu-Driven Interface
- Clean, formatted console menu
- 5 main options: Add Event, Register Student, View Participants, List Events, Exit
- Easy navigation with numeric input

### ✓ Add Event (Admin Function)
- Password-protected (admin123)
- Input validation for event name uniqueness
- Captures: Event name, type, venue, capacity
- Prevents duplicate event names

### ✓ Register Student
- Student data collection: ID, name, department, email
- Event selection from available list
- Duplicate registration prevention
- Capacity management - prevents over-registration
- Confirmation message on successful registration

### ✓ Show Participants (Organizer Function)
- Password-protected (organizer123)
- Displays formatted table of all registered students
- Shows: Student ID, Name, Department, Email
- Organized presentation with headers and separators

### ✓ Data Storage
- **Events**: ArrayList<Event> - Stores all event objects
- **Registrations**: Map<String, List<Student>> - Maps event names to student lists
- **In-Memory**: Fast and simple, no database required

### ✓ Error Handling
- Invalid input validation
- Duplicate event prevention
- Duplicate student registration prevention
- Non-existent event handling
- Capacity limit enforcement
- Password authentication
- Empty field validation

### ✓ Continuous Operation
- Loop-based menu system
- Continues running until user selects Exit
- Proper resource management (Scanner closure)

---

## Project Structure

```
clg ela har/
│
├── src/main/java/com/collegeems/
│   ├── EventManagementSystem.java
│   │   ├── Main application class
│   │   ├── Menu system implementation
│   │   ├── Event management logic
│   │   ├── Student registration logic
│   │   └── Participant viewing logic
│   │
│   └── model/
│       ├── Event.java
│       │   ├── Event name, type, date, venue
│       │   ├── Capacity management
│       │   └── Serializable for future persistence
│       │
│       └── Student.java
│           ├── Student ID, name, department
│           ├── Email
│           └── Serializable for future persistence
│
├── database/
│   └── schema.sql (Not used in console version)
│
├── config/ (Configuration files)
├── resources/ (Resource files)
│
├── README.md (Comprehensive documentation)
├── QUICKSTART.md (Quick reference guide)
├── run.bat (Windows batch script)
├── run.sh (Linux/Mac shell script)
└── PROJECT_SUMMARY.md (This file)
```

---

## Key Features

| Feature | Description |
|---------|------------|
| **Menu-Driven UI** | Clean, formatted console interface with clear options |
| **Event Management** | Admin can create events with multiple attributes |
| **Student Registration** | Students can register for events with validation |
| **Participant Viewing** | Organizers can view detailed participant lists |
| **Capacity Management** | Prevents registration when event reaches capacity |
| **Data Validation** | Comprehensive input validation and error handling |
| **Authentication** | Password protection for admin and organizer functions |
| **Duplicate Prevention** | Prevents duplicate events and duplicate registrations |
| **Sample Data** | Pre-loaded with 3 sample events for testing |
| **Formatted Output** | Table-based display for easy reading |

---

## Class Specifications

### EventManagementSystem.java

**Purpose**: Main application class containing all business logic and UI

**Key Methods**:
```java
// Menu and UI
start()                      // Starts the application
displayMainMenu()           // Displays main menu options

// Admin Functions
addEventMenu()             // Admin event creation
initializeSampleData()     // Loads sample events

// Student Functions
registerStudentMenu()      // Student registration process

// Organizer Functions
viewParticipantsMenu()     // View participants

// Utility Functions
listAllEvents()            // Display all events in table format
eventExists()              // Check for duplicate events
isStudentRegistered()      // Check duplicate registrations
getInput()                 // Get integer input
getIntInput()              // Parse integer input with validation

// Constants
ADMIN_PASSWORD = "admin123"
ORGANIZER_PASSWORD = "organizer123"
```

**Data Members**:
```java
List<Event> events                      // Stores all events
Map<String, List<Student>> registrations // Maps events to students
Scanner scanner                          // User input handler
```

### Event.java

**Purpose**: Model class representing an event

**Attributes**:
```java
String eventName          // Unique event name
String eventType          // Type: technical, cultural, workshop, sports, other
LocalDateTime eventDate   // Event date and time
String venue              // Event location
int capacity              // Maximum capacity
```

**Methods**:
```java
// Getters and Setters for all attributes
toString()                // String representation
equals()                  // Comparison based on event name
hashCode()                // Hash code based on event name
```

**Features**:
- Serializable for potential file persistence
- Equality based on event name (case-insensitive)
- Complete getter/setter implementation

### Student.java

**Purpose**: Model class representing a student

**Attributes**:
```java
String studentId          // Unique student identifier
String studentName        // Full name
String department         // Department/Faculty
String email              // Email address
```

**Methods**:
```java
// Getters and Setters for all attributes
toString()                // String representation
equals()                  // Comparison based on student ID
hashCode()                // Hash code based on student ID
```

**Features**:
- Serializable for potential file persistence
- Equality based on student ID (case-insensitive)
- Complete getter/setter implementation

---

## Data Flow Diagram

```
User Input
    ↓
[Main Menu Display]
    ↓
┌───┴────┬──────────────┬───────────────┬──────────┬─────────┐
│        │              │               │          │         │
1      2              3              4          5
│        │              │               │          │         │
↓        ↓              ↓               ↓          ↓         ↓
Add   Register      View All       View      Exit
Event Student      Events      Participants
│        │              │               │
↓        ↓              ↓               ↓
├─────────────────────────────────────┤
│     EVENT & REGISTRATION STORAGE    │
│  List<Event>                        │
│  Map<String, List<Student>>         │
├─────────────────────────────────────┤
│     VALIDATION & ERROR HANDLING     │
│  - Duplicate check                  │
│  - Capacity check                   │
│  - Input validation                 │
├─────────────────────────────────────┤
```

---

## Sample Data

**Pre-loaded Events**:

1. **TechFest 2025**
   - Type: Technical
   - Venue: Auditorium
   - Capacity: 100
   - Date: Current date/time

2. **Cultural Night**
   - Type: Cultural
   - Venue: Open Ground
   - Capacity: 150
   - Date: Current date/time

3. **Java Workshop**
   - Type: Workshop
   - Venue: Lab A
   - Capacity: 50
   - Date: Current date/time

---

## Usage Scenarios

### Scenario 1: Creating an Event
```
Step 1: Select "1. Add Event (Admin)"
Step 2: Enter password: admin123
Step 3: Enter event details
Step 4: Event is added to the system
Step 5: Return to main menu
```

### Scenario 2: Registering a Student
```
Step 1: Select "2. Register Student"
Step 2: Enter student information (ID, Name, Department, Email)
Step 3: View list of available events
Step 4: Select an event to register for
Step 5: Receive confirmation message
Step 6: Return to main menu
```

### Scenario 3: Viewing Participants
```
Step 1: Select "3. Show Participants (Organizer)"
Step 2: Enter password: organizer123
Step 3: View list of available events
Step 4: Select an event
Step 5: View formatted table of all registered students
Step 6: Return to main menu
```

---

## Validation Rules

| Action | Validation |
|--------|-----------|
| Add Event | Event name must be unique (case-insensitive) |
| Add Event | Capacity must be > 0 |
| Register Student | Student ID cannot be empty |
| Register Student | Student name cannot be empty |
| Register Student | Event must exist |
| Register Student | Event must have available capacity |
| Register Student | Student cannot register twice |
| View Participants | Admin/Organizer password must be correct |
| View Participants | Event must exist |

---

## Error Messages

| Error | Message |
|-------|---------|
| Invalid admin password | "✗ Invalid admin password! Access denied." |
| Duplicate event | "✗ Event '[name]' already exists!" |
| Invalid capacity | "✗ Capacity must be greater than 0!" |
| Empty field | "✗ [Field] cannot be empty!" |
| Invalid selection | "✗ Invalid [selection type] selection!" |
| Event full | "✗ Event '[name]' is full! Maximum capacity reached." |
| Duplicate registration | "✗ Student [name] is already registered for [event]!" |
| No events | "✗ No events available [for registration/to view]!" |

---

## Compilation Instructions

### Windows (Command Prompt)
```bash
cd src\main\java
javac com/collegeems/*.java com/collegeems/model/*.java
```

### Linux/Mac (Terminal)
```bash
cd src/main/java
javac com/collegeems/*.java com/collegeems/model/*.java
```

---

## Execution Instructions

### Method 1: Using Batch/Shell Script
```
Windows: Double-click run.bat
Linux/Mac: bash run.sh
```

### Method 2: Direct Java Command
```
Windows: java -cp src\main\java com.collegeems.EventManagementSystem
Linux/Mac: java -cp src/main/java com.collegeems.EventManagementSystem
```

### Method 3: From IDE
- Import project in IDE (Eclipse, IntelliJ, VS Code)
- Right-click EventManagementSystem.java
- Select "Run As" → "Java Application"

---

## Potential Enhancements

### Short Term
- [ ] File-based persistence (save/load to CSV or JSON)
- [ ] Search and filter events
- [ ] Event cancellation
- [ ] View student registration history

### Medium Term
- [ ] Database integration (MySQL/PostgreSQL)
- [ ] User account management
- [ ] Email notifications
- [ ] Waitlist functionality
- [ ] Event feedback/ratings

### Long Term
- [ ] Web application (JSP/Servlet)
- [ ] Mobile app integration
- [ ] Real-time notifications
- [ ] Analytics and reporting
- [ ] Certificate generation
- [ ] Payment integration

---

## Technical Stack

| Component | Technology |
|-----------|-----------|
| Language | Java 8+ |
| UI | Console (text-based) |
| Data Storage | In-Memory (ArrayList, HashMap) |
| Build | Javac (included in JDK) |
| Serialization | Java Serializable |

---

## Performance Characteristics

| Operation | Time Complexity | Space Complexity |
|-----------|-----------------|------------------|
| Add Event | O(n) - checks duplicates | O(1) |
| Register Student | O(n) - checks duplicates | O(1) |
| View Participants | O(n) - table generation | O(n) |
| List All Events | O(n) - displays all | O(n) |
| Check Capacity | O(n) - counts registrations | O(1) |

*n = number of events/students*

---

## File Sizes

| File | Lines | Size (approx) |
|------|-------|---------------|
| EventManagementSystem.java | 400+ | 15 KB |
| Event.java | 80 | 3 KB |
| Student.java | 80 | 3 KB |
| Total | 560+ | 21 KB |

---

## System Requirements

- **Java Version**: JDK 8 or higher
- **RAM**: 50 MB minimum
- **Storage**: 100 KB for source code
- **OS**: Windows, Linux, macOS (any OS with Java support)

---

## Testing Recommendations

1. **Functional Testing**
   - Test each menu option
   - Verify event creation
   - Test student registration
   - Check participant viewing

2. **Edge Cases**
   - Empty inputs
   - Duplicate registrations
   - Full events
   - Invalid passwords
   - Maximum capacity scenarios

3. **User Experience**
   - Menu clarity
   - Error messages
   - Output formatting
   - Input handling

---

## Troubleshooting

**Issue**: Java not found
- **Solution**: Install JDK and add to system PATH

**Issue**: Compilation errors
- **Solution**: Ensure all files are in correct directories

**Issue**: ClassNotFound exception
- **Solution**: Check classpath when running java command

**Issue**: Data lost after exit
- **Solution**: This is normal - data is in-memory only. Add file persistence if needed.

---

## Code Quality

- **Comments**: Clear and concise
- **Naming**: Descriptive variable and method names
- **Structure**: Well-organized with separation of concerns
- **Error Handling**: Comprehensive validation
- **Formatting**: Consistent indentation and style

---

## Version History

| Version | Date | Changes |
|---------|------|---------|
| 1.0 | 29-Dec-2025 | Initial release |

---

## Author Notes

This project demonstrates:
- Object-oriented programming principles
- Data structure usage (List, Map, ArrayList, HashMap)
- User input validation
- Menu-driven application design
- In-memory data management
- String manipulation and formatting

---

**Status**: ✓ Ready for Use and Deployment

**Next Step**: Run the application using `run.bat` (Windows) or `run.sh` (Linux/Mac)

---

For more detailed information, see:
- README.md - Full documentation
- QUICKSTART.md - Quick reference guide
