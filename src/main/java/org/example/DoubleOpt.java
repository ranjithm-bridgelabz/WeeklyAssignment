package org.example;// Level 2 - Program 8
// Write the DoubleOpt program by taking double values and doing the same
// operations as IntOperation: a + b*c, a*b + c, c + a/b, and a%b + c.
//
// I/P => a, b, c (double values)
// O/P => The results of Double Operations are ___, ___, ___, and ___

import java.util.Scanner;

class DoubleOpt {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create variables a, b, and c of double data type
        System.out.print("Enter a: ");
        double a = input.nextDouble();

        System.out.print("Enter b: ");
        double b = input.nextDouble();

        System.out.print("Enter c: ");
        double c = input.nextDouble();

        // Compute double operations (note operator precedence: * and / before + and %)
        double result1 = a + b * c;   // b*c first, then + a
        double result2 = a * b + c;   // a*b first, then + c
        double result3 = c + a / b;   // a/b first, then + c
        double result4 = a % b + c;   // a%b first, then + c

        System.out.println("The results of Double Operations are "
                + result1 + ", " + result2 + ", " + result3 + ", and " + result4);

        input.close();
    }
}
