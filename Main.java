// Student Class for individual student profiles
class Student {
    // Private instance variables for safety
    private String name;
    private String id;
    private int age;
    private double grade;

    // Constructor to set up student variables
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

public class Main {
    public static void main(String[] args) {
        System.out.println("Student Record System Initialized.");
    }
}
