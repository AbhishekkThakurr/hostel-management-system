# Hostel Management System

A console-based Java app for managing hostel rooms and students — add rooms, register students, allocate rooms, and track who lives where.

**Status: Week 3 project, in progress (Day 6 of 7 done).**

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
- Input validation with retries (`InputValidator`): room and roll numbers (1–20 letters/digits/`-`/`_`), names (2–50 letters), courses (no commas/semicolons), and capacity (1–20) are checked and re-asked instead of failing; type `cancel` at any prompt to go back to the menu
- Cleaner grouped menu (Rooms / Students / Allocation & Reports / Manage records) showing free beds and waiting students at a glance; exit with `17`, `0`, `exit`, or `quit`; blank or wrong menu choices get a friendly hint
- Edit a student (name/course — blank keeps the current value) and edit a room's capacity (rejected if below the occupied-bed count)
- Vacate a room: free a student's bed and mark them unallocated again
- Transfer a student from their current room to another room with a free bed
- Delete a student (their bed is freed first) and delete a room (only when empty — occupied rooms must be vacated/transferred first); vacate, transfer and delete all ask for a yes/no confirmation

## Build plan for the week
| Day | Work |
| --- | --- |
| 1 | Project setup, Student and Room models, add / allocate / list ✅ |
| 2 | View allocations, search student or room, vacancy check ✅ |
| 3 | Save and load students and rooms from CSV files ✅ |
| 4 | Occupancy and fees report ✅ |
| 5 | Input validation and a cleaner menu ✅ |
| 6 | Edit, vacate, transfer and delete records ✅ |
| 7 | Final polish, sample data, complete README |

## Concepts used
Classes and objects, ArrayList, loops, switch, Scanner input, and basic validation (blank checks, duplicate checks, NumberFormatException handling). Search uses case-insensitive matching and partial name matching with `contains`. CSV persistence uses `BufferedReader` / `FileReader` and `PrintWriter` / `FileWriter` with try-with-resources; a missing file means "nothing saved yet", and malformed lines are skipped with a warning instead of crashing. The report uses percentage maths and `System.out.printf` formatting for one-decimal percentages, with the fee logic kept in its own `FeesReport` class. Day 5 validation lives in its own `InputValidator` class: regex checks with `String.matches`, range checks, retry loops that re-ask instead of failing, and a `cancel` escape at every prompt; commas and semicolons are rejected because the CSV files use them as separators. Day 6 record management adds setters on the models (`setName`, `setCourse`, `setCapacity`, `removeOccupant` with `removeIf`), optional edit prompts where blank keeps the current value, yes/no confirmation prompts before destructive actions, and guards that keep the two CSV files consistent — a capacity below the occupied count is refused, an occupied room cannot be deleted, and deleting or vacating a student always frees their bed in the room's occupant list.

## Data files
- `rooms.csv` — `roomNo,capacity,occupants` where occupants is a semicolon-separated list of roll numbers (empty when the room is empty)
- `students.csv` — `name,rollNo,course,roomNo` where roomNo is empty when not allocated yet

Both files are created next to the program and rewritten after every change (add, allocate, edit, vacate, transfer, delete).

## How to run
```bash
javac Student.java Room.java HostelStorage.java FeesReport.java InputValidator.java HostelManagement.java
java HostelManagement
```

## Example session
```text
===== Hostel Management System =====
Rooms: 0 (0 free bed(s))  |  Students: 0 (0 waiting)
--- Rooms ---
 1. Add a room
 4. List all rooms
 8. Search room
 9. Vacancy check
--- Students ---
 2. Add a student
 5. List all students
 7. Search student
--- Allocation & Reports ---
 3. Allocate a room to a student
 6. View allocations
10. Occupancy and fees report
--- Manage records ---
11. Edit a student
12. Edit a room capacity
13. Vacate a room (remove student from room)
14. Transfer a student to another room
15. Delete a student
16. Delete a room
17. Exit  (or type 0 / exit / quit)
Choose an option: 1
Enter room number: A-101
Enter room capacity (number of beds, 1-20): 3
Room A-101 added with capacity 3.
```

Invalid input is re-asked with a clear message (for example a capacity of `0` or `25` asks again), typing `cancel` at any prompt returns to the menu, and vacate/transfer/delete ask for a yes/no confirmation before changing anything.
