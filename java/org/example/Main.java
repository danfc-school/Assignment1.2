package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("TASK 1");

        System.out.print("Please enter your first name:");
        String name = sc.nextLine();
        String titlecaseName = name.substring(0, 1 );
        String firstChar = titlecaseName. toUpperCase();
        String otherChars = name.substring(1, name.length());
        otherChars = otherChars.toLowerCase();


        System.out.print("Please enter your last name:");
        String lastName = sc.nextLine();
        String titlecaseLastName = lastName.substring(0, 1 );
        String firstChar2 = titlecaseLastName. toUpperCase();
        String otherChars2 = lastName.substring(1, lastName.length());
        otherChars2 = otherChars2.toLowerCase();


        System.out.print("Please enter your gender:");
        String gender = sc.nextLine();
        String uppercaseGender = gender. toUpperCase();


        System.out.print("Please enter your age:");
        String age =sc.nextLine();


        System.out.print("Please enter your program:");
        String program = sc.nextLine();


        System.out.print("Please enter a decimal number with 5 digits after .:");
        double number = sc.nextDouble();


        System.out.printf("\nName: %s%s %s%s", firstChar, otherChars, firstChar2, otherChars2);
        System.out.printf("\nGender: %s", uppercaseGender);
        System.out.printf("\nAge: %s", age);
        System.out.printf("\nProgram: %s", program);
        System.out.printf("\nNumber: %.2f", number);



    }

    }

