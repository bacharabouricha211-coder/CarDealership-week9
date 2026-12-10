package org.example;

/**
 * Default starter class for the project.
 */
public class Main {

    /**
     * Prints a welcome message and counts from 1 to 5.
     */
    static void main() {
        Dealership.LOGGER.info("Main.main() called");
        IO.println(String.format("Hello and welcome!"));

        for (int i = 1; i <= 5; i++) {
            IO.println("i = " + i);
        }
    }
}