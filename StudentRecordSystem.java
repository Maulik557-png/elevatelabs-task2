import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
    private String id;
    private String name;
    private double marks;

    public Student(String id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void displayStudent() {
        System.out.printf("ID: %s | Name: %s | Marks: %.2f%n", id, name, marks);
    }
}

public class StudentRecordSystem {
    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    // Utility delay
    private static void delay() {
        try {
            Thread.sleep(800); // short delay (optional, can tweak)
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    // Validate name (not empty, only letters & spaces)
    private static boolean isValidName(String name) {
        return name != null && name.trim().length() > 0 && name.matches("[a-zA-Z ]+");
    }

    // Validate marks (0–100)
    private static boolean isValidMarks(double marks) {
        return marks >= 0 && marks <= 100;
    }

    // Check if student ID already exists
    private static boolean exists(String id) {
        return students.stream().anyMatch(s -> s.getId().equals(id));
    }

    // Add student
    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("Student ID cannot be empty!");
            delay();
            return;
        }
        if (exists(id)) {
            System.out.println("A student with this ID already exists!");
            delay();
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        if (!isValidName(name)) {
            System.out.println("Invalid name! Only alphabets and spaces allowed.");
            delay();
            return;
        }

        double marks;
        try {
            System.out.print("Enter Marks (0-100): ");
            marks = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Marks must be a number!");
            delay();
            return;
        }

        if (!isValidMarks(marks)) {
            System.out.println("Marks must be between 0 and 100.");
            delay();
            return;
        }

        students.add(new Student(id, name, marks));
        System.out.println("Student added successfully!");
        delay();
    }

    // View all students
    private static void viewStudents() {
        System.out.println("\n--- Student Records ---");
        if (students.isEmpty()) {
            System.out.println("Oops, No records found!");
        } else {
            for (Student s : students) {
                s.displayStudent();
            }
        }
        delay();
    }

    // Update student
    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");

        if (students.isEmpty()) {
            System.out.println("Oops, No students to update!");
            delay();
            return;
        }

        Student targetStudent = null;

        if (students.size() == 1) {
            targetStudent = students.get(0);
            System.out.print("Only one student found: ");
            targetStudent.displayStudent();

            System.out.print("Do you want to update this student? (yes/no): ");
            String confirm = scanner.nextLine().trim().toLowerCase();
            if (!(confirm.equals("yes") || confirm.equals("y"))) {
                System.out.println("Update cancelled.");
                delay();
                return;
            }
        } else {
            System.out.print("Enter Student ID to update: ");
            String id = scanner.nextLine().trim();

            for (Student s : students) {
                if (s.getId().equals(id)) {
                    targetStudent = s;
                    System.out.println("Current record: ");
                    targetStudent.displayStudent();

                    System.out.print("Do you want to update this student? (yes/no): ");
                    String confirm = scanner.nextLine().trim().toLowerCase();
                    if (!(confirm.equals("yes") || confirm.equals("y"))) {
                        System.out.println("Update cancelled.");
                        delay();
                        return;
                    }
                    break;
                }
            }

            if (targetStudent == null) {
                System.out.println("Student with given ID not found.");
                delay();
                return;
            }
        }

        // Proceed with update
        System.out.print("Enter new Name: ");
        String newName = scanner.nextLine().trim();
        if (!isValidName(newName)) {
            System.out.println("Invalid name!");
            delay();
            return;
        }

        double newMarks;
        try {
            System.out.print("Enter new Marks (0-100): ");
            newMarks = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Marks must be a number!");
            delay();
            return;
        }

        if (!isValidMarks(newMarks)) {
            System.out.println("Marks must be between 0 and 100.");
            delay();
            return;
        }

        targetStudent.setName(newName);
        targetStudent.setMarks(newMarks);
        System.out.println("Student with ID " + targetStudent.getId() + " updated successfully!");
        delay();
    }

    // Delete student
    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");

        if (students.isEmpty()) {
            System.out.println("Oops, No students to delete!");
            delay();
            return;
        }

        if (students.size() == 1) {
            Student s = students.get(0);
            System.out.print("Only one student found: ");
            s.displayStudent();

            System.out.print("Are you sure you want to delete this student? (yes/no): ");
            String confirm = scanner.nextLine().trim().toLowerCase();

            if (confirm.equals("yes") || confirm.equals("y")) {
                students.remove(s);
                System.out.println("Student with ID " + s.getId() + " has been deleted.");
            } else {
                System.out.println("Deletion cancelled.");
            }
            delay();
            return;
        }

