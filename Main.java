import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private String id;
    private int age;
    private double grade;

    public Student(String name, String id, int age, double grade) {
        this.name = name;
        this.id = id;
        this.age = age;
        this.grade = grade;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getId() { return id; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public double getGrade() { return grade; }
    public void setGrade(double grade) { this.grade = grade; }

    @Override
    public String toString() {
        return "ID: " + id + " | Name: " + name + " | Age: " + age + " | Grade: " + grade;
    }
}

class StudentManagement {
    private static ArrayList<Student> studentList = new ArrayList<>();
    private static int totalStudents = 0;

    public static void addStudent(Student student) {
        studentList.add(student);
        totalStudents++;
        System.out.println("Success: Student added successfully.");
    }

    public static Student getStudent(String id) {
        for (Student s : studentList) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public static boolean updateStudent(String id, String newName, int newAge, double newGrade) {
        Student student = getStudent(id);
        if (student != null) {
            student.setName(newName);
            student.setAge(newAge);
            student.setGrade(newGrade);
            return true;
        }
        return false;
    }

    public static int getTotalStudents() {
        return totalStudents;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("=================================================");
        System.out.println("  Welcome to the Student Record Management System");
        System.out.println("=================================================");

        while (running) {
            System.out.println("\n--- Administrator Menu ---");
            System.out.println("1. Add a New Student");
            System.out.println("2. Update Student Information");
            System.out.println("3. View Student Details");
            System.out.println("4. Exit Application");
            System.out.print("Please enter your choice (1-4): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("Add student option pending completion.");
                    break;
                case "2":
                    System.out.println("Update student option pending completion.");
                    break;
                case "3":
                    System.out.print("Enter Student ID to view details: ");
                    String viewId = scanner.nextLine().trim();
                    Student targetStudent = StudentManagement.getStudent(viewId);
                    if (targetStudent != null) {
                        System.out.println("\n--- Student Record Found ---");
                        System.out.println(targetStudent);
                        System.out.println("Total Tracked Students in System: " + StudentManagement.getTotalStudents());
                    } else {
                        System.out.println("Error: Student ID not found.");
                    }
                    break;
                case "4":
                    running = false;
                    System.out.println("Exiting the application. Goodbye!");
                    break;
                default:
                    System.out.println("Error: Wrong option. Pick a number between 1 and 4.");
            }
        }
        scanner.close();
    }
}
