//Assignment 4
import java.util.Scanner;

public class A4_RectangleArea {

    public static void main(String[] args) {
        double length, breadth, area;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the length of the rectangle: ");
        length = scanner.nextDouble();
        System.out.print("Enter the breadth of the rectangle: ");
        breadth = scanner.nextDouble();
        area = length * breadth;
        System.out.println("The area of the rectangle is: " + area);
        scanner.close();
    }
}
