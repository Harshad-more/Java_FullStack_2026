
import java.util.Scanner;

public class control {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Voting Eligibility
        System.out.println("enter ur age ");
        int age = sc.nextInt();

        if (age < 18) {
            System.out.println("u are not eligible ");
        }
        else {
            System.out.println("u are eligible ");
        }

        // Greater Number
        System.out.println("enter two numbers ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a > b) {
            System.out.println("a is greater ");
        }
        else {
            System.out.println("a is lesser ");
        }

        // Grade Checking
        System.out.println("enter ur marks ");
        int marks = sc.nextInt();

        if (marks >= 90) {
            System.out.println("Grade A");
        }
        else if (marks >= 80) {
            System.out.println("Grade B");
        }
        else if (marks >= 70) {
            System.out.println("Grade C");
        }
        else if (marks >= 60) {
            System.out.println("Grade D");
        }
        else if (marks >= 35) {
            System.out.println("Grade E");
        }
        else {
            System.out.println("Fail");
        }


    }
}
