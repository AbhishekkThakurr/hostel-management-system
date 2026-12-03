import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

/**
 * Occupancy and fees report for the Hostel Management System. Day 4.
 *
 * Occupancy: total beds, occupied beds, free beds and occupancy
 * percentage, overall and per room.
 *
 * Fees: every allocated student pays a fixed monthly hostel fee.
 * The report shows the expected monthly collection from allocated
 * students, the potential collection if every bed were full, and
 * the amount lost to vacant beds, plus a per-room fee breakdown.
 */
public class FeesReport {

    public static final int MONTHLY_FEE_PER_STUDENT = 5000;

    public static void printReport(List<Room> rooms, List<Student> students) {
        System.out.println("===== Occupancy and Fees Report =====");

        if (rooms.isEmpty()) {
            System.out.println("No rooms added yet. Add a room first (option 1).");
            return;
        }

        // --- Occupancy ---
        int totalBeds = 0;
        int occupiedBeds = 0;
        for (Room room : rooms) {
            totalBeds += room.getCapacity();
            occupiedBeds += room.getOccupiedCount();
        }
        int freeBeds = totalBeds - occupiedBeds;
        double occupancyPercent = totalBeds == 0 ? 0.0 : (occupiedBeds * 100.0 / totalBeds);

        System.out.println("--- Occupancy ---");
        System.out.println("Total rooms: " + rooms.size());
        System.out.println("Total beds: " + totalBeds);
        System.out.println("Occupied beds: " + occupiedBeds);
        System.out.println("Free beds: " + freeBeds);
        System.out.printf("Occupancy: %.1f%%%n", occupancyPercent);
        System.out.println("Per-room occupancy:");
        for (Room room : rooms) {
            double roomPercent = room.getCapacity() == 0 ? 0.0
                    : (room.getOccupiedCount() * 100.0 / room.getCapacity());
            System.out.printf("  Room %s: %d/%d occupied (%.1f%%), %d free%n",
                    room.getRoomNo(), room.getOccupiedCount(), room.getCapacity(),
                    roomPercent, room.getFreeBeds());
        }

        // --- Fees ---
        int allocatedStudents = 0;
        for (Student student : students) {
            if (student.isAllocated()) {
                allocatedStudents++;
            }
        }
        int expectedCollection = allocatedStudents * MONTHLY_FEE_PER_STUDENT;
        int potentialCollection = totalBeds * MONTHLY_FEE_PER_STUDENT;
        int lostToVacancy = potentialCollection - expectedCollection;

        System.out.println("--- Fees (per month) ---");
        System.out.println("Fee per student: Rs. " + MONTHLY_FEE_PER_STUDENT);
        System.out.println("Allocated students: " + allocatedStudents + " of " + students.size());
        System.out.println("Expected monthly collection: Rs. " + expectedCollection);
        System.out.println("Potential collection if full: Rs. " + potentialCollection);
        System.out.println("Lost to vacant beds: Rs. " + lostToVacancy);
        System.out.println("Per-room fees:");
        for (Room room : rooms) {
            int roomFees = room.getOccupiedCount() * MONTHLY_FEE_PER_STUDENT;
            System.out.println("  Room " + room.getRoomNo() + ": Rs. " + roomFees
                    + " (" + room.getOccupiedCount() + " student(s))");
        }

        if (students.isEmpty()) {
            System.out.println("No students added yet, so no fees are expected.");
        } else if (allocatedStudents < students.size()) {
            System.out.println("Note: " + (students.size() - allocatedStudents)
                    + " student(s) are still waiting for a room and pay no fee yet.");
        }
    }

    /** Day 7: writes the same report to a text file for sharing/printing. */
    public static void exportReport(List<Room> rooms, List<Student> students, String filename) {
        if (rooms.isEmpty()) {
            System.out.println("No rooms added yet. Add a room first (option 1).");
            return;
        }
        int totalBeds = 0;
        int occupiedBeds = 0;
        for (Room room : rooms) {
            totalBeds += room.getCapacity();
            occupiedBeds += room.getOccupiedCount();
        }
        int freeBeds = totalBeds - occupiedBeds;
        double occupancyPercent = totalBeds == 0 ? 0.0 : (occupiedBeds * 100.0 / totalBeds);
        int allocatedStudents = 0;
        for (Student student : students) {
            if (student.isAllocated()) {
                allocatedStudents++;
            }
        }
        int expectedCollection = allocatedStudents * MONTHLY_FEE_PER_STUDENT;
        int potentialCollection = totalBeds * MONTHLY_FEE_PER_STUDENT;
        int lostToVacancy = potentialCollection - expectedCollection;

        try (PrintWriter out = new PrintWriter(new FileWriter(filename))) {
            out.println("===== Occupancy and Fees Report =====");
            out.println("--- Occupancy ---");
            out.println("Total rooms: " + rooms.size());
            out.println("Total beds: " + totalBeds);
            out.println("Occupied beds: " + occupiedBeds);
            out.println("Free beds: " + freeBeds);
            out.printf("Occupancy: %.1f%%%n", occupancyPercent);
            out.println("Per-room occupancy:");
            for (Room room : rooms) {
                double roomPercent = room.getCapacity() == 0 ? 0.0
                        : (room.getOccupiedCount() * 100.0 / room.getCapacity());
                out.printf("  Room %s: %d/%d occupied (%.1f%%), %d free%n",
                        room.getRoomNo(), room.getOccupiedCount(), room.getCapacity(),
                        roomPercent, room.getFreeBeds());
            }
            out.println("--- Fees (per month) ---");
            out.println("Fee per student: Rs. " + MONTHLY_FEE_PER_STUDENT);
            out.println("Allocated students: " + allocatedStudents + " of " + students.size());
            out.println("Expected monthly collection: Rs. " + expectedCollection);
            out.println("Potential collection if full: Rs. " + potentialCollection);
            out.println("Lost to vacant beds: Rs. " + lostToVacancy);
            out.println("Per-room fees:");
            for (Room room : rooms) {
                int roomFees = room.getOccupiedCount() * MONTHLY_FEE_PER_STUDENT;
                out.println("  Room " + room.getRoomNo() + ": Rs. " + roomFees
                        + " (" + room.getOccupiedCount() + " student(s))");
            }
            if (students.isEmpty()) {
                out.println("No students added yet, so no fees are expected.");
            } else if (allocatedStudents < students.size()) {
                out.println("Note: " + (students.size() - allocatedStudents)
                        + " student(s) are still waiting for a room and pay no fee yet.");
            }
            System.out.println("Report exported to " + filename + ".");
        } catch (IOException e) {
            System.out.println("Could not export report: " + e.getMessage());
        }
    }
}
