import java.util.Scanner;

public class GradeManagementSystem {

    private static Student[] students = new Student[100];
    private static int studentCount = 0;
    private static Scanner scanner = new Scanner(System.in);

    private static final String[] SUBJECTS = {
        "Mathematics", "Science", "English", "History", "Computer"
    };

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = getValidInt(1, 4);

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> showAverages();
                case 4 -> {
                    running = false;
                    System.out.println("Thank you!");
                }
            }
        }
        scanner.close();
    }

    private static void addStudent() {
        if (studentCount >= students.length) {
            System.out.println("Student limit reached!");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        Student student = new Student(name);

        for (int i = 0; i < Student.SUBJECT_COUNT; i++) {
            System.out.print(SUBJECTS[i] + ": ");
            student.setMark(i, getValidMark());
        }

        students[studentCount++] = student;
        System.out.println("✅ Student added successfully!");
    }

    private static void viewStudents() {
        if (studentCount == 0) {
            System.out.println("No students available!");
            return;
        }

        System.out.printf("%-15s %-10s %-10s %-10s %-10s %-10s %-10s\n",
                "Name", "Math", "Science", "English", "History", "Computer", "Average");

        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            System.out.printf("%-15s", s.getName());
            for (int j = 0; j < Student.SUBJECT_COUNT; j++) {
                System.out.printf(" %-10.2f", s.getMark(j));
            }
            System.out.printf(" %-10.2f\n", s.calculateAverage());
        }
    }

    private static void showAverages() {
        for (int i = 0; i < studentCount; i++) {
            Student s = students[i];
            double avg = s.calculateAverage();
            System.out.println(
                s.getName() + " → Average: " + avg +
                ", Grade: " + GradeUtils.getGrade(avg)
            );
        }
    }

    private static int getValidInt(int min, int max) {
        while (true) {
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                if (value >= min && value <= max) return value;
            } catch (Exception e) {
                scanner.nextLine();
            }
            System.out.print("Enter valid choice: ");
        }
    }

    private static double getValidMark() {
        while (true) {
            try {
                double mark = scanner.nextDouble();
                scanner.nextLine();
                if (mark >= 0 && mark <= 100) return mark;
            } catch (Exception e) {
                scanner.nextLine();
            }
            System.out.print("Enter marks (0–100): ");
        }
    }
}
