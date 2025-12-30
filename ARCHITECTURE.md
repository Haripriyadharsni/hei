# College Event Management System - Architecture & Design

## System Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                     USER INTERFACE LAYER                        │
│                   (Console Menu-Driven)                         │
│  ┌───────────────┬──────────────┬──────────────┬────────────┐  │
│  │  Main Menu    │ Input Handler│  Output      │ Formatting │  │
│  │  Display      │              │  Display     │            │  │
│  └───────────────┴──────────────┴──────────────┴────────────┘  │
└──────────────────────────┬──────────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────────┐
│               BUSINESS LOGIC LAYER                              │
│         (EventManagementSystem.java)                            │
│  ┌──────────────┬─────────────┬──────────────┬────────────┐   │
│  │ Admin Ops    │ Student Ops │ Organizer    │ Utilities  │   │
│  │              │             │ Ops          │            │   │
│  │ - Add Event  │ - Register  │ - View Parti-│ - Validate │   │
│  │              │   Student   │   cipants    │ - Format   │   │
│  │              │             │              │ - Parse    │   │
│  └──────────────┴─────────────┴──────────────┴────────────┘   │
└──────────────────────────┬──────────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────────┐
│                 DATA MODEL LAYER                                │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  Event.java                    Student.java             │  │
│  │  ┌──────────────────────────┐  ┌──────────────────────┐ │  │
│  │  │ - eventName              │  │ - studentId         │ │  │
│  │  │ - eventType              │  │ - studentName       │ │  │
│  │  │ - eventDate              │  │ - department        │ │  │
│  │  │ - venue                  │  │ - email             │ │  │
│  │  │ - capacity               │  │                     │ │  │
│  │  └──────────────────────────┘  └──────────────────────┘ │  │
│  └──────────────────────────────────────────────────────────┘  │
└──────────────────────────┬──────────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────────┐
│              IN-MEMORY DATA STORAGE LAYER                       │
│  ┌──────────────────────────────────────────────────────────┐  │
│  │  ArrayList<Event>                                         │  │
│  │  - Stores all events                                      │  │
│  │  - No duplicates allowed                                  │  │
│  │  - Fast retrieval O(n)                                    │  │
│  │                                                            │  │
│  │  Map<String, List<Student>>                               │  │
│  │  - Key: Event name (String)                               │  │
│  │  - Value: List of registered students                     │  │
│  │  - Manages registrations per event                        │  │
│  └──────────────────────────────────────────────────────────┘  │
└──────────────────────────────────────────────────────────────────┘
```

## Class Diagram

```
┌────────────────────────────────────────┐
│        EventManagementSystem            │
├────────────────────────────────────────┤
│ - events: ArrayList<Event>              │
│ - registrations: Map<String,            │
│   List<Student>>                        │
│ - scanner: Scanner                      │
│ - ADMIN_PASSWORD: String                │
│ - ORGANIZER_PASSWORD: String            │
├────────────────────────────────────────┤
│ + start(): void                         │
│ + displayMainMenu(): void               │
│ + addEventMenu(): void                  │
│ + registerStudentMenu(): void           │
│ + viewParticipantsMenu(): void          │
│ + listAllEvents(): void                 │
│ + eventExists(String): boolean          │
│ + isStudentRegistered(String, String):  │
│   boolean                               │
│ + getInput(): int                       │
│ + getIntInput(): int                    │
│ + main(String[]): void                  │
└────────────────────────────────────────┘
           │                    │
           ├────────┬───────────┤
           │        │           │
           ▼        ▼           ▼
      ┌─────────┐ ┌──────────┐ ┌─────────────┐
      │  Event  │ │ Student  │ │  Scanner    │
      ├─────────┤ ├──────────┤ │ (Java API)  │
      │ - name  │ │ - id     │ └─────────────┘
      │ - type  │ │ - name   │
      │ - date  │ │ - dept   │
      │ - venue │ │ - email  │
      │ - cap   │ │          │
      └─────────┘ └──────────┘
```

## Data Flow for Event Addition

```
Start: Admin requests to add event
    │
    ▼
[Request password]
    │
    ├─→ Wrong password? → Display error → Return
    │
    ▼
[Get event name from input]
    │
    ├─→ Check if empty? → Display error → Retry
    │
    ▼
