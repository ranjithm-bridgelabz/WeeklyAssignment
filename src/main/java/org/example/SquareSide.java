package org.example;// Level 2 - Program 3
// Write a program to find the side of the square whose perimeter
// you read from the user.
//
// Hint => Perimeter of the Square is 4 times the side
// I/P => perimeter
// O/P => The length of the side is ___ whose perimeter is ____

import java.util.Scanner;

class SquareSide {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the perimeter of the square: ");
        double perimeter = input.nextDouble();

        // Calculate side from perimeter: side = perimeter / 4
        double side = perimeter / 4;

        System.out.println("The length of the side is " + side
                + " whose perimeter is " + perimeter);

        input.close();
    }
}
