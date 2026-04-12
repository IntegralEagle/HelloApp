package org.example;
public class HelloApp {
    public static void main(String[] args) {

        String name;

        // Check if arguments are provided
        if (args.length > 0) {
            // Join all arguments with comma and space
            name = String.join(", ", args);
        } else {
            // Default value
            name = "World";
        }

        // Print greeting
        System.out.println("Hello, " + name + "!");
    }
}
