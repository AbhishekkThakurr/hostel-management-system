import java.util.Scanner;

/**
 * Input validation helpers for the Hostel Management System. Day 5.
 *
 * Every prompt loops until the input is valid, instead of failing on
 * the first mistake. Typing "cancel" at any prompt aborts that action
 * and returns null, so the caller can simply return to the menu.
 *
 * Rules:
 *   Room number : 1-20 chars, starts with a letter or digit, then
 *                 letters, digits, hyphen or underscore (e.g. A-101)
 *   Roll number : 1-20 chars, same character rule (e.g. 2511981011)
 *   Name        : 2-50 chars, letters, spaces, dot, apostrophe, hyphen
 *   Course      : 2-50 chars, no commas or semicolons (CSV safety)
 *   Capacity    : whole number between 1 and 20 beds
 *
 * Commas and semicolons are rejected everywhere because the CSV files
 * use them as separators.
 */
public class InputValidator {

    public static final int MAX_CAPACITY = 20;

    // --- Pure checks (also useful on their own) ---

    public static boolean isValidRoomNo(String value) {
        return value != null
                && value.length() >= 1 && value.length() <= 20
                && value.matches("[A-Za-z0-9][A-Za-z0-9_-]*");
    }

    public static boolean isValidRollNo(String value) {
        return value != null
                && value.length() >= 1 && value.length() <= 20
                && value.matches("[A-Za-z0-9][A-Za-z0-9_-]*");
    }

    public static boolean isValidName(String value) {
        return value != null
                && value.length() >= 2 && value.length() <= 50
                && value.matches("[A-Za-z][A-Za-z .'-]*");
    }

    public static boolean isValidCourse(String value) {
        return value != null
                && value.length() >= 2 && value.length() <= 50
                && !value.contains(",") && !value.contains(";");
    }

    /** Returns the parsed capacity, or null if it is not 1..20. */
    public static Integer parseCapacity(String value) {
        if (value == null) {
            return null;
        }
        try {
            int capacity = Integer.parseInt(value.trim());
            if (capacity < 1 || capacity > MAX_CAPACITY) {
                return null;
            }
            return capacity;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static boolean isCancel(String value) {
        return value != null && value.equalsIgnoreCase("cancel");
    }

    // --- Prompting helpers: loop until valid or "cancel" ---

    public static String promptRoomNo(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            String value = scanner.nextLine().trim();
            if (isCancel(value)) {
                System.out.println("Cancelled.");
                return null;
            }
            if (value.isEmpty()) {
                System.out.println("Room number cannot be blank. (Type 'cancel' to go back.)");
            } else if (!isValidRoomNo(value)) {
                System.out.println("Invalid room number. Use 1-20 letters, digits, '-' or '_' (e.g. A-101).");
            } else {
                return value;
            }
        }
    }

    public static String promptRollNo(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            String value = scanner.nextLine().trim();
            if (isCancel(value)) {
                System.out.println("Cancelled.");
                return null;
            }
            if (value.isEmpty()) {
                System.out.println("Roll number cannot be blank. (Type 'cancel' to go back.)");
            } else if (!isValidRollNo(value)) {
                System.out.println("Invalid roll number. Use 1-20 letters, digits, '-' or '_'.");
            } else {
                return value;
            }
        }
    }

    public static String promptName(Scanner scanner) {
        while (true) {
            System.out.print("Enter student name: ");
            String value = scanner.nextLine().trim();
            if (isCancel(value)) {
                System.out.println("Cancelled.");
                return null;
            }
            if (value.isEmpty()) {
                System.out.println("Name cannot be blank. (Type 'cancel' to go back.)");
            } else if (!isValidName(value)) {
                System.out.println("Invalid name. Use 2-50 letters, spaces, '.', ''' or '-'.");
            } else {
                return value;
            }
        }
    }

    /** Course is optional: blank means "Not specified". */
    public static String promptCourse(Scanner scanner) {
        while (true) {
            System.out.print("Enter course (e.g. BTech CSE, blank = Not specified): ");
            String value = scanner.nextLine().trim();
            if (isCancel(value)) {
                System.out.println("Cancelled.");
                return null;
            }
            if (value.isEmpty()) {
                return "Not specified";
            }
            if (!isValidCourse(value)) {
                System.out.println("Invalid course. Use 2-50 characters, without commas or semicolons.");
            } else {
                return value;
            }
        }
    }

    /** Returns the capacity, or null if the user cancelled. */
    public static Integer promptCapacity(Scanner scanner) {
        while (true) {
            System.out.print("Enter room capacity (number of beds, 1-" + MAX_CAPACITY + "): ");
            String value = scanner.nextLine().trim();
            if (isCancel(value)) {
                System.out.println("Cancelled.");
                return null;
            }
            Integer capacity = parseCapacity(value);
            if (capacity == null) {
                System.out.println("Capacity must be a whole number between 1 and " + MAX_CAPACITY + ".");
            } else {
                return capacity;
            }
        }
    }

    /** Edit prompt: blank keeps the current name, "cancel" aborts. */
    public static String promptOptionalName(Scanner scanner, String currentName) {
        while (true) {
            System.out.print("Enter new name (blank = keep \"" + currentName + "\"): ");
            String value = scanner.nextLine().trim();
            if (isCancel(value)) {
                System.out.println("Cancelled.");
                return null;
            }
            if (value.isEmpty()) {
                return currentName;
            }
            if (!isValidName(value)) {
                System.out.println("Invalid name. Use 2-50 letters, spaces, '.', ''' or '-'.");
            } else {
                return value;
            }
        }
    }

    /** Edit prompt: blank keeps the current course, "cancel" aborts. */
    public static String promptOptionalCourse(Scanner scanner, String currentCourse) {
        while (true) {
            System.out.print("Enter new course (blank = keep \"" + currentCourse + "\"): ");
            String value = scanner.nextLine().trim();
            if (isCancel(value)) {
                System.out.println("Cancelled.");
                return null;
            }
            if (value.isEmpty()) {
                return currentCourse;
            }
            if (!isValidCourse(value)) {
                System.out.println("Invalid course. Use 2-50 characters, without commas or semicolons.");
            } else {
                return value;
            }
        }
    }

    /** Yes/no confirmation. Returns TRUE/FALSE, or null on "cancel". */
    public static Boolean promptConfirm(Scanner scanner, String label) {
        while (true) {
            System.out.print(label + " (yes/no): ");
            String value = scanner.nextLine().trim();
            if (isCancel(value)) {
                System.out.println("Cancelled.");
                return null;
            }
            if (value.equalsIgnoreCase("yes") || value.equalsIgnoreCase("y")) {
                return Boolean.TRUE;
            }
            if (value.equalsIgnoreCase("no") || value.equalsIgnoreCase("n")) {
                return Boolean.FALSE;
            }
            System.out.println("Please type yes or no (or 'cancel' to go back).");
        }
    }

    /** Free-text search prompt: blank is rejected, "cancel" aborts. */
    public static String promptSearchText(Scanner scanner, String label) {
        while (true) {
            System.out.print(label);
            String value = scanner.nextLine().trim();
            if (isCancel(value)) {
                System.out.println("Cancelled.");
                return null;
            }
            if (value.isEmpty()) {
                System.out.println("Search text cannot be blank. (Type 'cancel' to go back.)");
            } else if (value.contains(",") || value.contains(";")) {
                System.out.println("Search text cannot contain commas or semicolons.");
            } else {
                return value;
            }
        }
    }
}
