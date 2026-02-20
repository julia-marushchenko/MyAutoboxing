/**
 *  Java program to demonstrate autoboxing.
 */

package com.myautoboxing;

/**
 * Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Primitive variables.
        char charVar = 'c';
        long longVar = 123L;
        double doubleVar = 20.7;
        float floatVar = 17.9f;

        // Autoboxing.
        Character charachter = charVar;
        Long longVariable = longVar;
        Double doubleVariable = doubleVar;
        Float floatVariable = floatVar;

        // Printing new autoboxed variables.
        System.out.println(charachter); // Output: c
        System.out.println(longVariable); // Output: 123
        System.out.println(doubleVariable); // Output: 20.7
        System.out.println(floatVariable); // Output: 17.9

        // Using wrapper classes.
        System.out.println(Integer.MAX_VALUE); // Output: 2147483647
        System.out.println(Integer.MIN_VALUE); // Output: -2147483648
        System.out.println(Long.MIN_VALUE); // Output: -9223372036854775808
        System.out.println(Long.MAX_VALUE); // Output: 9223372036854775807

    }
}