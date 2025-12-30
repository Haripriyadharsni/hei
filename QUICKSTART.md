# Quick Start Guide - College Event Management System

## Overview
A simple, console-based Java application for managing college events without a database.

## What It Does

1. **Admin Functions**
   - Add new events with name, type, venue, and capacity
   - Requires password authentication

2. **Student Functions**
   - Register for available events
   - View registration confirmation
   - Cannot register twice for the same event

3. **Organizer Functions**
   - View all participants registered for an event
   - See student details (ID, Name, Department, Email)
   - Requires password authentication

## Main Menu Options

```
┌─ Main Menu ─────────────────────────────┐
│ 1. Add Event (Admin)                   │
│ 2. Register Student                    │
│ 3. Show Participants (Organizer)       │
│ 4. List All Events                     │
│ 5. Exit                                │
└────────────────────────────────────────┘
```

## Step-by-Step Examples

### Example 1: Add a New Event (as Admin)
```
Choose: 1
Password: admin123
Event Name: Coding Competition
Event Type: technical
Venue: Computer Lab
Capacity: 75

✓ Event 'Coding Competition' added successfully!
```

### Example 2: Register a Student
```
Choose: 2
Student ID: STU001
Student Name: John Doe
Department: Computer Science
Email: john@college.edu
Select Event: 1 (TechFest 2025)

✓ Registration successful!
```

### Example 3: View Participants (as Organizer)
```
Choose: 3
Password: organizer123
Select Event: 1 (TechFest 2025)

--- Shows table of all registered students ---
```

## Passwords
- Admin: `admin123`
- Organizer: `organizer123`

## Key Features

✓ **User-Friendly Interface** - Clear menu with formatted output
✓ **Data Validation** - Checks for invalid inputs and duplicates
✓ **Capacity Management** - Prevents over-registration
✓ **Error Messages** - Helpful feedback for incorrect actions
✓ **In-Memory Storage** - Fast and simple data management

## Sample Events (Pre-loaded)

| Event | Type | Venue | Capacity |
|-------|------|-------|----------|
| TechFest 2025 | Technical | Auditorium | 100 |
| Cultural Night | Cultural | Open Ground | 150 |
| Java Workshop | Workshop | Lab A | 50 |

## Data Storage Details

**Events List**: ArrayList<Event>
- Stores all event objects
- Prevents duplicate event names

**Registrations Map**: Map<String, List<Student>>
- Key: Event name
- Value: List of registered students
- Manages student registrations per event

## System Flow

```
Start Program
    ↓
Display Main Menu
    ↓
User selects option (1-5)
    ↓
├─ Add Event → Admin Password → Get Event Details → Add to System
├─ Register Student → Get Student Info → Select Event → Register
├─ View Participants → Organizer Password → Select Event → Display List
├─ List Events → Show All Events
└─ Exit → Close Program
    ↓
(Loop until Exit selected)
```

## Error Handling Examples

```
Scenario 1: Register for non-existent event
✗ Invalid event selection!

Scenario 2: Duplicate student registration
✗ Student John Doe is already registered for TechFest 2025!

Scenario 3: Event at capacity
✗ Event 'TechFest 2025' is full! Maximum capacity reached.

Scenario 4: Wrong password
✗ Invalid admin password! Access denied.

Scenario 5: Empty student name
✗ Student name cannot be empty!
```

## Important Notes

- All data is **stored in memory only**
- Closing the program will **clear all data** (except sample data on restart)
- For persistent data, implement file I/O or database connection
- No internet/email features - notifications are console messages only

## Compilation & Running

```bash
# Compile all Java files
cd src/main/java
javac com/collegeems/*.java com/collegeems/model/*.java

# Run the application
java com.collegeems.EventManagementSystem
```

## Troubleshooting

**Q: How do I add a new event?**
A: Choose option 1, enter admin password (admin123), then provide event details.

**Q: I registered but don't see my name in participants list.**
A: Make sure you're using the organizer menu (option 3) with correct password.

**Q: Can I register for the same event twice?**
A: No, the system prevents duplicate registrations.

**Q: What happens if event is full?**
A: The system will display a message that the event is at maximum capacity.

**Q: Are my registrations saved?**
A: No, data is stored in memory only. Restarting the program resets all data except sample events.

## Next Steps

To enhance this system, consider:
1. Adding file persistence (save to file)
2. Integrating a database
3. Creating a GUI with JavaFX
4. Adding email notifications
5. Implementing waitlist functionality
6. Adding result management
7. Creating student/organizer login accounts

---

**Created**: December 29, 2025
**Version**: 1.0
**Status**: Ready to use
