//Assignment 7
import java.util.Scanner;

public class A7_PalindromeNumberCheck {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int originalNumber = scanner.nextInt();

        int temp = originalNumber;
        int reversedNumber = 0;

        while (temp > 0) {
            int digit = temp % 10;  
            reversedNumber = (reversedNumber * 10) + digit;
            temp = temp / 10;       
        }

        if (originalNumber == reversedNumber) {
            System.out.println(originalNumber + " is a Palindrome Number");
        } else {
            System.out.println(originalNumber + " is Not a Palindrome Number");
        }
    }
}
