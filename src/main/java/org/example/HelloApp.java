package org.example;
public class HelloApp {
    public static void main(String[] args) {

        StringBuilder nameBuilder = new StringBuilder();
        String name;

        // Build string with comma-separated names
        for (String n : args) {
            nameBuilder.append(n).append(", ");
        }

        // Remove trailing ", " if names exist
        if (nameBuilder.length() > 0) {
            name = nameBuilder.substring(0, nameBuilder.length() - 2);
        } else {
            name = "World"; // Default value
        }

        // Print greeting
        System.out.println("Hello, " + name + "!");
    }
}