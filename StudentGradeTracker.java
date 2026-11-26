import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    ArrayList<Integer> marks;

    Student(String name, ArrayList<Integer> marks) {
        this.name = name;
        this.marks = marks;
    }

    double average() {
        int sum = 0;
        for (int mark : marks)
            sum += mark;

        return (double) sum / marks.size();
    }

    int highest() {
        int max = marks.get(0);

        for (int mark : marks)
            if (mark > max)
                max = mark;

        return max;
    }

    int lowest() {
        int min = marks.get(0);

        for (int mark : marks)
            if (mark < min)
                min = mark;

        return min;
    }

    String grade() {
        double avg = average();

        if (avg >= 90)
            return "A+";
        else if (avg >= 80)
            return "A";
        else if (avg >= 70)
            return "B";
        else if (avg >= 60)
            return "C";
        else if (avg >= 50)
            return "D";
        else
            return "F";
    }

    void display() {
        System.out.println("\n----------------------------");
        System.out.println("Student Name : " + name);
        System.out.println("Marks        : " + marks);
        System.out.printf("Average      : %.2f%n", average());
        System.out.println("Highest      : " + highest());
        System.out.println("Lowest       : " + lowest());
        System.out.println("Grade        : " + grade());
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n==============================");
            System.out.println("     STUDENT GRADE TRACKER");
            System.out.println("==============================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter student name: ");
                String name = sc.nextLine();

                System.out.print("Enter number of subjects: ");
                int n = sc.nextInt();

                ArrayList<Integer> marks = new ArrayList<>();

                for (int i = 1; i <= n; i++) {
                    System.out.print("Enter marks for subject " + i + ": ");
                    marks.add(sc.nextInt());
                }

                students.add(new Student(name, marks));

                System.out.println("\nStudent added successfully!");

            } else if (choice == 2) {

                if (students.isEmpty()) {
                    System.out.println("\nNo students available.");
                } else {
                    System.out.println("\n===== STUDENT REPORT =====");

                    for (Student s : students)
                        s.display();
                }

            } else if (choice == 3) {

                System.out.println("\nThank you for using Student Grade Tracker!");
                break;

            } else {

                System.out.println("\nInvalid choice!");
            }
        }

        sc.close();
    }
}