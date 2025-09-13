import java.util.ArrayList;
import java.util.Scanner;

class Student 
{
    String name;
    int marks;
    String grade;

    // Constructor
    Student(String name, int marks) 
     {
        this.name = name;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    // Method to calculate grade using if-else
    private String calculateGrade(int marks) {
        if (marks >= 90) {
            return "A+";
        } else if (marks >= 80) {
            return "A";
        } else if (marks >= 70) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else if (marks >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    // Display student details
    public void display() 
    {
        System.out.printf("%-15s %-10d %-5s\n", name, marks, grade);
    }
}

public class StudentGradeCalculator 
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); 

        // Accept student data
        for (int i = 0; i < n; i++) 
          {
            System.out.print("Enter name of student " + (i+1) + ": ");
            String name = sc.nextLine();
            System.out.print("Enter marks of " + name + ": ");
            int marks = sc.nextInt();
            sc.nextLine(); 

            students.add(new Student(name, marks));
        }

        
        System.out.println("\nStudent Report");
        System.out.println("Name            Marks         Grade");
        System.out.println("---------------------------------");
        for (Student s : students) 
        {
            s.display();
        }
    }
}
