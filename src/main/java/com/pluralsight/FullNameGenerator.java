package com.pluralsight;

import java.util.Scanner;

public class FullNameGenerator {
    static Scanner Scanner = new Scanner(System.in);
    public static void main(String[] args) {
        // Prompt user to enter first age and store it
        System.out.println("Enter your first name");
        String first = Scanner.nextLine();
        // enter their middle name or initial
        System.out.println("Enter your middle name or initial");
        String middle = Scanner.nextLine();
        //enter their last name
        System.out.println("Enter your last name");
        String last = Scanner.nextLine();
        //enter suffix or initial
        System.out.println("Do you have a suffix or title?");
        String suffix = Scanner.nextLine();

        String fullname = first +" "+ middle +" " + last + " " + suffix;
        System.out.println(fullname);

        fullname = fullname.trim().toUpperCase();
        System.out.printf("Fullname: %s" ,fullname);
    }
}
