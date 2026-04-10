package org.example;
public class HelloApp {
    public static void main(String[] args) {

        StringBuilder nameBuilder = new StringBuilder();

        // Default value if no arguments are provided
        if (args.length == 0) {
            nameBuilder.append("World");
        } else {
            boolean first = true;

            // Loop through all command-line arguments
            for (String name : args) {
                if (!first) {
                    nameBuilder.append(", ");
                }
                nameBuilder.append(name);
                first = false;
            }
        }

        // Print final greeting
        System.out.println("Hello, " + nameBuilder.toString() + "!");
    }
}