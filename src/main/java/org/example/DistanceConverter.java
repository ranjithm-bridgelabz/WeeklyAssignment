package org.example;// Level 2 - Program 4
// Write a program to find the distance in yards and miles
// for the distance provided by the user in feet.
//
// Hint => 1 mile = 1760 yards and 1 yard = 3 feet
// I/P => distanceInFeet
// O/P => The distance in yards is ___ while the distance in miles is ___

import java.util.Scanner;

class DistanceConverter {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        // Calculate distance in yards: 1 yard = 3 feet
        double distanceInYards = distanceInFeet / 3;

        // Calculate distance in miles: 1 mile = 1760 yards
        double distanceInMiles = distanceInYards / 1760;

        System.out.println("The distance in yards is " + distanceInYards
                + " while the distance in miles is " + distanceInMiles);

        input.close();
    }
}
