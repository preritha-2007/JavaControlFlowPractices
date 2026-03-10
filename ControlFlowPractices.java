// Java Control Flow Lab Practices
// Demonstrates boolean, conditions, loops, break/continue and switch

import java.util.Scanner;

public class ControlFlowPractices {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // ------------------------------------------------
        // Program 1 : Check if number is Positive, Negative or Zero
        // ------------------------------------------------

        System.out.println("Program 1 - Number Type Checker");

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number > 0) {
            System.out.println("The number is Positive");
        }
        else if (number < 0) {
            System.out.println("The number is Negative");
        }
        else {
            System.out.println("The number is Zero");
        }


        // ------------------------------------------------
        // Program 2 : Pass or Fail using Boolean
        // ------------------------------------------------

        System.out.println("\nProgram 2 - Pass or Fail");

        System.out.print("Enter marks: ");
        int marks = input.nextInt();

        boolean isPassed = marks >= 40;

        if (isPassed) {
            System.out.println("Student Passed");
        } 
        else {
            System.out.println("Student Failed");
        }


        // ------------------------------------------------
        // Program 3 : Logical Operator Example
        // ------------------------------------------------

        System.out.println("\nProgram 3 - Entry Check");

        System.out.print("Enter age: ");
        int age = input.nextInt();

        System.out.print("Do you have ID card (true/false): ");
        boolean hasId = input.nextBoolean();

        boolean allowedEntry = age >= 18 && hasId;

        if (allowedEntry) {
            System.out.println("Entry Allowed");
        } 
        else {
            System.out.println("Entry Not Allowed");
        }


        // ------------------------------------------------
        // Program 4 : For Loop Example
        // ------------------------------------------------

        System.out.println("\nProgram 4 - For Loop Example");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
        }


        // ------------------------------------------------
        // Program 5 : While Loop with Break and Continue
        // ------------------------------------------------

        System.out.println("\nProgram 5 - While Loop");

        int counter = 1;

        while (counter <= 10) {

            if (counter == 5) {
                counter++;
                continue;
            }

            if (counter == 9) {
                break;
            }

            System.out.println("Counter: " + counter);
            counter++;
        }


        // ------------------------------------------------
        // Program 6 : Switch Statement Example
        // ------------------------------------------------

        System.out.println("\nProgram 6 - Day of Week");

        System.out.print("Enter day number (1-7): ");
        int day = input.nextInt();

        switch (day) {

            case 1:
                System.out.println("Monday");
                break;

            case 2:
                System.out.println("Tuesday");
                break;

            case 3:
                System.out.println("Wednesday");
                break;

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid Day");
        }

        input.close();
    }
}