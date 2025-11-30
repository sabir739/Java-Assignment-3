/* 
    Java Lab Assignment 3
    Student Management System with Exception Handling + Multithreading + Wrapper Classes

    Student Name: Sabir
    Roll No: 2501011308
    Course: B.Tech CSE
    Semester: 3rd
*/

import java.util.Scanner;

// ------------------- Custom Exception --------------------
class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String msg) {
        super(msg);
    }
}

// ------------------- Student Class -----------------------
class Student {
    Integer roll;        // Wrapper class
    String name;
    String email;
    String course;
    Double marks;        // Wrapper class

    public Student(Integer roll, String name, String email, String course, Double marks) {
        this.roll = roll;
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
    }

    public char getGrade() {
        if (marks >= 90) return 'A';
        else if (marks >= 75) return 'B';
        else if (marks >= 60) return 'C';
        else return 'D';
    }
}

// ------------------- Loader (Multithreading) --------------------
class Loader implements Runnable {
    public void run() {
        try {
            System.out.print("\nLoading");
            for (int i = 0; i < 5; i++) {
                Thread.sleep(400);
                System.out.print(".");
            }
            System.out.println("\n");
        } catch (Exception e) {
            System.out.println("Loading thread interrupted.");
        }
    }
}

// ------------------- Student Manager -------------------------
interface RecordActions {
    void addStudent() throws StudentNotFoundException;
}

class StudentManager implements RecordActions {

    Scanner sc = new Scanner(System.in);

    @Override
    public void addStudent() throws StudentNotFoundException {
        try {
            System.out.print("Enter Roll No (Integer): ");
            Integer roll = Integer.valueOf(sc.nextInt());

            sc.nextLine(); // clear buffer

            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            if (name.isEmpty()) throw new Exception("Name cannot be empty!");

            System.out.print("Enter Email: ");
            String email = sc.nextLine();
            if (email.isEmpty()) throw new Exception("Email cannot be empty!");

            System.out.print("Enter Course: ");
            String course = sc.nextLine();
            if (course.isEmpty()) throw new Exception("Course cannot be empty!");

            System.out.print("Enter Marks (0-100): ");
            Double marks = Double.valueOf(sc.nextDouble());

            if (marks < 0 || marks > 100)
                throw new Exception("Marks must be between 0 and 100!");

            // MULTITHREADING → simulate loading
            Thread t = new Thread(new Loader());
            t.start();
            t.join();

            Student st = new Student(roll, name, email, course, marks);

            // Print details
            System.out.println("Roll No: " + st.roll);
            System.out.println("Name: " + st.name);
            System.out.println("Email: " + st.email);
            System.out.println("Course: " + st.course);
            System.out.println("Marks: " + st.marks);
            System.out.println("Grade: " + st.getGrade());

        } catch (StudentNotFoundException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        } finally {
            System.out.println("Program execution completed.");
        }
    }
}

// ------------------- Main Class -------------------------
public class Main {
    public static void main(String[] args) {
        StudentManager sm = new StudentManager();
        try {
            sm.addStudent();
        } catch (Exception e) {
            System.out.println("Unexpected error occurred.");
        }
    }
}
