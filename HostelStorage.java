import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Saves and loads hostel data as plain CSV files, so rooms, students
 * and allocations survive closing the app. Day 3.
 *
 * Files (created next to the program):
 *   rooms.csv    — one line per room: roomNo,capacity,occupants
 *                  where occupants is a semicolon-separated list of
 *                  roll numbers (empty when the room is empty)
 *   students.csv — one line per student: name,rollNo,course,roomNo
 *                  where roomNo is empty when not allocated yet
 *
 * Commas inside values are replaced with a space on save, because
 * commas separate the columns. A missing file simply means
 * "nothing saved yet" — it is not an error. A malformed line is
 * skipped with a warning instead of crashing the load.
 */
public class HostelStorage {

    public static final String ROOMS_FILE = "rooms.csv";
    public static final String STUDENTS_FILE = "students.csv";

    // --- Rooms ---

    public static void saveRooms(List<Room> rooms) {
        try (PrintWriter out = new PrintWriter(new FileWriter(ROOMS_FILE))) {
            out.println("roomNo,capacity,occupants");
            for (Room room : rooms) {
                String occupants = String.join(";", room.getOccupantRollNos());
                out.println(safe(room.getRoomNo()) + ","
                        + room.getCapacity() + ","
                        + safe(occupants));
            }
        } catch (IOException e) {
            System.out.println("Could not save rooms: " + e.getMessage());
        }
    }

    public static List<Room> loadRooms() {
        List<Room> rooms = new ArrayList<>();
        try (BufferedReader in = new BufferedReader(new FileReader(ROOMS_FILE))) {
            String line = in.readLine(); // header line
            while ((line = in.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length != 3) {
                    System.out.println("Skipping bad room line: " + line);
                    continue;
                }
                try {
                    String roomNo = parts[0].trim();
                    int capacity = Integer.parseInt(parts[1].trim());
                    if (roomNo.isEmpty() || capacity <= 0) {
                        System.out.println("Skipping bad room line: " + line);
                        continue;
                    }
                    Room room = new Room(roomNo, capacity);
                    String occupantsText = parts[2].trim();
                    if (!occupantsText.isEmpty()) {
                        for (String rollNo : occupantsText.split(";")) {
                            String trimmed = rollNo.trim();
                            if (!trimmed.isEmpty()) {
                                room.getOccupantRollNos().add(trimmed);
                            }
                        }
                    }
                    rooms.add(room);
                } catch (NumberFormatException e) {
                    System.out.println("Skipping bad room line: " + line);
                }
            }
        } catch (IOException e) {
            // No saved file yet — start with no rooms.
        }
        return rooms;
    }

    // --- Students ---

    public static void saveStudents(List<Student> students) {
        try (PrintWriter out = new PrintWriter(new FileWriter(STUDENTS_FILE))) {
            out.println("name,rollNo,course,roomNo");
            for (Student student : students) {
                out.println(safe(student.getName()) + ","
                        + safe(student.getRollNo()) + ","
                        + safe(student.getCourse()) + ","
                        + safe(student.getRoomNo()));
            }
        } catch (IOException e) {
            System.out.println("Could not save students: " + e.getMessage());
        }
    }

    public static List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        try (BufferedReader in = new BufferedReader(new FileReader(STUDENTS_FILE))) {
            String line = in.readLine(); // header line
            while ((line = in.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }
                String[] parts = line.split(",", -1);
                if (parts.length != 4) {
                    System.out.println("Skipping bad student line: " + line);
                    continue;
                }
                String name = parts[0].trim();
                String rollNo = parts[1].trim();
                String course = parts[2].trim();
                String roomNo = parts[3].trim();
                if (name.isEmpty() || rollNo.isEmpty()) {
                    System.out.println("Skipping bad student line: " + line);
                    continue;
                }
                if (course.isEmpty()) {
                    course = "Not specified";
                }
                students.add(new Student(name, rollNo, course, roomNo));
            }
        } catch (IOException e) {
            // No saved file yet — start with no students.
        }
        return students;
    }

    // Commas would break the CSV columns, so replace them with spaces.
    private static String safe(String value) {
        return value == null ? "" : value.replace(",", " ");
    }
}
