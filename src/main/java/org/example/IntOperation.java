package org.example;// Level 2 - Program 7
// Write an IntOperation program by taking a, b, and c as input values
// and print the following integer operations: a + b*c, a*b + c, c + a/b, and a%b + c.
// Please also understand the precedence of the operators.
//
// I/P => a, b, c
// O/P => The results of Int Operations are ___, ___, ___, and ___

import java.util.Scanner;

class IntOperation {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create variables a, b, and c of int data type
        System.out.print("Enter a: ");
        int a = input.nextInt();

        System.out.print("Enter b: ");
        int b = input.nextInt();

        System.out.print("Enter c: ");
        int c = input.nextInt();

        // Compute integer operations (note operator precedence: * and / before + and %)
        int result1 = a + b * c;   // b*c first, then + a
        int result2 = a * b + c;   // a*b first, then + c
        int result3 = c + a / b;   // a/b first (integer division), then + c
        int result4 = a % b + c;   // a%b first, then + c

        System.out.println("The results of Int Operations are "
                + result1 + ", " + result2 + ", " + result3 + ", and " + result4);

        input.close();
    }
}
