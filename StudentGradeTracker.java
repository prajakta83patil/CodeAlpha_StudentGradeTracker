import java.util.ArrayList;
import java.util.Scanner;

class Student {

    String name;
    int rollNo;
    double marks;

    ArrayList<Student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    Student(String name, int rollNo, double marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    // Add Student
    void addStudent() {

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        for (Student s : students) {
        
            if (s.rollNo == rollNo) {
                System.out.println("Roll Number already exists!");
                return;
            }
        }

        System.out.print("Enter Marks: ");
        double marks = sc.nextDouble();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid Marks!");
            return;
        }

        students.add(new Student(name, rollNo, marks));

        System.out.println("Student Added Successfully!");
    }

    // Display Students
    void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Available.");
            return;
        }
        System.out.println("\n-------------- All Students -------------");
        for (Student s : students) {
            System.out.print("Roll No: " + s.rollNo);
            System.out.print("\tName: " + s.name);
            System.out.print("\tMarks: " + s.marks);
            if (s.marks >= 75) {
                System.out.println("\tGrade: A");
            }
            else if (s.marks >= 60) {
                System.out.println("\tGrade: B");
            }
            else if (s.marks >= 40) {
                System.out.println("\tGrade: C");
            }
            else {
                System.out.println("\tGrade: Fail");
            }
        }
    }

    // Calculate Average
    void calculateAverage() {

        if (students.isEmpty()) {
            System.out.println("No Records Available.");
            return;
        }

        double total = 0;

        for (Student s : students) {
            total = total + s.marks;
        }

        double average = total / students.size();

        System.out.println("\nAverage Marks: " + average);
    }

    // Highest Score
    void highestScore() {

        if (students.isEmpty()) {
            System.out.println("No Records Available.");
            return;
        }

        Student highest = students.get(0);

        for (Student s : students) {

            if (s.marks > highest.marks) {
                highest = s;
            }
        }

        System.out.println("\nHighest Scorer: " + highest.name);
        System.out.println("Highest Marks: " + highest.marks);
    }

    // Lowest Score
    void lowestScore() {

        if (students.isEmpty()) {
            System.out.println("No Records Available.");
            return;
        }

        Student lowest = students.get(0);

        for (Student s : students) {

            if (s.marks < lowest.marks) {
                lowest = s;
            }
        }

        System.out.println("\nLowest Scorer: " + lowest.name);
        System.out.println("Lowest Marks: " + lowest.marks);
    }
}


// Main Class
public class StudentGradeTracker {

    public static void main(String[] args) {
        Student stud = new Student("", 0, 0);
        int choice;

        do {

            System.out.println("\n********** STUDENT GRADE TRACKER ***********");

            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Calculate Average Marks");
            System.out.println("4. Highest Score");
            System.out.println("5. Lowest Score");
            System.out.println("6. Exit");

            System.out.print("Enter Your Choice: ");
            choice = stud.sc.nextInt();

            switch (choice) {

                case 1:
                    stud.addStudent();
                    break;

                case 2:
                    stud.displayStudents();
                    break;

                case 3:
                    stud.calculateAverage();
                    break;

                case 4:
                    stud.highestScore();
                    break;

                case 5:
                    stud.lowestScore();
                    break;

                case 6:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);
    }
}