package org.example;// Level 2 - Program 2
// Write a program that takes the base and height in cm to find the
// area of a triangle in square inches and square centimeters.
//
// Hint => Area of a Triangle is 1/2 * base * height and 1 in = 2.54 cm
// I/P => base, height
// O/P => The Area of the triangle in sq in is ___ and sq cm is ___

import java.util.Scanner;

class TriangleArea {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter base (in cm): ");
        double base = input.nextDouble();

        System.out.print("Enter height (in cm): ");
        double height = input.nextDouble();

        // Calculate area in square centimeters
        double areaInSqCm = 0.5 * base * height;

        // Convert to square inches: 1 inch = 2.54 cm => 1 sq inch = 2.54 * 2.54 sq cm
        double areaInSqIn = areaInSqCm / (2.54 * 2.54);

        System.out.println("The Area of the triangle in sq in is " + areaInSqIn
                + " and sq cm is " + areaInSqCm);

        input.close();
    }
}
