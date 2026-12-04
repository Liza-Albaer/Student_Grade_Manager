//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import student.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = readPositiveInt(scanner, "Enter the number of students: ");
        Student[] students = new Student[count];

        setupStudents(scanner, students);
        runMenu(scanner, students);

        scanner.close();
    }
    private static void setupStudents(Scanner scanner, Student[] students) {
        for (int i = 0; i < students.length; i++) {
            System.out.println("\n--- Entering Student " + (i + 1) + " of " + students.length + " ---");
            int id = readUniqueId(scanner, students, i);

            System.out.print("Enter student name: ");
            String name = scanner.nextLine().trim();
            while (name.isEmpty()) {
                System.out.print("Name cannot be empty. Enter student name: ");
                name = scanner.nextLine().trim();
            }

            double math = readValidGrade(scanner, "Enter math grade (0 - 100): ");
            double science = readValidGrade(scanner, "Enter science grade (0 - 100): ");

            students[i] = new Student(id, name, math, science);
        }
    }

    private static void runMenu(Scanner scanner, Student[] students) {
        int choice;
        do {
            printMenu();
            choice = readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1:
                    displayAll(students);
                    break;
                case 2:
                    searchById(scanner, students);
                    break;
                case 3:
                    updateGrades(scanner, students);
                    break;
                case 4:
                    displayHighestAverage(students);
                    break;
                case 5:
                    displayPassedStudents(students);
                    break;
                case 6:
                    displayPassFailTotals(students);
                    break;
                case 7:
                    displaySortedByAverageDesc(students);
                    break;
                case 0:
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid menu option.");
                    break;
            }
        } while (choice != 0);
    }

    private static void printMenu() {
        System.out.println("\n===== Student Grade Manager Menu =====");
        System.out.println("1 · Display all");
        System.out.println("2 · Search by ID");
        System.out.println("3 · Update grades");
        System.out.println("4 · Highest average");
        System.out.println("5 · Display passed students");
        System.out.println("6 · Pass/fail totals");
        System.out.println("7 · Display sorted by average (highest to lowest)");
        System.out.println("0 · Exit");
    }

    private static void displayAll(Student[] students) {
        System.out.println("Total registered students: " + Student.getStudentCount());
        for (int i = 0; i < students.length; i++) {
            students[i].displayInfo();
        }
    }

    private static void searchById(Scanner scanner, Student[] students) {
        int targetId = readInt(scanner, "Enter student ID to search: ");
        int index = findStudentIndexById(students, targetId);
        if (index != -1) {
            students[index].displayInfo();
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void updateGrades(Scanner scanner, Student[] students) {
        int targetId = readInt(scanner, "Enter student ID to update grades: ");
        int index = findStudentIndexById(students, targetId);
        if (index == -1) {
            System.out.println("Student not found. Returning to menu.");
            return;
        }

        double newMath = readValidGrade(scanner, "Enter new math grade (0 - 100): ");
        double newScience = readValidGrade(scanner, "Enter new science grade (0 - 100): ");

        students[index].setMathGrade(newMath);
        students[index].setScienceGrade(newScience);
        System.out.println("Updated student record:");
        students[index].displayInfo();
    }

    private static void displayHighestAverage(Student[] students) {
        if (students.length == 0) {
            System.out.println("No students available.");
            return;
        }

        Student topStudent = students[0];
        for (int i = 1; i < students.length; i++) {
            if (students[i].getAverage() > topStudent.getAverage()) {
                topStudent = students[i];
            }
        }

        System.out.println("Student with the highest average:");
        topStudent.displayInfo();
    }

    private static void displayPassedStudents(Student[] students) {
        boolean anyPassed = false;
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverage() >= 60.0) {
                students[i].displayInfo();
                anyPassed = true;
            }
        }
        if (!anyPassed) {
            System.out.println("No students passed");
        }
    }

    private static void displayPassFailTotals(Student[] students) {
        int passCount = 0;
        int failCount = 0;

        for (int i = 0; i < students.length; i++) {
            if ("Pass".equals(students[i].getStatus())) {
                passCount++;
            } else {
                failCount++;
            }
        }

        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + failCount);
    }

    private static void displaySortedByAverageDesc(Student[] students) {
        Student[] copy = new Student[students.length];
        for (int i = 0; i < students.length; i++) {
            copy[i] = students[i];
        }

        for (int i = 0; i < copy.length - 1; i++) {
            for (int j = 0; j < copy.length - 1 - i; j++) {
                if (copy[j].getAverage() < copy[j + 1].getAverage()) {
                    Student temp = copy[j];
                    copy[j] = copy[j + 1];
                    copy[j + 1] = temp;
                }
            }
        }

        System.out.println("Students sorted from highest to lowest average:");
        for (int i = 0; i < copy.length; i++) {
            copy[i].displayInfo();
        }
    }

    private static int findStudentIndexById(Student[] students, int id) {
        for (int i = 0; i < students.length; i++) {
            if (students[i].getId() == id) {
                return i;
            }
        }
        return -1;
    }

    private static int readUniqueId(Scanner scanner, Student[] students, int currentCount) {
        while (true) {
            int id = readInt(scanner, "Enter unique student ID: ");
            boolean duplicate = false;
            for (int i = 0; i < currentCount; i++) {
                if (students[i].getId() == id) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                return id;
            }
            System.out.println("ID " + id + " is already in use. Please enter a different ID.");
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Please enter a positive number greater than 0.");
        }
    }

    private static double readValidGrade(Scanner scanner, String prompt) {
        while (true) {
            double grade = readDouble(scanner, prompt);
            if (grade >= 0.0 && grade <= 100.0) {
                return grade;
            }
            System.out.println("Grade must be between 0 and 100. Try again.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int val = scanner.nextInt();
                scanner.nextLine();
                return val;
            }
            System.out.println("Invalid integer input. Try again.");
            scanner.nextLine();
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double val = scanner.nextDouble();
                scanner.nextLine();
                return val;
            }
            System.out.println("Invalid number input. Try again.");
            scanner.nextLine();
        }
    }
}

