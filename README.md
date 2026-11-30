# Hostel Management System

A console-based Java app for managing hostel rooms and students — add rooms, register students, allocate rooms, and track who lives where.

**Status: Week 3 project, in progress (Day 4 of 7 done).**

## Features (so far)
- Add a room with a room number and bed capacity
- Add a student with a name, roll number, and course
- Allocate a room to a student (only if the room exists and has a free bed)
- List all rooms with capacity, occupied beds, and free beds
- List all students with their allocated room (or "Not allocated")
- Duplicate room numbers and duplicate roll numbers are rejected
- View allocations: allocated students with their rooms, plus who is still waiting
- Search a student by roll number or part of their name
- Search a room by number to see its occupants by name
- Vacancy check: free beds per room, total free beds, and full-room count
- Data persists in CSV files (`rooms.csv`, `students.csv`) — rooms, students and allocations are reloaded on the next run
- Occupancy and fees report: total / occupied / free beds and occupancy %, overall and per room, plus monthly fees — expected collection from allocated students (Rs. 5000 per student), potential collection if full, amount lost to vacant beds, and a per-room fee breakdown

## Build plan for the week
| Day | Work |
| --- | --- |
| 1 | Project setup, Student and Room models, add / allocate / list ✅ |
| 2 | View allocations, search student or room, vacancy check ✅ |
| 3 | Save and load students and rooms from CSV files ✅ |
| 4 | Occupancy and fees report ✅ |
| 5 | Input validation and a cleaner menu |
| 6 | Edit, vacate, transfer and delete records |
| 7 | Final polish, sample data, complete README |

## Concepts used
Classes and objects, ArrayList, loops, switch, Scanner input, and basic validation (blank checks, duplicate checks, NumberFormatException handling). Search uses case-insensitive matching and partial name matching with `contains`. CSV persistence uses `BufferedReader` / `FileReader` and `PrintWriter` / `FileWriter` with try-with-resources; a missing file means "nothing saved yet", and malformed lines are skipped with a warning instead of crashing. The report uses percentage maths and `System.out.printf` formatting for one-decimal percentages, with the fee logic kept in its own `FeesReport` class.

## Data files
- `rooms.csv` — `roomNo,capacity,occupants` where occupants is a semicolon-separated list of roll numbers (empty when the room is empty)
- `students.csv` — `name,rollNo,course,roomNo` where roomNo is empty when not allocated yet

Both files are created next to the program and rewritten after every add or allocate.

## How to run
```bash
javac Student.java Room.java HostelStorage.java FeesReport.java HostelManagement.java
java HostelManagement
```

## Example session
```text
===== Hostel Management System =====
Rooms: 0  |  Students: 0
1. Add a room
2. Add a student
3. Allocate a room to a student
4. List all rooms
5. List all students
6. View allocations
7. Search student
8. Search room
9. Vacancy check
10. Occupancy and fees report
11. Exit
Choose an option: 1
Enter room number: A-101
Enter room capacity (number of beds): 3
Room A-101 added with capacity 3.
```