[Check for duplicate event name]
    │
    ├─→ Duplicate exists? → Display error → Return
    │
    ▼
[Get remaining event details]
│   ├─ Event type
│   ├─ Venue
│   └─ Capacity
    │
    ├─→ Invalid capacity? → Display error → Return
    │
    ▼
[Create Event object]
    │
    ▼
[Add to ArrayList<Event>]
    │
    ▼
[Initialize registration list in Map]
    │
    ▼
[Display success message]
    │
    ▼
End: Return to main menu
```

## Data Flow for Student Registration

```
Start: Student requests registration
    │
    ▼
[Get student information]
│   ├─ Student ID
│   ├─ Student Name
│   ├─ Department
│   └─ Email
    │
    ├─→ Empty fields? → Display error → Return
    │
    ▼
[Display available events]
    │
    ├─→ No events? → Display error → Return
    │
    ▼
[Student selects event]
    │
    ├─→ Invalid selection? → Display error → Return
    │
    ▼
[Get selected Event object]
    │
    ▼
[Check: Event at capacity?]
    │
    ├─→ Yes → Display error → Return
    │
    ▼
[Check: Student already registered?]
    │
    ├─→ Yes → Display error → Return
    │
    ▼
[Create Student object]
    │
    ▼
[Add to Map<String, List<Student>>]
    │
    ▼
[Display success message with details]
    │
    ▼
End: Return to main menu
```

## Data Flow for Viewing Participants

```
Start: Organizer requests to view participants
    │
    ▼
[Request password]
    │
    ├─→ Wrong password? → Display error → Return
    │
    ▼
[Check if events exist]
    │
    ├─→ No events? → Display message → Return
    │
    ▼
[Display available events with count]
    │
    ▼
[Organizer selects event]
    │
    ├─→ Invalid selection? → Display error → Return
    │
    ▼
[Retrieve event from ArrayList]
    │
    ▼
[Get registration list from Map using event name]
    │
    ▼
[Format and display table]
│   ├─ Header: Event name
│   ├─ Column: ID, Name, Department, Email
│   └─ Footer: Total count
    │
    ├─→ No participants? → Display message
    │
    ▼
End: Return to main menu
```

## State Diagram

```
                    ┌─────────────────┐
                    │  START PROGRAM  │
                    └────────┬────────┘
                             │
                             ▼
                    ┌─────────────────┐
                    │ DISPLAY MENU    │
                    │ & GET INPUT     │
                    └────────┬────────┘
                             │
             ┌───────────────┼───────────────┐
             │               │               │
             ▼               ▼               ▼
        ┌────────┐    ┌──────────┐    ┌────────────┐
        │ADD     │    │REGISTER  │    │VIEW        │
        │EVENT   │    │STUDENT   │    │PARTICIPANTS│
        │STATE   │    │STATE     │    │STATE       │
        └────┬───┘    └────┬─────┘    └─────┬──────┘
             │             │               │
             └─────────────┴───────────────┘
                           │
                    ┌──────▼──────┐
                    │ PROCESS     │
                    │ REQUEST     │
                    └──────┬──────┘
                           │
                    ┌──────▼──────┐
      ┌─────────────│ VALIDATE    │◄──────────┐
      │             │ & PROCESS   │           │
      │             └──────┬──────┘           │
      │                    │                  │
      │             ┌──────▼──────┐           │
      │             │UPDATE       │           │
      │             │STORAGE      │           │
      │             └──────┬──────┘           │
      │                    │                  │
      │             ┌──────▼──────┐           │
      │             │DISPLAY      │           │
      │             │RESULT/ERROR │           │
      │             └──────┬──────┘           │
      │                    │                  │
      │             ┌──────▼──────┐           │
      │             │VALID TO CONT│           │
      │             │? LOOP AGAIN │           │
      │             └──────┬──────┘           │
      │                    │                  │
      │                    ├─YES──────────────┘
      │                    │
      │                    NO
      │                    │
      ▼             ┌──────▼──────┐
   EXIT         ┌─│ EXIT?       │
                │  └─────────────┘
                │
                ├─NO: GO TO DISPLAY MENU
                │
                └─YES: CLOSE & END PROGRAM