        // Case when multiple students exist
        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine().trim();

        for (Student s : students) {
            if (s.getId().equals(id)) {
                System.out.println("Found student: ");
                s.displayStudent();

                System.out.print("Are you sure you want to delete this student? (yes/no): ");
                String confirm = scanner.nextLine().trim().toLowerCase();

                if (confirm.equals("yes") || confirm.equals("y")) {
                    students.remove(s);
                    System.out.println("Student with ID " + id + " has been deleted.");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                delay();
                return;
            }
        }

        System.out.println("Student with given ID not found.");
        delay();
    }

    // Batch delete students by ID range
    private static void batchDeleteStudents() {
        System.out.println("\n--- Batch Delete Students ---");

        if (students.isEmpty()) {
            System.out.println("Oops, No students to delete!");
            delay();
            return;
        }

        System.out.print("Enter ID range to delete (e.g., ST001-ST020): ");
        String range = scanner.nextLine().trim();

        if (!range.matches("\\d+-\\d+")) {
            System.out.println("Invalid range format. Use startID-endID.");
            delay();
            return;
        }

        String[] parts = range.split("-");
        int startId = Integer.parseInt(parts[0]);
        int endId = Integer.parseInt(parts[1]);

        if (startId > endId) {
            System.out.println("Invalid range: start must be less than or equal to end.");
            delay();
            return;
        }

        List<Student> toDelete = new ArrayList<>();
        for (Student s : students) {
            int sid = Integer.parseInt(s.getId());
            if (sid >= startId && sid <= endId) {
                toDelete.add(s);
            }
        }

        if (toDelete.isEmpty()) {
            System.out.println("No students found in the given range.");
            delay();
            return;
        }

        System.out.println("The following students will be deleted:");
        for (Student s : toDelete) {
            s.displayStudent();
        }

        System.out.print("Are you sure you want to delete all these students? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("yes") || confirm.equals("y")) {
            students.removeAll(toDelete);
            System.out.println("Deleted " + toDelete.size() + " student(s) in range " + startId + "-" + endId + ".");
        } else {
            System.out.println("Batch deletion cancelled.");
        }
        delay();
    }

    // View students by ID range
    private static void viewStudentsInRange() {
        System.out.println("\n--- View Students by ID Range ---");

        if (students.isEmpty()) {
            System.out.println("No students to display!");
            delay();
            return;
        }

        System.out.print("Enter ID range to view (e.g., ST001-ST020): ");
        String range = scanner.nextLine().trim();

        if (!range.matches("\\d+-\\d+")) {
            System.out.println("Invalid range format. Use startID-endID.");
            delay();
            return;
        }

        String[] parts = range.split("-");
        int startId = Integer.parseInt(parts[0]);
        int endId = Integer.parseInt(parts[1]);

        if (startId > endId) {
            System.out.println("Invalid range: start must be less than or equal to end.");
            delay();
            return;
        }

        boolean found = false;
        for (Student s : students) {
            int sid = Integer.parseInt(s.getId());
            if (sid >= startId && sid <= endId) {
                s.displayStudent();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found in this range.");
        }
        delay();
    }

    // Menu
    private static void displayMenu() {
        System.out.println("\n<<< Student Record Management System >>>");
        System.out.println("1. Add Student to the Records");
        System.out.println("2. Display All the Students");
        System.out.println("3. Update Student Records");
        System.out.println("4. Delete Student's Record By ID");
        System.out.println("5. Delete Batch Students By ID Range");
        System.out.println("6. Display Students in ID Range");
        System.out.println("7. Exit");

        System.out.print("Enter your choice: ");
    }

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            displayMenu();
            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Not a valid choice!");
                delay();
                continue;
            }

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> batchDeleteStudents();
                case 6 -> viewStudentsInRange();
                case 7 -> {
                    System.out.println("Exiting... Have a nice day!");
                    running = false;
                }
                default -> {
                    System.out.println("Invalid option! Please select 1-7.");
                    delay();
                }
            }
        }
        scanner.close();
    }
}
