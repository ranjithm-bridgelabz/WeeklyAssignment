package org.example;// Level 2 - Program 1
// Write a program to create a basic calculator for addition, subtraction,
// multiplication, and division. The program should ask for two numbers
// (floating point) and perform all the operations.
//
// I/P => number1, number2
// O/P => The addition, subtraction, multiplication, and division value
//        of 2 numbers ___ and ___ is ___, ____, ____, and ___

import java.util.Scanner;

class BasicCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create a variable number1 and number2 and take user inputs
        System.out.print("Enter number1: ");
        double number1 = input.nextDouble();

        System.out.print("Enter number2: ");
        double number2 = input.nextDouble();

        // Perform Arithmetic Operations and assign the result to a variable
        double addition       = number1 + number2;
        double subtraction    = number1 - number2;
        double multiplication = number1 * number2;
        double division       = number1 / number2;

        // Print the result
        System.out.println("The addition, subtraction, multiplication, and division value of 2 numbers "
                + number1 + " and " + number2 + " is "
                + addition + ", " + subtraction + ", " + multiplication + ", and " + division);

        input.close();
    }
}
