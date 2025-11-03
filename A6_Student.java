//Assignment 6
import java.util.Scanner;

class Student {

    String name;
    int rollNo;
    int marks;

    void inputData() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter name: ");
        name = scanner.nextLine();

        System.out.print("Enter roll number: ");
        rollNo = scanner.nextInt();

        System.out.print("Enter marks: ");
        marks = scanner.nextInt();
    }

    void displayResult() {
        System.out.println("\nStudent Details:");
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Marks: " + marks);
    }
}

public class A6_Student {

    public static void main(String[] args) {
        Student student = new Student();
        student.inputData();
        student.displayResult();
    }
}
