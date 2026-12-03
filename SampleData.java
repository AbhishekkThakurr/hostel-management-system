import java.util.ArrayList;
import java.util.List;

/**
 * Sample data for the Hostel Management System. Day 7.
 *
 * Gives a new user something to explore straight away: 4 rooms
 * (one full, one partly filled, one with a single occupant and
 * one empty) and 6 students (5 allocated, 1 still waiting).
 * The same data is also shipped as rooms.csv / students.csv in
 * the repository, so the app loads it automatically on first run.
 * Menu option 18 loads it again if the lists were emptied.
 */
public class SampleData {

    public static List<Room> sampleRooms() {
        List<Room> rooms = new ArrayList<>();

        Room a101 = new Room("A-101", 3);
        a101.addOccupant("2511981001");
        a101.addOccupant("2511981002");
        rooms.add(a101);

        Room a102 = new Room("A-102", 2);
        a102.addOccupant("2511981003");
        a102.addOccupant("2511981004");
        rooms.add(a102);

        Room b201 = new Room("B-201", 4);
        b201.addOccupant("2511981005");
        rooms.add(b201);

        rooms.add(new Room("B-202", 3));
        return rooms;
    }

    public static List<Student> sampleStudents() {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Aarav Sharma", "2511981001", "BTech CSE", "A-101"));
        students.add(new Student("Ishita Verma", "2511981002", "BTech CSE", "A-101"));
        students.add(new Student("Rahul Kumar", "2511981003", "BTech ECE", "A-102"));
        students.add(new Student("Priya Singh", "2511981004", "BTech CSE", "A-102"));
        students.add(new Student("Kabir Mehta", "2511981005", "BTech ME", "B-201"));
        students.add(new Student("Ananya Gupta", "2511981006", "BTech CSE", ""));
        return students;
    }
}