```

## Module Dependencies

```
EventManagementSystem.java
        │
        ├─── Uses ──→ java.util.ArrayList
        ├─── Uses ──→ java.util.HashMap
        ├─── Uses ──→ java.util.List
        ├─── Uses ──→ java.util.Map
        ├─── Uses ──→ java.util.Scanner
        ├─── Uses ──→ java.time.LocalDateTime
        │
        ├─── Creates → Event.java
        │               ├─ Uses → java.io.Serializable
        │               ├─ Uses → java.time.LocalDateTime
        │
        └─── Creates → Student.java
                        ├─ Uses → java.io.Serializable
```

## Sequence Diagram: Registration Process

```
Student        UI              Logic           Storage
   │            │               │               │
   ├──Request──→│               │               │
   │  Register  │               │               │
   │            │               │               │
   │            ├──Prompt──────→│               │
   │            │  for Data     │               │
   │            │               │               │
   │←───────────┤←──Display─────┤               │
   │  Input     │  Form         │               │
   │   Form     │               │               │
   │            │               │               │
   ├──Enter────→│               │               │
   │  Details   │               │               │
   │            │               │               │
   │            ├──Validate────→│               │
   │            │  Data         │               │
   │            │               │               │
   │            │              [Check Duplicates]
   │            │              [Check Capacity]
   │            │               │               │
   │            │               ├──Add────────→│
   │            │               │  Student     │
   │            │               │               │
   │            │               │←──Confirm───┤
   │            │               │  Added      │
   │            │               │               │
   │            │←──Return OK───┤               │
   │            │               │               │
   │←──Success─┤               │               │
   │  Message  │               │               │
   │           │               │               │
```

## Error Handling Tree

```
User Input
    │
    ├─→ Menu Choice Validation
    │   ├─ Invalid → Return -1, Display Error
    │   └─ Valid → Process
    │
    ├─→ Add Event Flow
    │   ├─ Wrong Password
    │   │  └─ Return with error message
    │   ├─ Empty Event Name
    │   │  └─ Return with error message
    │   ├─ Duplicate Event Name
    │   │  └─ Return with error message
    │   └─ Invalid Capacity
    │       └─ Return with error message
    │
    ├─→ Register Student Flow
    │   ├─ Empty Student ID
    │   │  └─ Return with error message
    │   ├─ Empty Student Name
    │   │  └─ Return with error message
    │   ├─ Invalid Event Selection
    │   │  └─ Return with error message
    │   ├─ Event at Capacity
    │   │  └─ Return with error message
    │   └─ Duplicate Registration
    │       └─ Return with error message
    │
    └─→ View Participants Flow
        ├─ Wrong Password
        │  └─ Return with error message
        ├─ No Events
        │  └─ Display message and return
        └─ Invalid Event Selection
           └─ Return with error message
```

## Memory Model

```
┌─────────────────────────────────────────────┐
│          HEAP MEMORY (Runtime)              │
│                                             │
│  ┌──────────────────────────────────────┐  │
│  │  EventManagementSystem Instance      │  │
│  │  ┌──────────────────────────────┐   │  │
│  │  │ events: ArrayList<Event>     │   │  │
│  │  │ ┌──────────────────────────┐ │   │  │
│  │  │ │ [0]: Event Object        │ │   │  │
│  │  │ │ [1]: Event Object        │ │   │  │
│  │  │ │ [2]: Event Object        │ │   │  │
│  │  │ └──────────────────────────┘ │   │  │
│  │  │                              │   │  │
│  │  │ registrations: Map           │   │  │
│  │  │ ┌──────────────────────────┐ │   │  │
│  │  │ │"Event1" → [Student,      │ │   │  │
│  │  │ │            Student...]    │ │   │  │
│  │  │ │"Event2" → [Student,      │ │   │  │
│  │  │ │            Student...]    │ │   │  │
│  │  │ └──────────────────────────┘ │   │  │
│  │  └──────────────────────────────┘   │  │
│  └──────────────────────────────────────┘  │
│                                             │
│  [Scanner Object]                           │
│  [System.in Stream]                         │
│                                             │
└─────────────────────────────────────────────┘
```

---

**System Design**: Well-structured, modular, and maintainable
**Scalability**: Can handle moderate number of events and registrations
**Extensibility**: Ready for database integration or file persistence
