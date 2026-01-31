import java.util.*;

class Student {
    String name;
    ArrayList<Integer> marks = new ArrayList<>();

    Student(String name) {
        this.name = name;
    }

    double getAverage() {
        int sum = 0;
        for (int m : marks)
            sum += m;
        return (double) sum / marks.size();
    }

    int getHighest() {
        return Collections.max(marks);
    }

    int getLowest() {
        return Collections.min(marks);
    }
}

public class StudentGradeTracker {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Report");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    showReport();
                    break;
                case 3:
                    System.out.println("Thank you!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addStudent() {
        sc.nextLine();
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        Student s = new Student(name);

        System.out.print("How many subjects? ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter mark " + (i + 1) + ": ");
            s.marks.add(sc.nextInt());
        }

        students.add(s);
        System.out.println("Student added successfully!");
    }

    static void showReport() {

        if (students.isEmpty()) {
            System.out.println("No student data available.");
            return;
        }

        System.out.println("\n========= SUMMARY REPORT =========");

        for (Student s : students) {
            System.out.println("\nStudent Name: " + s.name);
            System.out.println("Marks: " + s.marks);
            System.out.printf("Average: %.2f\n", s.getAverage());
            System.out.println("Highest: " + s.getHighest());
            System.out.println("Lowest: " + s.getLowest());
        }
    }
}
